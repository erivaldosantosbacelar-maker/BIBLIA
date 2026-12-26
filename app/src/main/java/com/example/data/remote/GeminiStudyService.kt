package com.example.data.remote

import android.util.Log
import com.example.data.model.InterlinearWord
import com.example.data.model.Passage
import com.example.data.model.Testament
import com.example.data.model.Verse
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "GeminiStudyService"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

enum class VerseAnalysisFocus(val label: String, val subtitle: String) {
    EXEGESIS(
        label = "Exegese & Original",
        subtitle = "Termos-chave, raízes, morfologia e nuances de tradução"
    ),
    CULTURAL_HISTORICAL(
        label = "Cultura & Época",
        subtitle = "Contexto histórico, costumes e discrepâncias culturais"
    ),
    THEOLOGY_LINKS(
        label = "Conexões Bíblicas",
        subtitle = "Referências cruzadas entre AT e NT e estrutura literária"
    )
}

data class AiChatTurn(
    val role: String,
    val text: String
)

data class LexiconEntryPtBr(
    val strongCode: String,
    val lemma: String,
    val glossPt: String,
    val morphologyPt: String,
    val definitionPt: String,
    val usageNotePt: String
)

class GeminiStudyService {
    private val systemPromptContent: Content = content {
        text(
            """
            Você é um especialista em estudos bíblicos, exegese do Hebraico e Aramaico Bíblico (Antigo Testamento) e do Grego Koinê (Novo Testamento), além de história, costumes e cultura judaica completa (Antigo Testamento e Segundo Templo), cultura grega helenística e cultura romana imperial (Novo Testamento).
            Responda sempre em Português do Brasil com linguagem clara, respeitosa, academicamente sólida e acessível.
            Sempre que pertinente, cite os termos originais em hebraico/aramaico ou grego seguidos de transliteração e sentido literal, explicando costumes da época e possíveis discrepâncias entre a cosmovisão antiga e a leitura moderna.
            Organize a resposta com títulos curtos (usando ##) e tópicos objetivos (usando -), sem blocos de código markdown.
            """.trimIndent()
        )
    }

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = systemPromptContent,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryModel by lazy {
        // gemini-4-hydrogen requires ThinkingLevel.LOW or higher (MINIMAL throws HTTP 400).
        createModel(modelName = PRIMARY_MODEL, level = ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createModel(modelName = FALLBACK_MODEL, level = ThinkingLevel.MINIMAL)
    }

    private val lexiconSchema = Schema.obj(
        properties = mapOf(
            "lemma" to Schema.string(description = "Forma lexical / lema no idioma original seguido de transliteração"),
            "glossPt" to Schema.string(description = "Tradução curta em Português do Brasil (2 a 6 palavras)"),
            "morphologyPt" to Schema.string(description = "Classe gramatical, raiz e morfologia resumida em Português do Brasil"),
            "definitionPt" to Schema.string(description = "Definição completa do léxico (BDB/Thayer/Strong) integralmente em Português do Brasil, clara e organizada"),
            "usageNotePt" to Schema.string(description = "Nota breve sobre uso bíblico e nuances semânticas em Português do Brasil")
        )
    )

    private fun createLexiconModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = content {
                text(
                    """
                    Você é um lexicógrafo bíblico especialista em Hebraico/Aramaico (BDB, HALOT, Strong) e Grego Koinê (Thayer, BDAG, Strong).
                    Sua resposta DEVE estar 100% em Português do Brasil, sem deixar definições, glosas ou termos explicativos em inglês.
                    Traduza fielmente qualquer material de referência em inglês fornecido para Português do Brasil natural, claro e preciso.
                    """.trimIndent()
                )
            },
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = lexiconSchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryLexiconModel by lazy {
        createLexiconModel(modelName = PRIMARY_MODEL, level = ThinkingLevel.LOW)
    }

    private val fallbackLexiconModel by lazy {
        createLexiconModel(modelName = FALLBACK_MODEL, level = ThinkingLevel.MINIMAL)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel = primaryModel,
        fallback: GenerativeModel = fallbackModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun analyzeVerseStream(
        passage: Passage,
        verse: Verse,
        focus: VerseAnalysisFocus,
        onResetToLoading: () -> Unit,
        onAccumulatedText: (String) -> Unit
    ): String {
        val originalLanguage = if (passage.testament == Testament.OLD) {
            "Hebraico/Aramaico Bíblico (Antigo Testamento)"
        } else {
            "Grego Koinê (Novo Testamento)"
        }

        val strongHighlights = verse.words
            .filter { it.strongCode.isNotBlank() }
            .take(12)
            .joinToString("; ") { word ->
                "${word.original} (${word.transliteration}, ${word.strongCode}): ${word.ptGloss}"
            }

        val focusInstruction = when (focus) {
            VerseAnalysisFocus.EXEGESIS -> """
                Faça uma análise exegética e linguística aprofundada deste versículo:
                1. Destaque de 3 a 5 termos-chave no texto original ($originalLanguage), explicando raiz, morfologia/tempo verbal e amplitude semântica.
                2. Aponte nuances ou sutilezas que tendem a se perder na tradução para o português.
                3. Sintetize a ideia central do versículo a partir da gramática original.
            """.trimIndent()

            VerseAnalysisFocus.CULTURAL_HISTORICAL -> if (passage.testament == Testament.OLD) {
                """
                Faça uma análise completa dos COSTUMES E CULTURA JUDAICA do Antigo Testamento neste versículo:
                ## Cenário Histórico e Geográfico em Israel
                - Situe o período histórico, geográfico e social no antigo Israel / Antigo Oriente Próximo.
                ## Costumes e Cultura Judaica no Texto
                - Explique em detalhes os costumes judaicos envolvidos (aliança, família patriarcal, casamento, hospitalidade, pureza ritual, leis da Torá, festas/sacrifícios, porta da cidade, agricultura, vestes ou símbolos) citando termos hebraicos relevantes.
                ## Cosmovisão Hebraica vs. Leitura Moderna
                - Aponte nuances e diferenças importantes entre o entendimento dos ouvintes israelitas originais e a leitura ocidental contemporânea.
                """.trimIndent()
            } else {
                """
                Faça uma análise tri-cultural completa do Novo Testamento neste versículo, abordando os três mundos que moldam o século I:
                ## Cultura e Costumes Judaicos (Segundo Templo)
                - Explique as raízes na Torá, sinagoga, Templo, festas judaicas, pureza ritual, grupos religiosos (fariseus, saduceus, essênios, escribas) ou pensamento semítico presentes no texto.
                ## Cultura Grega (Helenística)
                - Destaque influências do idioma grego koinê, filosofia (estoicismo, epicurismo, Logos), retórica, educação (paideia), vida na polis, jogos ou banquetes helenísticos relacionados ao versículo.
                ## Cultura Romana (Imperial)
                - Explique elementos do direito romano, cidadania, impostos, exército/legiões, patronato, escravidão doméstica (oikos) ou culto imperial que iluminam esta passagem.
                ## Síntese para a Leitura Hoje
                - Resuma como a convergência dessas culturas (judaica, grega e romana) esclarece a mensagem original do texto.
                """.trimIndent()
            }

            VerseAnalysisFocus.THEOLOGY_LINKS -> """
                Analise a estrutura literária e as conexões bíblicas deste versículo:
                1. Explique como o versículo se encaixa no argumento ou narrativa do capítulo ${passage.chapter} de ${passage.bookNamePt}.
                2. Liste de 3 a 5 referências cruzadas relevantes (conectando Antigo e Novo Testamento quando aplicável) explicando o elo temático ou lexical.
                3. Apresente uma síntese clara da mensagem teológica do texto.
            """.trimIndent()
        }

        val prompt = buildString {
            appendLine("Referência: ${passage.bookNamePt} ${passage.chapter}:${verse.number}")
            appendLine("Idioma original: $originalLanguage")
            if (verse.originalText.isNotBlank()) {
                appendLine("Texto original: ${verse.originalText}")
            }
            if (verse.transliteration.isNotBlank()) {
                appendLine("Transliteração: ${verse.transliteration}")
            }
            appendLine("Texto em Português (BR): ${verse.ptBrText}")
            if (strongHighlights.isNotBlank()) {
                appendLine("Léxico interlinear disponível: $strongHighlights")
            }
            appendLine()
            append(focusInstruction)
        }

        return runWithFallback { model ->
            onResetToLoading()
            val accumulated = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onAccumulatedText(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }

    suspend fun analyzeChapterCulturalContextStream(
        passage: Passage,
        onResetToLoading: () -> Unit,
        onAccumulatedText: (String) -> Unit
    ): String {
        val sampleVerses = passage.verses
            .take(5)
            .joinToString("\n") { v -> "${v.number}. ${v.ptBrText}" }

        val prompt = if (passage.testament == Testament.OLD) {
            buildString {
                appendLine("Capítulo do Antigo Testamento: ${passage.bookNamePt} ${passage.chapter} (${passage.bookNameOriginal} · ${passage.bookTranslit})")
                appendLine("Seção canônica: ${passage.section.label}")
                if (sampleVerses.isNotBlank()) {
                    appendLine("Abertura do capítulo:")
                    appendLine(sampleVerses)
                }
                appendLine()
                append(
                    """
                    Apresente o CONTEXTO HISTÓRICO, COSTUMES E CULTURA JUDAICA COMPLETA para a leitura de ${passage.bookNamePt} ${passage.chapter}:
                    ## Cenário Histórico e Geográfico
                    - Época aproximada, região geográfica, situação política e espiritual do povo de Israel.
                    ## Costumes e Instituições Judaicas no Capítulo
                    - Vida familiar, aliança, leis da Torá, culto/festas, pureza ritual, agricultura, comércio, vestes ou práticas sociais que aparecem ou sustentam este capítulo.
                    ## Termos Culturais Hebraicos-Chave
                    - Liste 3 a 4 termos hebraicos importantes (com transliteração e significado cultural) ligados ao tema do capítulo.
                    ## Chaves de Leitura para Hoje
                    - O que um leitor brasileiro moderno precisa compreender sobre a cultura judaica antiga para não interpretar mal este capítulo.
                    """.trimIndent()
                )
            }
        } else {
            buildString {
                appendLine("Capítulo do Novo Testamento: ${passage.bookNamePt} ${passage.chapter} (${passage.bookNameOriginal} · ${passage.bookTranslit})")
                appendLine("Seção canônica: ${passage.section.label}")
                if (sampleVerses.isNotBlank()) {
                    appendLine("Abertura do capítulo:")
                    appendLine(sampleVerses)
                }
                appendLine()
                append(
                    """
                    Apresente o CONTEXTO CULTURAL COMPLETO (Judaico, Grego e Romano) para a leitura de ${passage.bookNamePt} ${passage.chapter}:
                    ## 1. Contexto e Costumes Judaicos (Segundo Templo)
                    - Herança do AT, sinagoga, Templo, festas, pureza ritual, fariseus/saduceus/escribas e cosmovisão judaica presentes no capítulo.
                    ## 2. Contexto e Cultura Grega (Helenística)
                    - Língua koinê, conceitos filosóficos, retórica, vida na polis, educação (paideia), religião ou hábitos sociais gregos ligados ao texto.
                    ## 3. Contexto e Cultura Romana (Imperial)
                    - Domínio político de Roma, cidadania, direito, tributação, estrutura militar, patronato, oikos/escravidão ou culto imperial no pano de fundo do capítulo.
                    ## Chaves de Leitura para Hoje
                    - Como a interação entre os mundos judaico, grego e romano transforma a compreensão prática de ${passage.bookNamePt} ${passage.chapter}.
                    """.trimIndent()
                )
            }
        }

        return runWithFallback { model ->
            onResetToLoading()
            val accumulated = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onAccumulatedText(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }

    suspend fun sendChatTurnStream(
        history: List<AiChatTurn>,
        userMessage: String,
        onResetToLoading: () -> Unit,
        onAccumulatedText: (String) -> Unit
    ): String {
        val sdkHistory = history.map { turn ->
            content(role = turn.role) { text(turn.text) }
        }

        return runWithFallback { model ->
            onResetToLoading()
            val chat = model.startChat(history = sdkHistory)
            val accumulated = StringBuilder()
            chat.sendMessageStream(userMessage).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onAccumulatedText(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }

    suspend fun lookupLexiconPtBr(
        word: InterlinearWord,
        testament: Testament,
        rawReferenceEn: String?
    ): LexiconEntryPtBr {
        val languageName = if (testament == Testament.OLD) {
            "Hebraico/Aramaico Bíblico (BDB / Strong)"
        } else {
            "Grego Koinê (Thayer / Strong)"
        }
        val prompt = buildString {
            appendLine("Forneça a ficha lexical completa em Português do Brasil para o termo bíblico abaixo.")
            appendLine("Idioma: $languageName")
            appendLine("Termo no texto: ${word.original}")
            if (word.transliteration.isNotBlank()) {
                appendLine("Transliteração: ${word.transliteration}")
            }
            if (word.strongCode.isNotBlank()) {
                appendLine("Código Strong: ${word.strongCode}")
            }
            if (!rawReferenceEn.isNullOrBlank()) {
                appendLine()
                appendLine("Referência lexical BDB/Thayer em inglês (traduza e adapte integralmente para Português do Brasil, sem manter palavras em inglês):")
                appendLine(rawReferenceEn.take(1500))
            }
            appendLine()
            appendLine("Regras obrigatórias:")
            appendLine("- Escreva TODOS os campos exclusivamente em Português do Brasil (exceto o lema no alfabeto original hebraico/grego).")
            appendLine("- Em definitionPt, apresente os sentidos principais numerados ou separados por ponto e vírgula, de forma objetiva e fiel ao texto bíblico.")
        }

        val jsonString = runWithFallback(
            primary = primaryLexiconModel,
            fallback = fallbackLexiconModel
        ) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("Resposta vazia ao consultar o léxico em Português (BR).")
        }

        val json = JSONObject(jsonString)
        val lemma = json.optString("lemma", word.original).trim()
        val glossPt = json.optString("glossPt", "").trim()
        val morphologyPt = json.optString("morphologyPt", word.morphology).trim()
        val definitionPt = json.optString("definitionPt", "").trim()
        val usageNotePt = json.optString("usageNotePt", "").trim()

        if (definitionPt.isBlank()) {
            throw IllegalStateException("Definição lexical vazia para ${word.strongCode}.")
        }

        return LexiconEntryPtBr(
            strongCode = word.strongCode,
            lemma = lemma.ifBlank { word.original },
            glossPt = glossPt,
            morphologyPt = morphologyPt.ifBlank { word.morphology },
            definitionPt = definitionPt,
            usageNotePt = usageNotePt
        )
    }
}
