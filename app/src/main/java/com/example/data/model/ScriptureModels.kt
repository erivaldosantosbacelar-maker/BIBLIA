package com.example.data.model

enum class Testament(
    val shortLabel: String,
    val fullLabel: String,
    val languageLabel: String
) {
    OLD(
        shortLabel = "AT",
        fullLabel = "Antigo Testamento",
        languageLabel = "Hebraico"
    ),
    NEW(
        shortLabel = "NT",
        fullLabel = "Novo Testamento",
        languageLabel = "Grego Koinê"
    )
}

enum class DisplayMode(val label: String, val subtitle: String) {
    INTERLINEAR("Interlinear", "Palavra por palavra + PT-BR"),
    PARALLEL("Paralelo", "Original, transliteração e PT-BR"),
    TRANSLIT_PT("Translit. + PT", "Pronúncia e tradução")
}

enum class HebrewPronunciationStyle(val label: String, val subtitle: String) {
    SEPHARDIC_MODERN("Moderno / Sefardita", "Padrão israelense e acadêmico atual"),
    TIBERIAN_CLASSICAL("Tiberiano Clássico", "Vogais e consoantes massoréticas clássicas")
}

enum class GreekPronunciationStyle(val label: String, val subtitle: String) {
    ERASMIAN("Koinê Erasmiano", "Padrão clássico de seminários bíblicos"),
    HISTORICAL_KOINE("Koinê Histórico", "Pronúncia restaurada do século I (β=v, αι=é, ει=i)")
}

enum class PronunciationTextMode(val label: String, val subtitle: String) {
    BOTH("Translit. + Guia PT-BR", "Transliteração acadêmica e sílabas em português"),
    PHONETIC_PT_ONLY("Só Guia PT-BR", "Apenas pronúncia silábica em português"),
    TRANSLIT_ONLY("Só Transliteração", "Apenas transliteração acadêmica tradicional")
}

enum class VoiceEngineMode(val label: String, val subtitle: String) {
    HYBRID("Híbrido (Gemini + Offline)", "Voz natural com IA e fallback offline automático"),
    GEMINI_ONLY("Somente Gemini", "Voz natural de alta fidelidade via IA"),
    OFFLINE_ONLY("Somente Offline", "Voz nativa do aparelho sem usar internet")
}

enum class HighlightColor(val key: String, val label: String) {
    NONE("none", "Sem destaque"),
    GOLD("gold", "Ouro"),
    OLIVE("olive", "Oliva"),
    LAPIS("lapis", "Lápis"),
    TERRACOTTA("terracotta", "Terracota");

    companion object {
        fun fromKey(key: String?): HighlightColor =
            entries.firstOrNull { it.key == key } ?: NONE
    }
}

data class InterlinearWord(
    val original: String,
    val transliteration: String,
    val ptGloss: String,
    val strongCode: String,
    val morphology: String,
    val rootMeaning: String
)

data class Verse(
    val id: String,
    val passageId: String,
    val number: Int,
    val originalText: String,
    val transliteration: String,
    val ptBrText: String,
    val studyNote: String,
    val words: List<InterlinearWord>
)

enum class CanonSection(
    val label: String,
    val testament: Testament
) {
    PENTATEUCH("Pentateuco", Testament.OLD),
    HISTORICAL_OT("Livros Históricos", Testament.OLD),
    POETRY("Poéticos e Sapienciais", Testament.OLD),
    MAJOR_PROPHETS("Profetas Maiores", Testament.OLD),
    MINOR_PROPHETS("Profetas Menores", Testament.OLD),
    GOSPELS("Evangelhos", Testament.NEW),
    ACTS("Atos dos Apóstolos", Testament.NEW),
    PAULINE_EPISTLES("Epístolas Paulinas", Testament.NEW),
    GENERAL_EPISTLES("Epístolas Gerais", Testament.NEW),
    APOCALYPSE("Profético", Testament.NEW)
}

data class Passage(
    val id: String,
    val testament: Testament,
    val bookNamePt: String,
    val bookNameOriginal: String,
    val bookTranslit: String,
    val chapter: Int,
    val title: String,
    val subtitle: String,
    val verseRangeLabel: String,
    val verses: List<Verse>,
    val bookOrder: Int = 0,
    val section: CanonSection = if (testament == Testament.OLD) CanonSection.PENTATEUCH else CanonSection.GOSPELS
) {
    val referenceLabel: String get() = "$bookNamePt $chapter:$verseRangeLabel"
}

data class AlphabetEntry(
    val symbol: String,
    val finalForm: String? = null,
    val name: String,
    val transliteration: String,
    val pronunciationPt: String,
    val exampleOriginal: String,
    val exampleTranslit: String,
    val exampleMeaning: String,
    val category: String
)

data class SearchHit(
    val passage: Passage,
    val verse: Verse,
    val matchReason: String
)
