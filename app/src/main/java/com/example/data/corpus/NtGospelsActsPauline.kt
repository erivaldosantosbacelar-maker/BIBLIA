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

object NtGospelsActsPauline {
    val passages: List<Passage> = listOf(
        Passage(
            id = "mrk_10",
            testament = Testament.NEW,
            bookNamePt = "Marcos",
            bookNameOriginal = "Κατὰ Μᾶρκον",
            bookTranslit = "Kata Markon",
            chapter = 10,
            title = "O Filho do Homem Veio Servir",
            subtitle = "A grandeza do serviço e do resgate",
            verseRangeLabel = "45",
            bookOrder = 41,
            section = CanonSection.GOSPELS,
            verses = listOf(
                Verse(
                    id = "mrk_10_45",
                    passageId = "mrk_10",
                    number = 45,
                    originalText = "καὶ γὰρ ὁ υἱὸς τοῦ ἀνθρώπου οὐκ ἦλθεν διακονηθῆναι ἀλλὰ διακονῆσαι καὶ δοῦναι τὴν ψυχὴν αὐτοῦ λύτρον ἀντὶ πολλῶν.",
                    transliteration = "Kai gar ho huios tou anthrōpou ouk ēlthen diakonēthēnai alla diakonēsai kai dounai tēn psychēn autou lytron anti pollōn.",
                    ptBrText = "Pois o próprio Filho do Homem não veio para ser servido, mas para servir e dar a sua vida em resgate por muitos.",
                    studyNote = "Versículo-chave do Evangelho de Marcos. 'Lytron' (λύτρον) era o preço pago para libertar cativos e escravos — a essência redentora da cruz.",
                    words = listOf(
                        gw("διακονῆσαι", "diakonēsai", "servir", "G1247", "Verbo aoristo inf. ativo", "Raiz de 'diácono': serviço humilde e prático."),
                        gw("τὴν ψυχὴν", "tēn psychēn", "a vida / alma", "G5590", "Art. + Subst. fem. acus.", "A própria vida entregue voluntariamente."),
                        gw("λύτρον", "lytron", "resgate", "G3083", "Subst. neutro acus.", "Preço de libertação de cativos."),
                        gw("ἀντὶ πολλῶν", "anti pollōn", "em lugar de muitos", "G473", "Prep. + Adj. gen. pl.", "Substituição amorosa em favor da humanidade.")
                    )
                )
            )
        ),
        Passage(
            id = "luk_2",
            testament = Testament.NEW,
            bookNamePt = "Lucas",
            bookNameOriginal = "Κατὰ Λουκᾶν",
            bookTranslit = "Kata Loukan",
            chapter = 2,
            title = "Boas Novas de Grande Alegria",
            subtitle = "O anúncio do nascimento do Salvador",
            verseRangeLabel = "10–11",
            bookOrder = 42,
            section = CanonSection.GOSPELS,
            verses = listOf(
                Verse(
                    id = "luk_2_10",
                    passageId = "luk_2",
                    number = 10,
                    originalText = "Μὴ φοβεῖσθε· ἰδοὺ γὰρ εὐαγγελίζομαι ὑμῖν χαρὰν μεγάλην ἥτις ἔσται παντὶ τῷ λαῷ.",
                    transliteration = "Mē phobeisthe; idou gar euangelizomai hymin charan megalēn hētis estai panti tō laō.",
                    ptBrText = "Não temais; eis aqui vos trago boas novas de grande alegria, que o será para todo o povo.",
                    studyNote = "'Euangelizomai' (εὐαγγελίζομαι) é a raiz de 'evangelho': anunciar uma notícia real de vitória e paz que transforma toda a história.",
                    words = listOf(
                        gw("Μὴ φοβεῖσθε", "Mē phobeisthe", "não temais", "G5399", "Neg. + Verbo pres. impv.", "Saudação divina que dissipa o medo."),
                        gw("εὐαγγελίζομαι", "euangelizomai", "anuncio boas novas", "G2097", "Verbo pres. médio 1ps", "Proclamar o evangelho redentor."),
                        gw("χαρὰν μεγάλην", "charan megalēn", "grande alegria", "G5479", "Subst. + Adj. fem. acus.", "Júbilo profundo que nasce da graça."),
                        gw("παντὶ τῷ λαῷ", "panti tō laō", "para todo o povo", "G2992", "Adj. + Art. + Subst. dat.", "Alcance inclusivo da salvação.")
                    )
                ),
                Verse(
                    id = "luk_2_11",
                    passageId = "luk_2",
                    number = 11,
                    originalText = "ὅτι ἐτέχθη ὑμῖν σήμερον σωτὴρ ὅς ἐστιν χριστὸς κύριος ἐν πόλει Δαυίδ.",
                    transliteration = "Hoti etechthē hymin sēmeron sōtēr hos estin Christos kyrios en polei Dauid.",
                    ptBrText = "Hoje, na cidade de Davi, vos nasceu o Salvador, que é Cristo, o Senhor.",
                    studyNote = "Três títulos majestosos convergem no recém-nascido: 'Sōtēr' (Salvador), 'Christos' (Messias/Ungido) e 'Kyrios' (Senhor, equivalente grego de YHWH na Septuaginta).",
                    words = listOf(
                        gw("σήμερον", "sēmeron", "hoje", "G4594", "Advérbio temporal", "A plenitude do tempo chegou."),
                        gw("σωτὴρ", "sōtēr", "Salvador", "G4990", "Subst. masc. nom.", "Libertador e restaurador da humanidade."),
                        gw("χριστὸς", "Christos", "Cristo / Messias", "G5547", "Subst. masc. nom.", "O Ungido prometido nas Escrituras."),
                        gw("κύριος", "kyrios", "Senhor", "G2962", "Subst. masc. nom.", "Soberania divina plena.")
                    )
                )
            )
        ),
        Passage(
            id = "act_1",
            testament = Testament.NEW,
            bookNamePt = "Atos",
            bookNameOriginal = "Πράξεις Ἀποστόλων",
            bookTranslit = "Praxeis Apostolōn",
            chapter = 1,
            title = "Poder e Testemunho",
            subtitle = "Sereis minhas testemunhas até os confins da terra",
            verseRangeLabel = "8",
            bookOrder = 44,
            section = CanonSection.ACTS,
            verses = listOf(
                Verse(
                    id = "act_1_8",
                    passageId = "act_1",
                    number = 8,
                    originalText = "ἀλλὰ λήμψεσθε δύναμιν ἐπελθόντος τοῦ ἁγίου πνεύματος ἐφ᾽ ὑμᾶς, καὶ ἔσεσθέ μου μάρτυρες.",
                    transliteration = "Alla lēmpsesthe dynamin epelthontos tou hagiou pneumatos eph' hymas, kai esesthe mou martyres.",
                    ptBrText = "Mas recebereis poder, ao descer sobre vós o Espírito Santo, e sereis minhas testemunhas.",
                    studyNote = "'Martyres' (μάρτυρες) deu origem à palavra 'mártir', mas seu sentido primário é 'testemunha ocular' que compartilha o que viu e viveu com Jesus.",
                    words = listOf(
                        gw("λήμψεσθε", "lēmpsesthe", "recebereis", "G2983", "Verbo fut. médio 2pp", "Dom gracioso concedido pelo alto."),
                        gw("δύναμιν", "dynamin", "poder", "G1411", "Subst. fem. acus.", "Capacitação espiritual viva do Espírito."),
                        gw("ἁγίου πνεύματος", "hagiou pneumatos", "do Espírito Santo", "G4151", "Adj. + Subst. gen. sing.", "O Consolador prometido pelo Pai."),
                        gw("μάρτυρες", "martyres", "testemunhas", "G3144", "Subst. masc. nom. pl.", "Mensageiros fiéis da ressurreição.")
                    )
                )
            )
        ),
        Passage(
            id = "cor2_5",
            testament = Testament.NEW,
            bookNamePt = "2 Coríntios",
            bookNameOriginal = "Πρὸς Κορινθίους Βʹ",
            bookTranslit = "Pros Korinthious B",
            chapter = 5,
            title = "Nova Criação em Cristo",
            subtitle = "As coisas velhas já passaram",
            verseRangeLabel = "17",
            bookOrder = 47,
            section = CanonSection.PAULINE_EPISTLES,
            verses = listOf(
                Verse(
                    id = "cor2_5_17",
                    passageId = "cor2_5",
                    number = 17,
                    originalText = "ὥστε εἴ τις ἐν Χριστῷ, καινὴ κτίσις· τὰ ἀρχαῖα παρῆλθεν, ἰδοὺ γέγονεν καινά.",
                    transliteration = "Hōste ei tis en Christō, kainē ktisis; ta archaia parēlthen, idou gegonen kaina.",
                    ptBrText = "Assim que, se alguém está em Cristo, nova criatura é; as coisas velhas já passaram; eis que tudo se fez novo.",
                    studyNote = "'Kainē ktisis' (καινὴ κτίσις) significa literalmente 'nova criação' — evocando Gênesis 1: o mesmo Deus que criou o universo inaugura uma nova criação no coração redimido.",
                    words = listOf(
                        gw("ἐν Χριστῷ", "en Christō", "em Cristo", "G5547", "Prep. + Nome próprio dat.", "União espiritual viva com o Salvador."),
                        gw("καινὴ", "kainē", "nova (renovada)", "G2537", "Adj. fem. nom.", "Novidade de natureza e qualidade eterna."),
                        gw("κτίσις", "ktisis", "criação / criatura", "G2937", "Subst. fem. nom.", "Ato criador soberano de Deus."),
                        gw("παρῆλθεν", "parēlthen", "passaram", "G3928", "Verbo aoristo ativo 3ps", "A antiga ordem ficou definitivamente para trás.")
                    )
                )
            )
        ),
        Passage(
            id = "gal_2",
            testament = Testament.NEW,
            bookNamePt = "Gálatas",
            bookNameOriginal = "Πρὸς Γαλάτας",
            bookTranslit = "Pros Galatas",
            chapter = 2,
            title = "Cristo Vive em Mim",
            subtitle = "A vida vivida pela fé no Filho de Deus",
            verseRangeLabel = "20",
            bookOrder = 48,
            section = CanonSection.PAULINE_EPISTLES,
            verses = listOf(
                Verse(
                    id = "gal_2_20",
                    passageId = "gal_2",
                    number = 20,
                    originalText = "Χριστῷ συνεσταύρωμαι· ζῶ δὲ οὐκέτι ἐγώ, ζῇ δὲ ἐν ἐμοὶ Χριστός.",
                    transliteration = "Christō synestaurōmai; zō de ouketi egō, zē de en emoi Christos.",
                    ptBrText = "Estou crucificado com Cristo; e já não sou eu quem vive, mas Cristo vive em mim.",
                    studyNote = "'Synestaurōmai' está no tempo perfeito grego: um evento definitivo cujos frutos continuam vivos hoje — nova identidade marcada pela liberdade da graça.",
                    words = listOf(
                        gw("συνεσταύρωμαι", "synestaurōmai", "fui crucificado com", "G4957", "Verbo perf. pass. 1ps", "Unidos a Cristo na morte do velho eu."),
                        gw("ζῶ", "zō", "vivo", "G2198", "Verbo pres. ativo 1ps", "Nova existência espiritual."),
                        gw("ἐν ἐμοὶ", "en emoi", "em mim", "G1473", "Prep. + Pron. dat. 1ps", "Habitação pessoal do Senhor."),
                        gw("Χριστός", "Christos", "Cristo", "G5547", "Nome próprio nom.", "O centro e a fonte da nova vida.")
                    )
                )
            )
        ),
        Passage(
            id = "col_1",
            testament = Testament.NEW,
            bookNamePt = "Colossenses",
            bookNameOriginal = "Πρὸς Κολοσσαεῖς",
            bookTranslit = "Pros Kolossaeis",
            chapter = 1,
            title = "A Supremacia de Cristo",
            subtitle = "Imagem do Deus invisível",
            verseRangeLabel = "15–16",
            bookOrder = 51,
            section = CanonSection.PAULINE_EPISTLES,
            verses = listOf(
                Verse(
                    id = "col_1_15",
                    passageId = "col_1",
                    number = 15,
                    originalText = "ὅς ἐστιν εἰκὼν τοῦ θεοῦ τοῦ ἀοράτου, πρωτότοκος πάσης κτίσεως.",
                    transliteration = "Hos estin eikōn tou theou tou aoratou, prōtotokos pasēs ktiseōs.",
                    ptBrText = "Ele é a imagem do Deus invisível, o primogênito de toda a criação.",
                    studyNote = "'Eikōn' (εἰκών) significa a manifestação visível e exata da essência divina. 'Prōtotokos' indica posição suprema de preeminência e herança sobre toda a criação.",
                    words = listOf(
                        gw("εἰκὼν", "eikōn", "imagem exata", "G1504", "Subst. fem. nom.", "Revelação plena do Pai em forma visível."),
                        gw("ἀοράτου", "aoratou", "invisível", "G517", "Adj. masc. gen.", "O Deus transcendente revelado no Filho."),
                        gw("πρωτότοκος", "prōtotokos", "primogênito / supremo", "G4416", "Adj. masc. nom.", "Título de honra, soberania e preeminência.")
                    )
                ),
                Verse(
                    id = "col_1_16",
                    passageId = "col_1",
                    number = 16,
                    originalText = "ὅτι ἐν αὐτῷ ἐκτίσθη τὰ πάντα ἐν τοῖς οὐρανοῖς καὶ ἐπὶ τῆς γῆς.",
                    transliteration = "Hoti en autō ektisthē ta panta en tois ouranois kai epi tēs gēs.",
                    ptBrText = "Pois nele foram criadas todas as coisas nos céus e sobre a terra.",
                    studyNote = "O verbo 'ektisthē' ecoa a criação soberana: Cristo não é parte da criação, mas o próprio agente e propósito de tudo o que existe.",
                    words = listOf(
                        gw("ἐν αὐτῷ", "en autō", "nele", "G846", "Prep. + Pron. dat. 3ms", "A esfera de toda a criação."),
                        gw("ἐκτίσθη", "ektisthē", "foram criadas", "G2936", "Verbo aoristo pass. 3ps", "Ato criador definitivo de Deus."),
                        gw("τὰ πάντα", "ta panta", "todas as coisas", "G3956", "Art. + Adj. neutro pl.", "O cosmos inteiro, visível e invisível.")
                    )
                )
            )
        ),
        Passage(
            id = "th1_5",
            testament = Testament.NEW,
            bookNamePt = "1 Tessalonicenses",
            bookNameOriginal = "Πρὸς Θεσσαλονικεῖς Αʹ",
            bookTranslit = "Pros Thessalonikeis A",
            chapter = 5,
            title = "Alegria, Oração e Gratidão",
            subtitle = "A vontade de Deus em Cristo Jesus",
            verseRangeLabel = "16–18",
            bookOrder = 52,
            section = CanonSection.PAULINE_EPISTLES,
            verses = listOf(
                Verse(
                    id = "th1_5_16",
                    passageId = "th1_5",
                    number = 16,
                    originalText = "πάντοτε χαίρετε, ἀδιαλείπτως προσεύχεσθε, ἐν παντὶ εὐχαριστεῖτε.",
                    transliteration = "Pantote chairete, adialeiptōs proseuchesthe, en panti eucharisteite.",
                    ptBrText = "Regozijai-vos sempre. Orai sem cessar. Em tudo dai graças.",
                    studyNote = "Três imperativos no tempo presente indicam um estilo de vida contínuo: 'adialeiptōs' (ἀδιαλείπτως) era usado para uma tosse persistente — oração como respiração natural da alma.",
                    words = listOf(
                        gw("πάντοτε χαίρετε", "pantote chairete", "alegrai-vos sempre", "G5463", "Adv. + Verbo pres. impv.", "Júbilo ancorado em Deus."),
                        gw("ἀδιαλείπτως", "adialeiptōs", "sem cessar", "G89", "Advérbio", "De forma constante e perseverante."),
                        gw("προσεύχεσθε", "proseuchesthe", "orai", "G4336", "Verbo pres. médio impv.", "Diálogo aberto e contínuo com o Pai."),
                        gw("εὐχαριστεῖτε", "eucharisteite", "dai graças", "G2168", "Verbo pres. ativo impv.", "Raiz de 'eucaristia': gratidão em toda circunstância.")
                    )
                )
            )
        ),
        Passage(
            id = "th2_3",
            testament = Testament.NEW,
            bookNamePt = "2 Tessalonicenses",
            bookNameOriginal = "Πρὸς Θεσσαλονικεῖς Βʹ",
            bookTranslit = "Pros Thessalonikeis B",
            chapter = 3,
            title = "O Senhor é Fiel",
            subtitle = "Firmeza e proteção contra o mal",
            verseRangeLabel = "3",
            bookOrder = 53,
            section = CanonSection.PAULINE_EPISTLES,
            verses = listOf(
                Verse(
                    id = "th2_3_3",
                    passageId = "th2_3",
                    number = 3,
                    originalText = "πιστὸς δέ ἐστιν ὁ κύριος, ὃς στηρίξει ὑμᾶς καὶ φυλάξει ἀπὸ τοῦ πονηροῦ.",
                    transliteration = "Pistos de estin ho kyrios, hos stērixei hymas kai phylaxei apo tou ponērou.",
                    ptBrText = "Mas fiel é o Senhor, que vos confirmará e guardará do maligno.",
                    studyNote = "'Stērixei' significa firmar solidamente como alicerce, enquanto 'phylaxei' descreve a vigilância protetora de um guarda atento.",
                    words = listOf(
                        gw("πιστὸς", "pistos", "fiel", "G4103", "Adj. masc. nom.", "Absolutamente digno de confiança."),
                        gw("στηρίξει", "stērixei", "confirmará / firmará", "G4741", "Verbo fut. ativo 3ps", "Estabelecer com segurança inabalável."),
                        gw("φυλάξει", "phylaxei", "guardará / protegerá", "G5442", "Verbo fut. ativo 3ps", "Proteger como sentinela."),
                        gw("τοῦ πονηροῦ", "tou ponērou", "do maligno / mal", "G4190", "Art. + Adj. gen. sing.", "Livramento da oposição espiritual.")
                    )
                )
            )
        ),
        Passage(
            id = "ti1_2",
            testament = Testament.NEW,
            bookNamePt = "1 Timóteo",
            bookNameOriginal = "Πρὸς Τιμόθεον Αʹ",
            bookTranslit = "Pros Timotheon A",
            chapter = 2,
            title = "Um Só Mediador",
            subtitle = "Cristo Jesus, ponte entre Deus e a humanidade",
            verseRangeLabel = "5",
            bookOrder = 54,
            section = CanonSection.PAULINE_EPISTLES,
            verses = listOf(
                Verse(
                    id = "ti1_2_5",
                    passageId = "ti1_2",
                    number = 5,
                    originalText = "εἷς γὰρ θεός, εἷς καὶ μεσίτης θεοῦ καὶ ἀνθρώπων, ἄνθρωπος Χριστὸς Ἰησοῦς.",
                    transliteration = "Heis gar theos, heis kai mesitēs theou kai anthrōpōn, anthrōpos Christos Iēsous.",
                    ptBrText = "Porque há um só Deus e um só mediador entre Deus e os homens, Cristo Jesus, homem.",
                    studyNote = "'Mesitēs' (μεσίτης) designava quem se coloca exatamente 'no meio' ('mesos') de duas partes para estabelecer paz e reconciliação definitiva.",
                    words = listOf(
                        gw("εἷς", "heis", "um só", "G1520", "Numeral masc. nom.", "Eco do Shemá de Deuteronômio 6:4."),
                        gw("μεσίτης", "mesitēs", "mediador", "G3316", "Subst. masc. nom.", "Aquele que une e reconcilia duas partes."),
                        gw("ἀνθρώπων", "anthrōpōn", "dos seres humanos", "G444", "Subst. masc. gen. pl.", "Toda a humanidade alcançada pela graça."),
                        gw("Χριστὸς Ἰησοῦς", "Christos Iēsous", "Cristo Jesus", "G5547", "Nome próprio nom.", "O verdadeiro Deus feito verdadeiro homem.")
                    )
                )
            )
        ),
        Passage(
            id = "ti2_3",
            testament = Testament.NEW,
            bookNamePt = "2 Timóteo",
            bookNameOriginal = "Πρὸς Τιμόθεον Βʹ",
            bookTranslit = "Pros Timotheon B",
            chapter = 3,
            title = "Inspirada por Deus",
            subtitle = "O sopro vivo das Escrituras",
            verseRangeLabel = "16",
            bookOrder = 55,
            section = CanonSection.PAULINE_EPISTLES,
            verses = listOf(
                Verse(
                    id = "ti2_3_16",
                    passageId = "ti2_3",
                    number = 16,
                    originalText = "πᾶσα γραφὴ θεόπνευστος καὶ ὠφέλιμος πρὸς διδασκαλίαν.",
                    transliteration = "Pasa graphē theopneustos kai ōphelimos pros didaskalian.",
                    ptBrText = "Toda Escritura é inspirada por Deus e útil para o ensino.",
                    studyNote = "'Theopneustos' (θεόπνευστος) une 'theos' (Deus) e 'pneō' (soprar): literalmente 'soprada por Deus' — evocando o mesmo sopro criador de Gênesis 2:7.",
                    words = listOf(
                        gw("πᾶσα γραφὴ", "pasa graphē", "toda Escritura", "G1124", "Adj. + Subst. fem. nom.", "O conjunto sagrado da Palavra escrita."),
                        gw("θεόπνευστος", "theopneustos", "soprada / inspirada por Deus", "G2315", "Adj. masc./fem. nom.", "Literalmente 'expirada por Deus'."),
                        gw("ὠφέλιμος", "ōphelimos", "útil / proveitosa", "G5624", "Adj. fem. nom.", "Eficaz para formar caráter e sabedoria."),
                        gw("διδασκαλίαν", "didaskalian", "ensino", "G1319", "Subst. fem. acus.", "Instrução sólida e fiel na verdade.")
                    )
                )
            )
        ),
        Passage(
            id = "tit_3",
            testament = Testament.NEW,
            bookNamePt = "Tito",
            bookNameOriginal = "Πρὸς Τίτον",
            bookTranslit = "Pros Titon",
            chapter = 3,
            title = "Salvos Pela Misericórdia",
            subtitle = "Lavagem da regeneração e renovação",
            verseRangeLabel = "5",
            bookOrder = 56,
            section = CanonSection.PAULINE_EPISTLES,
            verses = listOf(
                Verse(
                    id = "tit_3_5",
                    passageId = "tit_3",
                    number = 5,
                    originalText = "οὐκ ἐξ ἔργων τῶν ἐν δικαιοσύνῃ ἀλλὰ κατὰ τὸ αὐτοῦ ἔλεος ἔσωσεν ἡμᾶς.",
                    transliteration = "Ouk ex ergōn tōn en dikaiosynē alla kata to autou eleos esōsen hēmas.",
                    ptBrText = "Não por obras de justiça praticadas por nós, mas segundo a sua misericórdia, ele nos salvou.",
                    studyNote = "'Eleos' (ἔλεος) traduz frequentemente o hebraico 'chesed': compaixão ativa que se inclina para resgatar quem não pode se salvar sozinho.",
                    words = listOf(
                        gw("οὐκ ἐξ ἔργων", "ouk ex ergōn", "não por obras", "G2041", "Neg. + Prep. + Subst. gen.", "A salvação não é conquista humana."),
                        gw("ἔλεος", "eleos", "misericórdia", "G1656", "Subst. neutro acus.", "Compaixão fiel e imerecida."),
                        gw("ἔσωσεν", "esōsen", "salvou", "G4982", "Verbo aoristo ativo 3ps", "Ação resgatadora decisiva de Deus.")
                    )
                )
            )
        ),
        Passage(
            id = "phm_1",
            testament = Testament.NEW,
            bookNamePt = "Filemom",
            bookNameOriginal = "Πρὸς Φιλήμονα",
            bookTranslit = "Pros Philēmona",
            chapter = 1,
            title = "Irmão Amado",
            subtitle = "O evangelho que transforma relações",
            verseRangeLabel = "16",
            bookOrder = 57,
            section = CanonSection.PAULINE_EPISTLES,
            verses = listOf(
                Verse(
                    id = "phm_1_16",
                    passageId = "phm_1",
                    number = 16,
                    originalText = "οὐκέτι ὡς δοῦλον ἀλλ᾽ ὑπὲρ δοῦλον, ἀδελφὸν ἀγαπητόν.",
                    transliteration = "Ouketi hōs doulon all' hyper doulon, adelphon agapēton.",
                    ptBrText = "Não já como servo, antes mais do que servo, como irmão amado.",
                    studyNote = "Em apenas 25 versículos, a carta a Filemom dissolve fronteiras sociais antigas: em Cristo, Onésimo deixa de ser apenas 'doulos' para ser acolhido como 'adelphon agapēton'.",
                    words = listOf(
                        gw("οὐκέτι", "ouketi", "não mais", "G3765", "Advérbio temporal", "Ruptura transformadora com o passado."),
                        gw("δοῦλον", "doulon", "servo / escravo", "G1401", "Subst. masc. acus.", "Antiga condição social."),
                        gw("ἀδελφὸν", "adelphon", "irmão", "G80", "Subst. masc. acus.", "Nova igualdade na família de Deus."),
                        gw("ἀγαπητόν", "agapēton", "amado", "G27", "Adj. masc. acus.", "Acolhido com verdadeiro amor ágape.")
                    )
                )
            )
        )
    )
}
