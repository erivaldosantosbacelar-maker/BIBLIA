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

object OtPentateuchAndHistorical {
    val passages: List<Passage> = listOf(
        Passage(
            id = "lev_19",
            testament = Testament.OLD,
            bookNamePt = "Levítico",
            bookNameOriginal = "וַיִּקְרָא",
            bookTranslit = "Vayiqra",
            chapter = 19,
            title = "Amar o Próximo",
            subtitle = "O chamado à santidade prática e amor leal",
            verseRangeLabel = "18",
            bookOrder = 3,
            section = CanonSection.PENTATEUCH,
            verses = listOf(
                Verse(
                    id = "lev_19_18",
                    passageId = "lev_19",
                    number = 18,
                    originalText = "וְאָהַבְתָּ לְרֵעֲךָ כָּמוֹךָ אֲנִי יְהוָה",
                    transliteration = "Ve'ahavta lere'acha kamocha; ani YHWH.",
                    ptBrText = "Amarás o teu próximo como a ti mesmo. Eu sou o Senhor.",
                    studyNote = "Citado por Jesus como o segundo maior mandamento (Mt 22:39), este verso une o amor relacional ('ahavta') à identidade santa de Deus ('Ani YHWH').",
                    words = listOf(
                        hw("וְאָהַבְתָּ", "ve'ahavta", "e amarás", "H157", "Verbo Qal weqatal 2ms", "Amor de aliança expresso em justiça e bondade concreta."),
                        hw("לְרֵעֲךָ", "lere'acha", "o teu próximo", "H7453", "Prep. + Subst. masc. + suf. 2ms", "Companheiro, vizinho ou semelhante."),
                        hw("כָּמוֹךָ", "kamocha", "como a ti mesmo", "H3644", "Prep. + suf. 2ms", "Na mesma medida de cuidado e dignidade."),
                        hw("אֲנִי", "ani", "Eu [sou]", "H589", "Pron. pessoal 1cs", "Autoidentificação solene."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "Fundamento moral do mandamento.")
                    )
                )
            )
        ),
        Passage(
            id = "jos_1",
            testament = Testament.OLD,
            bookNamePt = "Josué",
            bookNameOriginal = "יְהוֹשֻׁעַ",
            bookTranslit = "Yehoshua",
            chapter = 1,
            title = "Coragem e Presença",
            subtitle = "Sê forte e corajoso na travessia",
            verseRangeLabel = "9",
            bookOrder = 6,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "jos_1_9",
                    passageId = "jos_1",
                    number = 9,
                    originalText = "חֲזַק וֶאֱמָץ אַל־תַּעֲרֹץ וְאַל־תֵּחָת כִּי עִמְּךָ יְהוָה אֱלֹהֶיךָ בְּכֹל אֲשֶׁר תֵּלֵךְ",
                    transliteration = "Chazaq ve'emats, al-ta'arots ve'al-techat; ki imecha YHWH Eloheicha bechol asher telech.",
                    ptBrText = "Sê forte e corajoso; não temas, nem te espantes, porque o Senhor, teu Deus, é contigo por onde quer que andares.",
                    studyNote = "O par imperativo 'chazaq ve'emats' (forte nas mãos e firme no coração) aparece três vezes no capítulo, sempre ancorado na promessa 'imecha YHWH' (o Senhor está contigo).",
                    words = listOf(
                        hw("חֲזַק", "chazaq", "sê forte", "H2388", "Verbo Qal impv. 2ms", "Firmeza vigorosa para agir."),
                        hw("וֶאֱמָץ", "ve'emats", "e corajoso", "H553", "Conj. + Verbo Qal impv. 2ms", "Bravura e resolução interior."),
                        hw("אַל־תַּעֲרֹץ", "al-ta'arots", "não temas", "H6206", "Neg. + Verbo Qal impf. 2ms", "Não te apavores diante do desafio."),
                        hw("עִמְּךָ", "imecha", "contigo", "H5973", "Prep. + suf. 2ms", "A presença ativa de Deus como garantia."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "O Deus fiel da promessa."),
                        hw("תֵּלֵךְ", "telech", "andares", "H1980", "Verbo Qal impf. 2ms", "Em todo passo e jornada.")
                    )
                )
            )
        ),
        Passage(
            id = "jdg_6",
            testament = Testament.OLD,
            bookNamePt = "Juízes",
            bookNameOriginal = "שׁוֹפְטִים",
            bookTranslit = "Shoftim",
            chapter = 6,
            title = "O Chamado de Gideão",
            subtitle = "O Senhor é contigo, homem valente",
            verseRangeLabel = "12",
            bookOrder = 7,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "jdg_6_12",
                    passageId = "jdg_6",
                    number = 12,
                    originalText = "וַיֹּאמֶר אֵלָיו יְהוָה עִמְּךָ גִּבּוֹר הֶחָיִל",
                    transliteration = "Vayómer elav: YHWH imecha, gibor hecháyil.",
                    ptBrText = "E disse-lhe: O Senhor é contigo, homem valente.",
                    studyNote = "Deus chama Gideão de 'gibor hecháyil' (guerreiro de valor) enquanto ele ainda se escondia no lagar — revelando o olhar gracioso que vê o propósito antes da conquista.",
                    words = listOf(
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "Fonte real de toda força."),
                        hw("עִמְּךָ", "imecha", "é contigo", "H5973", "Prep. + suf. 2ms", "Presença que transforma fragilidade em coragem."),
                        hw("גִּבּוֹר", "gibor", "valente / herói", "H1368", "Adj./Subst. masc. sing.", "Pessoa de força e caráter firme."),
                        hw("הֶחָיִל", "hecháyil", "de valor / vigor", "H2428", "Art. + Subst. masc. sing.", "Virtude, capacidade e bravura.")
                    )
                )
            )
        ),
        Passage(
            id = "rut_1",
            testament = Testament.OLD,
            bookNamePt = "Rute",
            bookNameOriginal = "רוּת",
            bookTranslit = "Rut",
            chapter = 1,
            title = "Fidelidade de Rute",
            subtitle = "O teu povo é o meu povo",
            verseRangeLabel = "16",
            bookOrder = 8,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "rut_1_16",
                    passageId = "rut_1",
                    number = 16,
                    originalText = "כִּי אֶל־אֲשֶׁר תֵּלְכִי אֵלֵךְ עַמֵּךְ עַמִּי וֵאלֹהַיִךְ אֱלֹהָי",
                    transliteration = "Ki el-asher telechi elech; amech ami, ve'Elohayich Elohai.",
                    ptBrText = "Porque aonde quer que fores, irei eu; o teu povo é o meu povo, e o teu Deus é o meu Deus.",
                    studyNote = "O livro de Rute é um monumento ao 'chesed' (amor leal e sacrificial). Uma moabita abraça o Deus de Israel e se torna bisavó do rei Davi e ancestral do Messias.",
                    words = listOf(
                        hw("תֵּלְכִי", "telechi", "fores", "H1980", "Verbo Qal impf. 2fs", "Caminhar junto na adversidade."),
                        hw("אֵלֵךְ", "elech", "irei", "H1980", "Verbo Qal impf. 1cs", "Compromisso incondicional."),
                        hw("עַמֵּךְ", "amech", "teu povo", "H5971", "Subst. masc. + suf. 2fs", "Comunidade de fé e pertencimento."),
                        hw("עַמִּי", "ami", "meu povo", "H5971", "Subst. masc. + suf. 1cs", "Adoção voluntária da família da aliança."),
                        hw("אֱלֹהַיִךְ", "Elohayich", "teu Deus", "H430", "Subst. pl. + suf. 2fs", "O Deus vivo de Israel."),
                        hw("אֱלֹהָי", "Elohai", "meu Deus", "H430", "Subst. pl. + suf. 1cs", "Profissão pessoal de fé.")
                    )
                )
            )
        ),
        Passage(
            id = "sa1_16",
            testament = Testament.OLD,
            bookNamePt = "1 Samuel",
            bookNameOriginal = "שְׁמוּאֵל א׳",
            bookTranslit = "Shmuel Alef",
            chapter = 16,
            title = "O Olhar de Deus",
            subtitle = "O Senhor olha para o coração",
            verseRangeLabel = "7",
            bookOrder = 9,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "sa1_16_7",
                    passageId = "sa1_16",
                    number = 7,
                    originalText = "כִּי הָאָדָם יִרְאֶה לַעֵינַיִם וַיהוָה יִרְאֶה לַלֵּבָב",
                    transliteration = "Ki ha'adam yir'eh la'eináyim, vaYHWH yir'eh lalevav.",
                    ptBrText = "Porque o homem vê o que está diante dos olhos, porém o Senhor olha para o coração.",
                    studyNote = "Enquanto o julgamento humano para na aparência exterior ('eináyim'), 'levav' (לֵבָב) indica o centro mais profundo da consciência, intenção e lealdade.",
                    words = listOf(
                        hw("הָאָדָם", "ha'adam", "o ser humano", "H120", "Art. + Subst. masc. sing.", "Perspectiva humana limitada."),
                        hw("יִרְאֶה", "yir'eh", "vê / olha", "H7200", "Verbo Qal impf. 3ms", "Perceber e avaliar."),
                        hw("לַעֵינַיִם", "la'eináyim", "para os olhos", "H5869", "Prep. + Art. + Subst. dual", "Aparência visível exterior."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "O único que sonda plenamente o ser."),
                        hw("לַלֵּבָב", "lalevav", "para o coração", "H3824", "Prep. + Art. + Subst. masc.", "Caráter interior, mente e vontade.")
                    )
                )
            )
        ),
        Passage(
            id = "sa2_7",
            testament = Testament.OLD,
            bookNamePt = "2 Samuel",
            bookNameOriginal = "שְׁמוּאֵל ב׳",
            bookTranslit = "Shmuel Bet",
            chapter = 7,
            title = "A Aliança Davídica",
            subtitle = "Um trono firme para sempre",
            verseRangeLabel = "16",
            bookOrder = 10,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "sa2_7_16",
                    passageId = "sa2_7",
                    number = 16,
                    originalText = "וְנֶאְמַן בֵּיתְךָ וּמַמְלַכְתְּךָ עַד־עוֹלָם כִּסְאֲךָ יִהְיֶה נָכוֹן עַד־עוֹלָם",
                    transliteration = "Vene'eman beitcha umamlachtecha ad-olam; kis'acha yihyeh nachon ad-olam.",
                    ptBrText = "A tua casa e o teu reino serão firmes para sempre; o teu trono será estabelecido eternamente.",
                    studyNote = "'Ne'eman' (נֶאְמַן) compartilha a raiz de 'amém' e 'emet' (fidelidade firme). Esta promessa messiânica alcança cumprimento definitivo em Jesus Cristo.",
                    words = listOf(
                        hw("וְנֶאְמַן", "vene'eman", "e será firme", "H539", "Conj. + Verbo Nifal weqatal", "Raiz אמן: estável, fidedigno e seguro."),
                        hw("בֵּיתְךָ", "beitcha", "tua casa / dinastia", "H1004", "Subst. masc. + suf. 2ms", "Linhagem real de Davi."),
                        hw("וּמַמְלַכְתְּךָ", "umamlachtecha", "e teu reino", "H4467", "Conj. + Subst. fem. + suf. 2ms", "Governo real prometido."),
                        hw("כִּסְאֲךָ", "kis'acha", "teu trono", "H3678", "Subst. masc. + suf. 2ms", "Autoridade soberana."),
                        hw("עַד־עוֹלָם", "ad-olam", "para sempre", "H5769", "Prep. + Subst. masc.", "Eternidade sem fim.")
                    )
                )
            )
        ),
        Passage(
            id = "ki1_3",
            testament = Testament.OLD,
            bookNamePt = "1 Reis",
            bookNameOriginal = "מְלָכִים א׳",
            bookTranslit = "Melachim Alef",
            chapter = 3,
            title = "A Oração de Salomão",
            subtitle = "Um coração que sabe ouvir e discernir",
            verseRangeLabel = "9",
            bookOrder = 11,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "ki1_3_9",
                    passageId = "ki1_3",
                    number = 9,
                    originalText = "וְנָתַתָּ לְעַבְדְּךָ לֵב שֹׁמֵעַ לְהָבִין בֵּין־טוֹב לְרָע",
                    transliteration = "Venatata le'avdecha lev shomea, lehavin bein-tov lera.",
                    ptBrText = "Dá, pois, ao teu servo um coração compreensivo, para discernir entre o bem e o mal.",
                    studyNote = "Literalmente Salomão pede um 'lev shomea' (לֵב שֹׁמֵעַ) — um 'coração que escuta'! A verdadeira sabedoria bíblica nasce da humildade que ouve a Deus.",
                    words = listOf(
                        hw("וְנָתַתָּ", "venatata", "e dá / concede", "H5414", "Verbo Qal weqatal 2ms", "Súplica humilde por dom divino."),
                        hw("לְעַבְדְּךָ", "le'avdecha", "ao teu servo", "H5650", "Prep. + Subst. + suf. 2ms", "Mesmo rei, Salomão se reconhece servo."),
                        hw("לֵב", "lev", "coração", "H3820", "Subst. masc. sing.", "Sede do discernimento e da ética."),
                        hw("שֹׁמֵעַ", "shomea", "que ouve", "H8085", "Verbo Qal part. masc. sing.", "Aberto à instrução e à verdade."),
                        hw("לְהָבִין", "lehavin", "para discernir", "H995", "Prep. + Verbo Hifil inf.", "Distinguir com clareza moral."),
                        hw("טוֹב לְרָע", "tov lera", "o bem do mal", "H2896", "Adj. + Prep. + Adj.", "Sabedoria prática e justa.")
                    )
                )
            )
        ),
        Passage(
            id = "ki2_6",
            testament = Testament.OLD,
            bookNamePt = "2 Reis",
            bookNameOriginal = "מְלָכִים ב׳",
            bookTranslit = "Melachim Bet",
            chapter = 6,
            title = "Os Que Estão Conosco",
            subtitle = "A visão espiritual de Eliseu em Dotã",
            verseRangeLabel = "16",
            bookOrder = 12,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "ki2_6_16",
                    passageId = "ki2_6",
                    number = 16,
                    originalText = "וַיֹּאמֶר אַל־תִּירָא כִּי רַבִּים אֲשֶׁר אִתָּנוּ מֵאֲשֶׁר אוֹתָם",
                    transliteration = "Vayómer: al-tirá, ki rabim asher itanu me'asher otam.",
                    ptBrText = "E disse: Não temas; porque mais são os que estão conosco do que os que estão com eles.",
                    studyNote = "Em meio ao cerco, Eliseu aponta para a realidade invisível dos exércitos celestiais — lembrando que os olhos da fé enxergam além da ameaça imediata.",
                    words = listOf(
                        hw("אַל־תִּירָא", "al-tirá", "não temas", "H3372", "Neg. + Verbo Qal impf. 2ms", "Palavra de paz diante do cerco."),
                        hw("רַבִּים", "rabim", "mais numerosos", "H7227", "Adj. masc. pl.", "Maior em poder e presença."),
                        hw("אִתָּנוּ", "itanu", "conosco", "H854", "Prep. + suf. 1cp", "Os que lutam ao lado do povo de Deus."),
                        hw("אוֹתָם", "otam", "com eles", "H854", "Prep. + suf. 3mp", "As forças visíveis adversárias.")
                    )
                )
            )
        ),
        Passage(
            id = "ch1_16",
            testament = Testament.OLD,
            bookNamePt = "1 Crônicas",
            bookNameOriginal = "דִּבְרֵי הַיָּמִים א׳",
            bookTranslit = "Divrei Hayamim Alef",
            chapter = 16,
            title = "Ação de Graças de Davi",
            subtitle = "Sua misericórdia dura para sempre",
            verseRangeLabel = "34",
            bookOrder = 13,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "ch1_16_34",
                    passageId = "ch1_16",
                    number = 34,
                    originalText = "הוֹדוּ לַיהוָה כִּי טוֹב כִּי לְעוֹלָם חַסְדּוֹ",
                    transliteration = "Hodu laYHWH ki tov; ki le'olam chasdó.",
                    ptBrText = "Rendei graças ao Senhor, porque ele é bom; porque a sua misericórdia dura para sempre.",
                    studyNote = "Este refrão litúrgico ressoa por todo o Saltério e nos livros de Crônicas, celebrando o 'chasdó' (חַסְדּוֹ) — o amor pactual inesgotável de Deus.",
                    words = listOf(
                        hw("הוֹדוּ", "hodu", "rendei graças / louvai", "H3034", "Verbo Hifil impv. 2mp", "Reconhecer publicamente a bondade divina."),
                        hw("לַיהוָה", "laYHWH", "ao SENHOR", "H3068", "Prep. + Nome divino", "O Deus da aliança."),
                        hw("כִּי טוֹב", "ki tov", "pois [ele é] bom", "H2896", "Conj. + Adj. masc. sing.", "Caráter essencialmente bondoso de Deus."),
                        hw("לְעוֹלָם", "le'olam", "para sempre", "H5769", "Prep. + Subst. masc.", "Sem limite nem esgotamento."),
                        hw("חַסְדּוֹ", "chasdó", "seu amor leal", "H2617", "Subst. masc. + suf. 3ms", "Misericórdia e fidelidade perenes.")
                    )
                )
            )
        ),
        Passage(
            id = "ch2_7",
            testament = Testament.OLD,
            bookNamePt = "2 Crônicas",
            bookNameOriginal = "דִּבְרֵי הַיָּמִים ב׳",
            bookTranslit = "Divrei Hayamim Bet",
            chapter = 7,
            title = "Promessa de Restauração",
            subtitle = "Humilhar-se, orar e sarar a terra",
            verseRangeLabel = "14",
            bookOrder = 14,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "ch2_7_14",
                    passageId = "ch2_7",
                    number = 14,
                    originalText = "וְיִכָּנְעוּ עַמִּי וְיִתְפַּלְלוּ וְיִבְקְשׁוּ פָנַי וְאֶרְפָּא אֶת־אַרְצָם",
                    transliteration = "Veyikane'u ami, veyitpalelu veyevakshu fanai; ve'erpá et-artsam.",
                    ptBrText = "Se o meu povo se humilhar, orar, buscar a minha face, eu sararei a sua terra.",
                    studyNote = "O verbo 'erpá' (אֶרְפָּא, sarar/curar) revela que o arrependimento comunitário abre espaço para a cura espiritual e social derramada do céu.",
                    words = listOf(
                        hw("וְיִכָּנְעוּ", "veyikane'u", "e se humilharem", "H3665", "Verbo Nifal impf. 3mp", "Dobrar o coração em arrependimento sincero."),
                        hw("עַמִּי", "ami", "meu povo", "H5971", "Subst. masc. + suf. 1cs", "O chamado começa dentro da família da fé."),
                        hw("וְיִתְפַּלְלוּ", "veyitpalelu", "e orarem", "H6419", "Verbo Hitpael impf. 3mp", "Clamar em dependência confiante."),
                        hw("פָנַי", "fanai", "minha face", "H6440", "Subst. pl. + suf. 1cs", "A própria presença de Deus, não só seus dons."),
                        hw("וְאֶרְפָּא", "ve'erpá", "e sararei", "H7495", "Verbo Qal impf. 1cs", "Restauração integral vinda de Deus.")
                    )
                )
            )
        ),
        Passage(
            id = "ezr_7",
            testament = Testament.OLD,
            bookNamePt = "Esdras",
            bookNameOriginal = "עֶזְרָא",
            bookTranslit = "Ezra",
            chapter = 7,
            title = "O Propósito de Esdras",
            subtitle = "Estudar, praticar e ensinar a Torá",
            verseRangeLabel = "10",
            bookOrder = 15,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "ezr_7_10",
                    passageId = "ezr_7",
                    number = 10,
                    originalText = "כִּי עֶזְרָא הֵכִין לְבָבוֹ לִדְרֹשׁ אֶת־תּוֹרַת יְהוָה וְלַעֲשֹׂת וּלְלַמֵּד",
                    transliteration = "Ki Ezra hechin levavó lidrosh et-Torat YHWH, vela'asot, ulelamed.",
                    ptBrText = "Porque Esdras tinha preparado o seu coração para buscar a lei do Senhor, para a cumprir e para a ensinar.",
                    studyNote = "Repare na ordem sábia de Esdras: primeiro estudar ('lidrosh'), depois praticar ('la'asot') e só então ensinar ('lelamed').",
                    words = listOf(
                        hw("הֵכִין", "hechin", "preparou / firmou", "H3559", "Verbo Hifil perf. 3ms", "Disposição deliberada do coração."),
                        hw("לִדְרֹשׁ", "lidrosh", "para buscar / estudar", "H1875", "Prep. + Verbo Qal inf.", "Pesquisar com profundidade e devoção."),
                        hw("תּוֹרַת", "Torat", "a lei / instrução de", "H8451", "Subst. fem. constr.", "A Palavra revelada de Deus."),
                        hw("וְלַעֲשֹׂת", "vela'asot", "e para cumprir", "H6213", "Conj. + Prep. + Verbo inf.", "Obediência vivida antes do discurso."),
                        hw("וּלְלַמֵּד", "ulelamed", "e para ensinar", "H3925", "Conj. + Prep. + Verbo Piel inf.", "Transmitir com integridade.")
                    )
                )
            )
        ),
        Passage(
            id = "neh_8",
            testament = Testament.OLD,
            bookNamePt = "Neemias",
            bookNameOriginal = "נְחֶמְיָה",
            bookTranslit = "Nechemyah",
            chapter = 8,
            title = "A Alegria do Senhor",
            subtitle = "A nossa força em tempos de reconstrução",
            verseRangeLabel = "10",
            bookOrder = 16,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "neh_8_10",
                    passageId = "neh_8",
                    number = 10,
                    originalText = "כִּי־חֶדְוַת יְהוָה הִיא מָעֻזְּכֶם",
                    transliteration = "Ki-chedvat YHWH hi ma'uzechem.",
                    ptBrText = "Porque a alegria do Senhor é a vossa força.",
                    studyNote = "'Ma'oz' (מָעוֹז) significa fortaleza ou refúgio fortificado. Em meio às ruínas reconstruídas, a alegria que vem de Deus sustenta a comunidade.",
                    words = listOf(
                        hw("חֶדְוַת", "chedvat", "a alegria de", "H2304", "Subst. fem. constr.", "Regozijo profundo pela graça e perdão."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "Origem verdadeira da alegria."),
                        hw("הִיא", "hi", "ela [é]", "H1931", "Pron. pessoal 3fs", "Ênfase identificadora."),
                        hw("מָעֻזְּכֶם", "ma'uzechem", "vossa força / fortaleza", "H4581", "Subst. masc. + suf. 2mp", "Refúgio firme e vigor espiritual.")
                    )
                )
            )
        ),
        Passage(
            id = "est_4",
            testament = Testament.OLD,
            bookNamePt = "Ester",
            bookNameOriginal = "אֶסְתֵּר",
            bookTranslit = "Ester",
            chapter = 4,
            title = "Para um Tempo Como Este",
            subtitle = "Vocação e coragem providencial",
            verseRangeLabel = "14",
            bookOrder = 17,
            section = CanonSection.HISTORICAL_OT,
            verses = listOf(
                Verse(
                    id = "est_4_14",
                    passageId = "est_4",
                    number = 14,
                    originalText = "וּמִי יוֹדֵעַ אִם־לְעֵת כָּזֹאת הִגַּעַתְּ לַמַּלְכוּת",
                    transliteration = "Umi yodea im-le'et kazot higa'at lamalchut?",
                    ptBrText = "E quem sabe se não foi para um tempo como este que chegaste ao reino?",
                    studyNote = "Embora o nome de Deus não apareça explicitamente em Ester, Sua providência silenciosa conduz cada acontecimento para livrar o Seu povo.",
                    words = listOf(
                        hw("וּמִי יוֹדֵעַ", "umi yodea", "e quem sabe", "H3045", "Interr. + Verbo Qal part.", "Convite a discernir o propósito divino na história."),
                        hw("לְעֵת", "le'et", "para um tempo", "H6256", "Prep. + Subst. fem.", "Momento decisivo e oportuno."),
                        hw("כָּזֹאת", "kazot", "como este", "H2063", "Prep. + Pron. dem. fs", "A crise presente vista como vocação."),
                        hw("הִגַּעַתְּ", "higa'at", "chegaste", "H5060", "Verbo Hifil perf. 2fs", "Alcançaste esta posição."),
                        hw("לַמַּלְכוּת", "lamalchut", "ao reino / posição real", "H4438", "Prep. + Art. + Subst.", "Autoridade recebida para servir e salvar.")
                    )
                )
            )
        )
    )
}
