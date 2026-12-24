package com.example.data.corpus

import com.example.data.model.CanonSection
import com.example.data.model.InterlinearWord
import com.example.data.model.Passage
import com.example.data.model.Testament
import com.example.data.model.Verse

private fun hw(
    o: String,
    t: String,
    g: String,
    s: String,
    m: String,
    r: String
) = InterlinearWord(o, t, g, s, m, r)

object OtPoetryAndMajorProphets {
    val passages: List<Passage> = listOf(
        Passage(
            id = "job_19",
            testament = Testament.OLD,
            bookNamePt = "Jó",
            bookNameOriginal = "אִיּוֹב",
            bookTranslit = "Iyov",
            chapter = 19,
            title = "O Meu Redentor Vive",
            subtitle = "Fé inabalável em meio à dor",
            verseRangeLabel = "25",
            bookOrder = 18,
            section = CanonSection.POETRY,
            verses = listOf(
                Verse(
                    id = "job_19_25",
                    passageId = "job_19",
                    number = 25,
                    originalText = "וַאֲנִי יָדַעְתִּי גֹּאֲלִי חָי וְאַחֲרוֹן עַל־עָפָר יָקוּם",
                    transliteration = "Va'ani yadati go'ali chai, ve'acharon al-afar yaqum.",
                    ptBrText = "Porque eu sei que o meu Redentor vive e por fim se levantará sobre a terra.",
                    studyNote = "'Go'el' (גֹּאֵל) é o parente-resgatador que paga a dívida e defende a causa do familiar necessitado — uma das imagens mais comoventes da redenção bíblica.",
                    words = listOf(
                        hw("וַאֲנִי", "va'ani", "e eu", "H589", "Conj. + Pron. 1cs", "Confissão pessoal no auge do sofrimento."),
                        hw("יָדַעְתִּי", "yadati", "sei", "H3045", "Verbo Qal perf. 1cs", "Convicção firme enraizada na fé."),
                        hw("גֹּאֲלִי", "go'ali", "meu Redentor", "H1350", "Verbo Qal part. + suf. 1cs", "Parente resgatador e defensor fiel."),
                        hw("חָי", "chai", "vive", "H2416", "Adj. masc. sing.", "Vivo, presente e soberano."),
                        hw("יָקוּם", "yaqum", "se levantará", "H6965", "Verbo Qal impf. 3ms", "Ergue-se para vindicar e restaurar.")
                    )
                )
            )
        ),
        Passage(
            id = "ecc_3",
            testament = Testament.OLD,
            bookNamePt = "Eclesiastes",
            bookNameOriginal = "קֹהֶלֶת",
            bookTranslit = "Qohelet",
            chapter = 3,
            title = "Tempo Para Tudo",
            subtitle = "As estações soberanas debaixo do céu",
            verseRangeLabel = "1",
            bookOrder = 21,
            section = CanonSection.POETRY,
            verses = listOf(
                Verse(
                    id = "ecc_3_1",
                    passageId = "ecc_3",
                    number = 1,
                    originalText = "לַכֹּל זְמָן וְעֵת לְכָל־חֵפֶץ תַּחַת הַשָּׁמָיִם",
                    transliteration = "Lakol zeman, ve'et lechol-chefets tachat hashamáyim.",
                    ptBrText = "Tudo tem o seu tempo determinado, e há tempo para todo propósito debaixo do céu.",
                    studyNote = "O pregador ('Qohelet') contrasta a fragilidade do tempo humano com a eternidade que Deus colocou no coração (v.11).",
                    words = listOf(
                        hw("לַכֹּל", "lakol", "para tudo", "H3605", "Prep. + Subst. masc.", "Todas as estações da existência."),
                        hw("זְמָן", "zeman", "tempo determinado", "H2165", "Subst. masc. sing.", "Prazo ou momento estabelecido."),
                        hw("וְעֵת", "ve'et", "e ocasião / estação", "H6256", "Conj. + Subst. fem.", "Oportunidade propícia."),
                        hw("חֵפֶץ", "chefets", "propósito / assunto", "H2656", "Subst. masc. sing.", "Atividade ou desejo humano."),
                        hw("הַשָּׁמָיִם", "hashamáyim", "os céus", "H8064", "Art. + Subst. dual", "A esfera terrena sob a soberania celeste.")
                    )
                )
            )
        ),
        Passage(
            id = "sng_8",
            testament = Testament.OLD,
            bookNamePt = "Cantares",
            bookNameOriginal = "שִׁיר הַשִּׁירִים",
            bookTranslit = "Shir Hashirim",
            chapter = 8,
            title = "A Força do Amor",
            subtitle = "As muitas águas não o podem apagar",
            verseRangeLabel = "7",
            bookOrder = 22,
            section = CanonSection.POETRY,
            verses = listOf(
                Verse(
                    id = "sng_8_7",
                    passageId = "sng_8",
                    number = 7,
                    originalText = "מַיִם רַבִּים לֹא יוּכְלוּ לְכַבּוֹת אֶת־הָאַהֲבָה וּנְהָרוֹת לֹא יִשְׁטְפוּהָ",
                    transliteration = "Máyim rabim lo yuchlu lechabot et-ha'ahavá, uneharot lo yishtefuha.",
                    ptBrText = "As muitas águas não podem apagar o amor, nem os rios afogá-lo.",
                    studyNote = "O clímax poético de Cantares celebra o amor verdadeiro como chama inapagável — mais forte que torrentes, impossível de comprar com riquezas.",
                    words = listOf(
                        hw("מַיִם רַבִּים", "máyim rabim", "muitas águas", "H4325", "Subst. pl. + Adj.", "Imagem bíblica de provações e forças avassaladoras."),
                        hw("לְכַבּוֹת", "lechabot", "apagar / extinguir", "H3518", "Prep. + Verbo Piel inf.", "Nenhuma tribulação extingue o amor genuíno."),
                        hw("הָאַהֲבָה", "ha'ahavá", "o amor", "H160", "Art. + Subst. fem. sing.", "Amor fiel, profundo e comprometido."),
                        hw("וּנְהָרוֹת", "uneharot", "nem os rios", "H5104", "Conj. + Subst. pl.", "Torrentes impetuosas."),
                        hw("יִשְׁטְפוּהָ", "yishtefuha", "o afogarão", "H7857", "Verbo Qal impf. + suf. 3fs", "Arrastar ou submergir.")
                    )
                )
            )
        ),
        Passage(
            id = "jer_29",
            testament = Testament.OLD,
            bookNamePt = "Jeremias",
            bookNameOriginal = "יִרְמְיָהוּ",
            bookTranslit = "Yirmeyahu",
            chapter = 29,
            title = "Futuro e Esperança",
            subtitle = "Planos de paz em meio ao exílio",
            verseRangeLabel = "11",
            bookOrder = 24,
            section = CanonSection.MAJOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "jer_29_11",
                    passageId = "jer_29",
                    number = 11,
                    originalText = "כִּי אָנֹכִי יָדַעְתִּי אֶת־הַמַּחֲשָׁבֹת אֲשֶׁר אָנֹכִי חֹשֵׁב עֲלֵיכֶם מַחְשְׁבוֹת שָׁלוֹם לָתֵת לָכֶם אַחֲרִית וְתִקְוָה",
                    transliteration = "Ki anochi yadati et-hamachashavot asher anochi choshev aleichem; machshevot shalom, latet lachem acharit vetikvá.",
                    ptBrText = "Porque eu bem sei os planos que tenho a vosso respeito, planos de paz, para vos dar um futuro e uma esperança.",
                    studyNote = "Escrito aos exilados na Babilônia, este verso promete que mesmo no cativeiro Deus tece 'shalom' (paz/plenitude) e 'tikvá' (esperança firme como uma corda esticada).",
                    words = listOf(
                        hw("אָנֹכִי", "anochi", "Eu", "H595", "Pron. enfático 1cs", "Ênfase na iniciativa fiel do próprio Deus."),
                        hw("הַמַּחֲשָׁבֹת", "hamachashavot", "os planos / pensamentos", "H4284", "Art. + Subst. fem. pl.", "Propósitos cuidadosamente desenhados."),
                        hw("שָׁלוֹם", "shalom", "paz / bem-estar", "H7965", "Subst. masc. sing.", "Restauração integral e reconciliação."),
                        hw("אַחֲרִית", "acharit", "futuro / porvir", "H319", "Subst. fem. sing.", "Um horizonte redimido."),
                        hw("וְתִקְוָה", "vetikvá", "e esperança", "H8615", "Conj. + Subst. fem.", "Expectativa segura fundamentada em Deus.")
                    )
                )
            )
        ),
        Passage(
            id = "lam_3",
            testament = Testament.OLD,
            bookNamePt = "Lamentações",
            bookNameOriginal = "אֵיכָה",
            bookTranslit = "Eichah",
            chapter = 3,
            title = "Misericórdias Renovadas",
            subtitle = "Grande é a tua fidelidade",
            verseRangeLabel = "22–23",
            bookOrder = 25,
            section = CanonSection.MAJOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "lam_3_22",
                    passageId = "lam_3",
                    number = 22,
                    originalText = "חַסְדֵי יְהוָה כִּי לֹא־תָמְנוּ כִּי לֹא־כָלוּ רַחֲמָיו",
                    transliteration = "Chasdei YHWH ki lo-tamnu, ki lo-chalu rachamav.",
                    ptBrText = "As misericórdias do Senhor são a causa de não sermos consumidos, porque as suas compaixões não têm fim.",
                    studyNote = "No centro exato do livro de luto por Jerusalém brota a maior declaração de esperança do AT: 'chasdei YHWH' (no plural: inumeráveis atos de amor leal).",
                    words = listOf(
                        hw("חַסְדֵי", "chasdei", "as misericórdias de", "H2617", "Subst. masc. pl. constr.", "Fidelidade amorosa inesgotável."),
                        hw("לֹא־תָמְנוּ", "lo-tamnu", "não se esgotam", "H8552", "Neg. + Verbo Qal perf.", "Nunca chegam ao fim."),
                        hw("רַחֲמָיו", "rachamav", "suas compaixões", "H7356", "Subst. pl. + suf. 3ms", "Da raiz רֶחֶם (útero): ternura profunda e visceral.")
                    )
                ),
                Verse(
                    id = "lam_3_23",
                    passageId = "lam_3",
                    number = 23,
                    originalText = "חֲדָשִׁים לַבְּקָרִים רַבָּה אֱמוּנָתֶךָ",
                    transliteration = "Chadashim labekarim; rabá emunatecha.",
                    ptBrText = "Renovam-se cada manhã; grande é a tua fidelidade.",
                    studyNote = "'Emunah' (אֱמוּנָה) indica constância inabalável e confiabilidade absoluta. Cada alvorada traz graça fresca e suficiente para o dia.",
                    words = listOf(
                        hw("חֲדָשִׁים", "chadashim", "novas / renovadas", "H2319", "Adj. masc. pl.", "Frescas e vivas a cada amanhecer."),
                        hw("לַבְּקָרִים", "labekarim", "pelas manhãs", "H1242", "Prep. + Art. + Subst. pl.", "Todos os dias sem exceção."),
                        hw("רַבָּה", "rabá", "grande / abundante", "H7227", "Adj. fem. sing.", "Imensa e suficiente."),
                        hw("אֱמוּנָתֶךָ", "emunatecha", "tua fidelidade", "H530", "Subst. fem. + suf. 2ms", "Firmeza leal do próprio Deus.")
                    )
                )
            )
        ),
        Passage(
            id = "ezk_36",
            testament = Testament.OLD,
            bookNamePt = "Ezequiel",
            bookNameOriginal = "יְחֶזְקֵאל",
            bookTranslit = "Yechezkel",
            chapter = 36,
            title = "Um Novo Coração",
            subtitle = "Do coração de pedra ao coração de carne",
            verseRangeLabel = "26",
            bookOrder = 26,
            section = CanonSection.MAJOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "ezk_36_26",
                    passageId = "ezk_36",
                    number = 26,
                    originalText = "וְנָתַתִּי לָכֶם לֵב חָדָשׁ וְרוּחַ חֲדָשָׁה אֶתֵּן בְּקִרְבְּכֶם",
                    transliteration = "Venatati lachem lev chadash, veruach chadashá eten bekirbechem.",
                    ptBrText = "Dar-vos-ei um coração novo e porei dentro de vós um espírito novo.",
                    studyNote = "Ezequiel anuncia a regeneração interior que o Novo Testamento celebra em Cristo: não apenas reforma externa, mas um 'lev chadash' criado pelo Espírito.",
                    words = listOf(
                        hw("וְנָתַתִּי", "venatati", "e darei", "H5414", "Verbo Qal weqatal 1cs", "Obra inteiramente graciosa de Deus."),
                        hw("לֵב חָדָשׁ", "lev chadash", "um coração novo", "H3820", "Subst. + Adj. masc.", "Natureza transformada e sensível à voz divina."),
                        hw("וְרוּחַ", "veruach", "e um espírito", "H7307", "Conj. + Subst. fem.", "Vida interior renovada."),
                        hw("חֲדָשָׁה", "chadashá", "novo", "H2319", "Adj. fem. sing.", "Renovação profunda."),
                        hw("בְּקִרְבְּכֶם", "bekirbechem", "dentro de vós", "H7130", "Prep. + Subst. + suf. 2mp", "No âmago do vosso ser.")
                    )
                )
            )
        ),
        Passage(
            id = "dan_7",
            testament = Testament.OLD,
            bookNamePt = "Daniel",
            bookNameOriginal = "דָּנִיֵּאל",
            bookTranslit = "Daniyel",
            chapter = 7,
            title = "O Filho do Homem",
            subtitle = "Reino eterno que jamais passará (Aramaico bíblico)",
            verseRangeLabel = "14",
            bookOrder = 27,
            section = CanonSection.MAJOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "dan_7_14",
                    passageId = "dan_7",
                    number = 14,
                    originalText = "וְלֵהּ יְהִב שָׁלְטָן וִיקָר וּמַלְכוּ שָׁלְטָנֵהּ שָׁלְטָן עָלַם",
                    transliteration = "Veleh yehiv sholtan viqar umalchu; sholtaneh sholtan alam.",
                    ptBrText = "E foi-lhe dado o domínio, a honra e o reino; o seu domínio é um domínio eterno.",
                    studyNote = "Daniel 2:4–7:28 foi escrito em aramaico bíblico (língua irmã do hebraico). Este título e reino eterno foram assumidos diretamente por Jesus em todo o Evangelho.",
                    words = listOf(
                        hw("שָׁלְטָן", "sholtan", "domínio / autoridade", "H7985", "Subst. aramaico masc.", "Soberania concedida pelo Ancião de Dias."),
                        hw("וִיקָר", "viqar", "e honra / glória", "H3367", "Conj. + Subst. aramaico", "Majestade real suprema."),
                        hw("וּמַלְכוּ", "umalchu", "e reino", "H4437", "Conj. + Subst. aramaico", "Governo universal sobre povos e línguas."),
                        hw("עָלַם", "alam", "eterno", "H5957", "Subst. aramaico masc.", "Que nunca será destruído nem passará.")
                    )
                )
            )
        )
    )
}
