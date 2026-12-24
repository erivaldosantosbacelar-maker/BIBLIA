package com.example.data.corpus

import com.example.data.model.CanonSection
import com.example.data.model.InterlinearWord
import com.example.data.model.Passage
import com.example.data.model.Testament
import com.example.data.model.Verse

private fun gw(
    o: String,
    t: String,
    g: String,
    s: String,
    m: String,
    r: String
) = InterlinearWord(o, t, g, s, m, r)

object NtGeneralEpistles {
    val passages: List<Passage> = listOf(
        Passage(
            id = "jas_1",
            testament = Testament.NEW,
            bookNamePt = "Tiago",
            bookNameOriginal = "Ἰακώβου",
            bookTranslit = "Iakōbou",
            chapter = 1,
            title = "Sabedoria Generosa",
            subtitle = "Aquele que dá a todos liberalmente",
            verseRangeLabel = "5",
            bookOrder = 59,
            section = CanonSection.GENERAL_EPISTLES,
            verses = listOf(
                Verse(
                    id = "jas_1_5",
                    passageId = "jas_1",
                    number = 5,
                    originalText = "εἰ δέ τις ὑμῶν λείπεται σοφίας, αἰτείτω παρὰ τοῦ διδόντος θεοῦ πᾶσιν ἁπλῶς.",
                    transliteration = "Ei de tis hymōn leipetai sophias, aiteitō para tou didontos theou pasin haplōs.",
                    ptBrText = "Se algum de vós tem falta de sabedoria, peça-a a Deus, que a todos dá liberalmente.",
                    studyNote = "'Haplōs' (ἁπλῶς) significa 'de coração simples, generoso e sem reservas'. Deus ama responder à oração sincera de quem busca discernimento.",
                    words = listOf(
                        gw("σοφίας", "sophias", "sabedoria", "G4678", "Subst. fem. gen.", "Discernimento prático para viver segundo Deus."),
                        gw("αἰτείτω", "aiteitō", "peça", "G154", "Verbo pres. impv. 3ps", "Orar com confiança perseverante."),
                        gw("διδόντος", "didontos", "que dá", "G1325", "Part. pres. ativo gen.", "A generosidade é a própria natureza de Deus."),
                        gw("ἁπλῶς", "haplōs", "liberalmente / sinceramente", "G574", "Advérbio", "Sem má vontade nem reservas.")
                    )
                )
            )
        ),
        Passage(
            id = "pe1_2",
            testament = Testament.NEW,
            bookNamePt = "1 Pedro",
            bookNameOriginal = "Πέτρου Αʹ",
            bookTranslit = "Petrou A",
            chapter = 2,
            title = "Da Treva à Luz",
            subtitle = "Geração eleita e sacerdócio real",
            verseRangeLabel = "9",
            bookOrder = 60,
            section = CanonSection.GENERAL_EPISTLES,
            verses = listOf(
                Verse(
                    id = "pe1_2_9",
                    passageId = "pe1_2",
                    number = 9,
                    originalText = "ὑμεῖς δὲ γένος ἐκλεκτόν, βασίλειον ἱεράτευμα, ἔθνος ἅγιον, λαὸς εἰς περιποίησιν.",
                    transliteration = "Hymeis de genos eklekton, basileion hierateuma, ethnos hagion, laos eis peripoiēsin.",
                    ptBrText = "Vós, porém, sois a geração eleita, o sacerdócio real, a nação santa, o povo de propriedade exclusiva de Deus.",
                    studyNote = "Pedro aplica à Igreja os títulos honrosos de Êxodo 19:5–6: chamados para proclamar as virtudes ('aretas') daquele que nos trouxe à Sua maravilhosa luz.",
                    words = listOf(
                        gw("γένος ἐκλεκτόν", "genos eklekton", "linhagem escolhida", "G1588", "Subst. + Adj. neutro", "Identidade fundada no amor eletivo de Deus."),
                        gw("βασίλειον", "basileion", "real", "G934", "Adj. neutro nom.", "Pertencentes à casa do Rei eterno."),
                        gw("ἱεράτευμα", "hierateuma", "sacerdócio", "G2406", "Subst. neutro nom.", "Corpo de adoradores que servem e intercedem."),
                        gw("ἔθνος ἅγιον", "ethnos hagion", "nação santa", "G40", "Subst. + Adj. neutro", "Separados para refletir o caráter divino.")
                    )
                )
            )
        ),
        Passage(
            id = "pe2_3",
            testament = Testament.NEW,
            bookNamePt = "2 Pedro",
            bookNameOriginal = "Πέτρου Βʹ",
            bookTranslit = "Petrou B",
            chapter = 3,
            title = "A Paciência do Senhor",
            subtitle = "Ele deseja que todos alcancem o arrependimento",
            verseRangeLabel = "9",
            bookOrder = 61,
            section = CanonSection.GENERAL_EPISTLES,
            verses = listOf(
                Verse(
                    id = "pe2_3_9",
                    passageId = "pe2_3",
                    number = 9,
                    originalText = "μακροθυμεῖ εἰς ὑμᾶς, μὴ βουλόμενός τινας ἀπολέσθαι ἀλλὰ πάντας εἰς μετάνοιαν χωρῆσαι.",
                    transliteration = "Makrothymei eis hymas, mē boulomenos tinas apolesthai alla pantas eis metanoian chōrēsai.",
                    ptBrText = "Ele é longânimo para convosco, não querendo que alguns se percam, mas que todos venham a arrepender-se.",
                    studyNote = "'Metanoia' (μετάνοια) significa literalmente 'mudança profunda de mente e direção'. O que parece demora humana é, na verdade, paciência redentora divina.",
                    words = listOf(
                        gw("μακροθυμεῖ", "makrothymei", "é longânimo / paciente", "G3114", "Verbo pres. ativo 3ps", "Demora misericordiosa motivada pelo amor."),
                        gw("ἀπολέσθαι", "apolesthai", "pereçam / se percam", "G622", "Verbo aoristo médio inf.", "Ruína espiritual que Deus deseja evitar."),
                        gw("μετάνοιαν", "metanoian", "arrependimento", "G3341", "Subst. fem. acus.", "Conversão genuína da mente e do coração.")
                    )
                )
            )
        ),
        Passage(
            id = "jn1_4",
            testament = Testament.NEW,
            bookNamePt = "1 João",
            bookNameOriginal = "Ἰωάννου Αʹ",
            bookTranslit = "Iōannou A",
            chapter = 4,
            title = "Deus é Amor",
            subtitle = "A essência eterna da natureza divina",
            verseRangeLabel = "8",
            bookOrder = 62,
            section = CanonSection.GENERAL_EPISTLES,
            verses = listOf(
                Verse(
                    id = "jn1_4_8",
                    passageId = "jn1_4",
                    number = 8,
                    originalText = "ὁ μὴ ἀγαπῶν οὐκ ἔγνω τὸν θεόν, ὅτι ὁ θεὸς ἀγάπη ἐστίν.",
                    transliteration = "Ho mē agapōn ouk egnō ton theon, hoti ho theos agapē estin.",
                    ptBrText = "Aquele que não ama não conhece a Deus, porque Deus é amor.",
                    studyNote = "A frase mais profunda sobre Deus em toda a Bíblia: 'ho theos agapē estin'. Não apenas que Deus ama — o amor sacrificial define a própria essência de quem Ele é.",
                    words = listOf(
                        gw("ἀγαπῶν", "agapōn", "aquele que ama", "G25", "Part. pres. ativo nom.", "Amor contínuo e prático pelo próximo."),
                        gw("ἔγνω", "egnō", "conheceu", "G1097", "Verbo aoristo ativo 3ps", "Conhecimento íntimo e relacional."),
                        gw("ὁ θεὸς", "ho theos", "Deus", "G2316", "Art. + Subst. nom.", "O Pai revelado em Cristo."),
                        gw("ἀγάπη", "agapē", "amor", "G26", "Subst. fem. nom.", "Amor puro, eterno e doador.")
                    )
                )
            )
        ),
        Passage(
            id = "jn2_1",
            testament = Testament.NEW,
            bookNamePt = "2 João",
            bookNameOriginal = "Ἰωάννου Βʹ",
            bookTranslit = "Iōannou B",
            chapter = 1,
            title = "Andar na Verdade e no Amor",
            subtitle = "O mandamento antigo e sempre vivo",
            verseRangeLabel = "6",
            bookOrder = 63,
            section = CanonSection.GENERAL_EPISTLES,
            verses = listOf(
                Verse(
                    id = "jn2_1_6",
                    passageId = "jn2_1",
                    number = 6,
                    originalText = "καὶ αὕτη ἐστὶν ἡ ἀγάπη, ἵνα περιπατῶμεν κατὰ τὰς ἐντολὰς αὐτοῦ.",
                    transliteration = "Kai hautē estin hē agapē, hina peripatōmen kata tas entolas autou.",
                    ptBrText = "E o amor é este: que andemos segundo os seus mandamentos.",
                    studyNote = "'Peripatōmen' (andar ao redor, viver diariamente) mostra que verdade e amor caminham sempre juntos na obediência fiel a Deus.",
                    words = listOf(
                        gw("ἡ ἀγάπη", "hē agapē", "o amor", "G26", "Art. + Subst. fem. nom.", "Amor expresso em lealdade concreta."),
                        gw("περιπατῶμεν", "peripatōmen", "andemos / vivamos", "G4043", "Verbo pres. subj. 1pp", "Conduta diária coerente com a fé."),
                        gw("ἐντολὰς", "entolas", "mandamentos", "G1785", "Subst. fem. acus. pl.", "Instruções amorosas do Pai.")
                    )
                )
            )
        ),
        Passage(
            id = "jn3_1",
            testament = Testament.NEW,
            bookNamePt = "3 João",
            bookNameOriginal = "Ἰωάννου Γʹ",
            bookTranslit = "Iōannou G",
            chapter = 1,
            title = "Saúde da Alma",
            subtitle = "Oração pastoral pela prosperidade integral",
            verseRangeLabel = "2",
            bookOrder = 64,
            section = CanonSection.GENERAL_EPISTLES,
            verses = listOf(
                Verse(
                    id = "jn3_1_2",
                    passageId = "jn3_1",
                    number = 2,
                    originalText = "Ἀγαπητέ, περὶ πάντων εὔχομαί σε εὐοδοῦσθαι καὶ ὑγιαίνειν, καθὼς εὐοδοῦταί σου ἡ ψυχή.",
                    transliteration = "Agapēte, peri pantōn euchomai se euodousthai kai hygiainein, kathōs euodoutai sou hē psychē.",
                    ptBrText = "Amado, desejo que te vá bem em todas as coisas e que tenhas saúde, assim como bem vai a tua alma.",
                    studyNote = "'Euodousthai' (εὐοδοῦσθαι) une 'eu' (bem) + 'hodos' (caminho): literalmente 'ter uma boa jornada' — desejo de bem-estar físico, relacional e espiritual.",
                    words = listOf(
                        gw("Ἀγαπητέ", "Agapēte", "amado", "G27", "Adj. vocativo masc.", "Saudação terna do apóstolo idoso."),
                        gw("εὐοδοῦσθαι", "euodousthai", "ir bem / prosperar", "G2137", "Verbo pres. pass. inf.", "Literalmente 'caminhar em boa estrada'."),
                        gw("ὑγιαίνειν", "hygiainein", "ter saúde", "G5198", "Verbo pres. ativo inf.", "Raiz de 'higiene': saúde íntegra."),
                        gw("ἡ ψυχή", "hē psychē", "a alma", "G5590", "Art. + Subst. fem. nom.", "A vida interior florescente em Cristo.")
                    )
                )
            )
        ),
        Passage(
            id = "jud_1",
            testament = Testament.NEW,
            bookNamePt = "Judas",
            bookNameOriginal = "Ἰούδα",
            bookTranslit = "Iouda",
            chapter = 1,
            title = "Aquele Que Pode Guardar-vos",
            subtitle = "Doxologia de alegria e perseverança",
            verseRangeLabel = "24",
            bookOrder = 65,
            section = CanonSection.GENERAL_EPISTLES,
            verses = listOf(
                Verse(
                    id = "jud_1_24",
                    passageId = "jud_1",
                    number = 24,
                    originalText = "Τῷ δὲ δυναμένῳ φυλάξαι ὑμᾶς ἀπταίστους καὶ στῆσαι κατενώπιον τῆς δόξης αὐτοῦ ἀμώμους.",
                    transliteration = "Tō de dynamenō phylaxai hymas aptaistous kai stēsai katenōpion tēs doxēs autou amōmous.",
                    ptBrText = "Ora, àquele que é poderoso para vos guardar de tropeçar e apresentar-vos irrepreensíveis diante da sua glória.",
                    studyNote = "Uma das mais sublimes doxologias do NT: 'aptaistous' (ἀπταίστους) significa 'sem tropeço', assegurando que a fidelidade final depende do poder de Deus.",
                    words = listOf(
                        gw("δυναμένῳ", "dynamenō", "ao que é poderoso", "G1410", "Part. pres. médio dat.", "Capacidade soberana de Deus."),
                        gw("φυλάξαι", "phylaxai", "guardar", "G5442", "Verbo aoristo inf. ativo", "Proteger até a chegada final."),
                        gw("ἀπταίστους", "aptaistous", "sem tropeçar", "G679", "Adj. masc. acus. pl.", "Firmeza garantida pela graça."),
                        gw("ἀμώμους", "amōmous", "irrepreensíveis", "G299", "Adj. masc. acus. pl.", "Sem mancha diante da glória eterna.")
                    )
                )
            )
        )
    )
}
