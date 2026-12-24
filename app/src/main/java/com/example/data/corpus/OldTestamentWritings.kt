package com.example.data.corpus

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

object OldTestamentWritings {
    val passages: List<Passage> = listOf(
        Passage(
            id = "psa_1",
            testament = Testament.OLD,
            bookNamePt = "Salmos",
            bookNameOriginal = "תְּהִלִּים",
            bookTranslit = "Tehillim",
            chapter = 1,
            title = "Os Dois Caminhos",
            subtitle = "Salmo de sabedoria — a árvore junto às águas",
            verseRangeLabel = "1–3, 6",
            verses = listOf(
                Verse(
                    id = "psa_1_1",
                    passageId = "psa_1",
                    number = 1,
                    originalText = "אַשְׁרֵי הָאִישׁ אֲשֶׁר לֹא הָלַךְ בַּעֲצַת רְשָׁעִים",
                    transliteration = "Ashrei ha'ish asher lo halach ba'atsat resha'im.",
                    ptBrText = "Bem-aventurado o homem que não anda no conselho dos ímpios.",
                    studyNote = "'Ashrei' (אַשְׁרֵי) é a primeira palavra de todo o Saltério: um plural exclamativo que significa 'Oh, as múltiplas felicidades de...!' — espelhando as Bem-aventuranças de Mateus 5.",
                    words = listOf(
                        hw("אַשְׁרֵי", "ashrei", "bem-aventurado", "H835", "Subst. masc. pl. constr.", "Literalmente 'felicidades de'; alegria profunda de quem vive com Deus."),
                        hw("הָאִישׁ", "ha'ish", "o homem", "H376", "Art. + Subst. masc. sing.", "A pessoa reta que escolhe o caminho da sabedoria."),
                        hw("אֲשֶׁר", "asher", "que", "H834", "Pronome relativo", "Introduz o caráter do justo."),
                        hw("לֹא", "lo", "não", "H3808", "Advérbio de negação", "Recusa firme e consciente."),
                        hw("הָלַךְ", "halach", "andou / anda", "H1980", "Verbo Qal perf. 3ms", "Andar em hebraico simboliza estilo de vida e conduta diária."),
                        hw("בַּעֲצַת", "ba'atsat", "no conselho de", "H6098", "Prep. + Subst. fem. constr.", "Conselho, modo de pensar ou estratégia."),
                        hw("רְשָׁעִים", "resha'im", "ímpios", "H7563", "Adj./Subst. masc. pl.", "Aqueles que vivem à parte de Deus e da justiça.")
                    )
                ),
                Verse(
                    id = "psa_1_2",
                    passageId = "psa_1",
                    number = 2,
                    originalText = "כִּי אִם בְּתוֹרַת יְהוָה חֶפְצוֹ וּבְתוֹרָתוֹ יֶהְגֶּה יוֹמָם וָלָיְלָה",
                    transliteration = "Ki im betorat YHWH cheftso, uvetorató yehgueh yomam valáyla.",
                    ptBrText = "Antes, o seu prazer está na lei do Senhor, e na sua lei medita de dia e de noite.",
                    studyNote = "'Torah' (תּוֹרָה) significa instrução ou ensino direcional, mais amplo que código legal. 'Yehgueh' (יֶהְגֶּה) literalmente significa murmurar/sussurrar em voz baixa, evocando uma leitura contemplativa e constante.",
                    words = listOf(
                        hw("כִּי אִם", "ki im", "mas antes", "H3588", "Conj. adversativa", "Contraste decisivo com o caminho anterior."),
                        hw("בְּתוֹרַת", "betorat", "na instrução / lei", "H8451", "Prep. + Subst. fem. constr.", "Da raiz יָרָה (yarah, apontar/ensinar o caminho)."),
                        hw("יְהוָה", "YHWH", "do SENHOR", "H3068", "Nome próprio divino", "O autor da sabedoria revelada."),
                        hw("חֶפְצוֹ", "cheftso", "seu prazer / deleite", "H2656", "Subst. masc. + suf. 3ms", "Desejo genuíno, não mera obrigação fria."),
                        hw("יֶהְגֶּה", "yehgueh", "medita / murmura", "H1897", "Verbo Qal impf. 3ms", "Recitar suavemente, ruminando a Palavra no coração."),
                        hw("יוֹמָם", "yomam", "de dia", "H3119", "Advérbio", "Durante todo o período diurno."),
                        hw("וָלָיְלָה", "valáyla", "e de noite", "H3915", "Conj. + Subst.", "Junto com 'yomam', expressa continuidade ininterrupta.")
                    )
                ),
                Verse(
                    id = "psa_1_3",
                    passageId = "psa_1",
                    number = 3,
                    originalText = "וְהָיָה כְּעֵץ שָׁתוּל עַל־פַּלְגֵי מָיִם אֲשֶׁר פִּרְיוֹ יִתֵּן בְּעִתּוֹ",
                    transliteration = "Vehayá ke'ets shatul al-palguei máyim, asher piryó yiten be'itó.",
                    ptBrText = "Ele será como a árvore plantada junto a correntes de águas, que no devido tempo dá o seu fruto.",
                    studyNote = "O particípio 'shatul' (שָׁתוּל) indica uma árvore cuidadosamente transplantada e irrigada por canais artificiais ('palguei máyim') — metáfora de cuidado intencional de Deus.",
                    words = listOf(
                        hw("וְהָיָה", "vehayá", "e será", "H1961", "Verbo Qal weqatal 3ms", "Resultado certo dessa devoção."),
                        hw("כְּעֵץ", "ke'ets", "como uma árvore", "H6086", "Prep. + Subst. masc. sing.", "Símbolo de estabilidade, vida e raízes profundas."),
                        hw("שָׁתוּל", "shatul", "plantada", "H8362", "Verbo Qal part. pass. masc.", "Cuidadosamente fixada e nutrida em lugar fértil."),
                        hw("פַּלְגֵי", "palguei", "correntes / canais de", "H6388", "Subst. masc. pl. constr.", "Canais de irrigação que nunca secam."),
                        hw("מָיִם", "máyim", "águas", "H4325", "Subst. masc. pl.", "Fonte constante de nutrição espiritual."),
                        hw("פִּרְיוֹ", "piryó", "seu fruto", "H6529", "Subst. + suf. 3ms", "Resultados naturais e saudáveis."),
                        hw("בְּעִתּוֹ", "be'itó", "no seu tempo", "H6256", "Prep. + Subst. + suf. 3ms", "Na estação certa, sem pressa nem esterilidade.")
                    )
                ),
                Verse(
                    id = "psa_1_6",
                    passageId = "psa_1",
                    number = 6,
                    originalText = "כִּי־יוֹדֵעַ יְהוָה דֶּרֶךְ צַדִּיקִים וְדֶרֶךְ רְשָׁעִים תֹּאבֵד",
                    transliteration = "Ki-yodea YHWH dérech tsadiqim; vedérech resha'im toved.",
                    ptBrText = "Porque o Senhor conhece o caminho dos justos, mas o caminho dos ímpios perecerá.",
                    studyNote = "O verbo 'yodea' (יוֹדֵעַ, conhecer) no hebraico vai além de saber informações: implica intimidade, cuidado e proteção ativa de Deus sobre os justos.",
                    words = listOf(
                        hw("כִּי־יוֹדֵעַ", "ki-yodea", "pois conhece", "H3045", "Conj. + Verbo Qal part.", "Conhecer intimamente, cuidar e sustentar."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "O justo juiz e pastor."),
                        hw("דֶּרֶךְ", "dérech", "o caminho de", "H1870", "Subst. constr.", "Estrada, conduta e destino de vida."),
                        hw("צַדִּיקִים", "tsadiqim", "justos", "H6662", "Adj./Subst. masc. pl.", "Os que caminham em retidão e fidelidade."),
                        hw("תֹּאבֵד", "toved", "perecerá", "H6", "Verbo Qal impf. 3fs", "Desvanecer, perder-se sem rumo.")
                    )
                )
            )
        ),
        Passage(
            id = "psa_23",
            testament = Testament.OLD,
            bookNamePt = "Salmos",
            bookNameOriginal = "תְּהִלִּים",
            bookTranslit = "Tehillim",
            chapter = 23,
            title = "O Senhor é o Meu Pastor",
            subtitle = "Salmo de Davi — confiança nas pastagens e no vale",
            verseRangeLabel = "1–6",
            verses = listOf(
                Verse(
                    id = "psa_23_1",
                    passageId = "psa_23",
                    number = 1,
                    originalText = "יְהוָה רֹעִי לֹא אֶחְסָר",
                    transliteration = "YHWH ro'í, lo echsar.",
                    ptBrText = "O Senhor é o meu pastor; nada me faltará.",
                    studyNote = "Apenas quatro palavras hebraicas formam uma das declarações mais amadas das Escrituras. 'Ro'í' é um particípio ativo ('aquele que me pastoreia continuamente'), destacando presença viva e pessoal.",
                    words = listOf(
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "O Deus da aliança assume pessoalmente o cuidado de Davi."),
                        hw("רֹעִי", "ro'í", "meu pastor", "H7462", "Verbo Qal part. + suf. 1cs", "Literalmente 'aquele que me apascenta' — cuidado contínuo."),
                        hw("לֹא", "lo", "não", "H3808", "Advérbio de negação", "Negação categórica."),
                        hw("אֶחְסָר", "echsar", "terei falta", "H2637", "Verbo Qal impf. 1cs", "Passar necessidade ou ficar desamparado.")
                    )
                ),
                Verse(
                    id = "psa_23_2",
                    passageId = "psa_23",
                    number = 2,
                    originalText = "בִּנְאוֹת דֶּשֶׁא יַרְבִּיצֵנִי עַל־מֵי מְנֻחוֹת יְנַהֲלֵנִי",
                    transliteration = "Bin'ot deshe yarbitseni; al-mei menuchot yenahaleni.",
                    ptBrText = "Ele me faz repousar em pastos verdejantes e me conduz a águas tranquilas.",
                    studyNote = "'Mei menuchot' significa literalmente 'águas de descanso' — águas mansas onde o rebanho bebe sem medo das correntezas.",
                    words = listOf(
                        hw("בִּנְאוֹת", "bin'ot", "em pastos", "H4999", "Prep. + Subst. fem. pl.", "Campinas ou moradas verdes."),
                        hw("דֶּשֶׁא", "deshe", "verdejantes", "H1877", "Subst. masc. sing.", "Relva fresca e tenra."),
                        hw("יַרְבִּיצֵנִי", "yarbitseni", "me faz deitar", "H7257", "Verbo Hifil impf. + suf. 1cs", "Ovelhas só se deitam quando estão seguras e saciadas."),
                        hw("עַל־מֵי", "al-mei", "junto a águas de", "H4325", "Prep. + Subst. constr.", "Fontes calmantes."),
                        hw("מְנֻחוֹת", "menuchot", "descanso / tranquilas", "H4496", "Subst. fem. pl.", "Repouso profundo e serenidade."),
                        hw("יְנַהֲלֵנִי", "yenahaleni", "me guia suavemente", "H5095", "Verbo Piel impf. + suf. 1cs", "Conduzir no ritmo da ovelha mais frágil.")
                    )
                ),
                Verse(
                    id = "psa_23_3",
                    passageId = "psa_23",
                    number = 3,
                    originalText = "נַפְשִׁי יְשׁוֹבֵב יַנְחֵנִי בְמַעְגְּלֵי־צֶדֶק לְמַעַן שְׁמוֹ",
                    transliteration = "Nafshí yeshovev; yancheni bema'guelēi-tsédeq lema'an shemó.",
                    ptBrText = "Restaura a minha alma; guia-me pelas veredas da justiça por amor do seu nome.",
                    studyNote = "'Nafshí yeshovev' significa literalmente 'faz voltar/renova a minha vida'. 'Ma'guelēi-tsédeq' sugere trilhas firmes e corretas que levam ao destino certo.",
                    words = listOf(
                        hw("נַפְשִׁי", "nafshí", "minha alma / vida", "H5315", "Subst. fem. + suf. 1cs", "Meu ser inteiro e fôlego vital."),
                        hw("יְשׁוֹבֵב", "yeshovev", "restaura / faz voltar", "H7725", "Verbo Polel impf. 3ms", "Renovar vigor e reconduzir com ternura."),
                        hw("יַנְחֵנִי", "yancheni", "guia-me", "H5148", "Verbo Hifil impf. + suf. 1cs", "Guiar com direção segura."),
                        hw("בְמַעְגְּלֵי־צֶדֶק", "bema'guelei-tsédeq", "pelas veredas da justiça", "H6664", "Prep. + Subst. + Subst.", "Caminhos retos, seguros e alinhados à vontade de Deus."),
                        hw("לְמַעַן שְׁמוֹ", "lema'an shemó", "por amor do seu nome", "H8034", "Prep. + Subst. + suf. 3ms", "Garantia baseada na própria fidelidade divina.")
                    )
                ),
                Verse(
                    id = "psa_23_4",
                    passageId = "psa_23",
                    number = 4,
                    originalText = "גַּם כִּי־אֵלֵךְ בְּגֵיא צַלְמָוֶת לֹא־אִירָא רָע כִּי־אַתָּה עִמָּדִי",
                    transliteration = "Gam ki-elech begei tsalmávet, lo-irá ra, ki-atá imadí.",
                    ptBrText = "Ainda que eu ande pelo vale da sombra da morte, não temerei mal algum, porque tu estás comigo.",
                    studyNote = "Observe a mudança íntima de pronome: nos vv. 1–3 Davi fala sobre Deus ('Ele'); no vale escuro (v. 4), passa a falar diretamente com Deus ('Tu estás comigo')!",
                    words = listOf(
                        hw("אֵלֵךְ", "elech", "eu ande", "H1980", "Verbo Qal impf. 1cs", "Caminhar atravessando a provação."),
                        hw("בְּגֵיא", "begei", "pelo vale", "H1516", "Prep. + Subst. constr.", "Desfiladeiro estreito e sombrio."),
                        hw("צַלְמָוֶת", "tsalmávet", "sombra da morte", "H6757", "Subst. masc. sing.", "Escuridão profunda e ameaçadora."),
                        hw("לֹא־אִירָא", "lo-irá", "não temerei", "H3372", "Neg. + Verbo Qal impf. 1cs", "Coragem nascida da presença divina."),
                        hw("רָע", "ra", "mal algum", "H7451", "Subst. masc. sing.", "Perigo, dano ou calamidade."),
                        hw("אַתָּה", "atá", "tu", "H859", "Pron. pessoal 2ms", "Mudança íntima de 'Ele' para 'Tu'."),
                        hw("עִמָּדִי", "imadí", "estás comigo", "H5978", "Prep. + suf. 1cs", "Presença pessoal ao lado, na travessia.")
                    )
                ),
                Verse(
                    id = "psa_23_6",
                    passageId = "psa_23",
                    number = 6,
                    originalText = "אַךְ טוֹב וָחֶסֶד יִרְדְּפוּנִי כָּל־יְמֵי חַיָּי",
                    transliteration = "Ach tov vachésed yirdefuni kol-yemei chayai.",
                    ptBrText = "Certamente a bondade e a misericórdia me seguirão todos os dias da minha vida.",
                    studyNote = "O verbo 'yirdefuni' (יִרְדְּפוּנִי) é forte — significa literalmente 'me perseguirão'! Como dois mensageiros incansáveis, a bondade ('tov') e o amor leal ('chesed') perseguem o filho de Deus por toda a vida.",
                    words = listOf(
                        hw("אַךְ", "ach", "certamente", "H389", "Partícula enfática", "Com absoluta certeza."),
                        hw("טוֹב", "tov", "bondade", "H2896", "Subst./Adj. masc. sing.", "Graça e bem-estar vindos de Deus."),
                        hw("וָחֶסֶד", "vachésed", "e amor leal / misericórdia", "H2617", "Conj. + Subst. masc. sing.", "Um dos termos mais ricos do AT: fidelidade amorosa inquebrável da aliança."),
                        hw("יִרְדְּפוּנִי", "yirdefuni", "me perseguirão / seguirão", "H7291", "Verbo Qal impf. 3mp + suf. 1cs", "Seguir incansavelmente para alcançar."),
                        hw("כָּל־יְמֵי", "kol-yemei", "todos os dias de", "H3117", "Subst. + Subst. constr. pl.", "Toda a extensão da jornada."),
                        hw("חַיָּי", "chayai", "minha vida", "H2416", "Subst. masc. pl. + suf. 1cs", "Literalmente 'minhas vidas' — plenitude vital.")
                    )
                )
            )
        ),
        Passage(
            id = "psa_121",
            testament = Testament.OLD,
            bookNamePt = "Salmos",
            bookNameOriginal = "תְּהִלִּים",
            bookTranslit = "Tehillim",
            chapter = 121,
            title = "O Guarda de Israel",
            subtitle = "Cântico de romagem — socorro que vem do Criador",
            verseRangeLabel = "1–4, 8",
            verses = listOf(
                Verse(
                    id = "psa_121_1",
                    passageId = "psa_121",
                    number = 1,
                    originalText = "אֶשָּׂא עֵינַי אֶל־הֶהָרִים מֵאַיִן יָבֹא עֶזְרִי",
                    transliteration = "Essá einai el-heharim; me'áyin yavó ezrí?",
                    ptBrText = "Elevo os meus olhos para os montes: de onde me virá o socorro?",
                    studyNote = "Na subida peregrina a Jerusalém, os montes eram tanto inspiradores quanto perigosos. O salmista faz uma pergunta honesta cuja resposta ecoa no verso seguinte.",
                    words = listOf(
                        hw("אֶשָּׂא", "essá", "elevo / ergo", "H5375", "Verbo Qal impf. 1cs", "Olhar para cima em expectativa."),
                        hw("עֵינַי", "einai", "os meus olhos", "H5869", "Subst. dual + suf. 1cs", "Direcionar atenção e confiança."),
                        hw("הֶהָרִים", "heharim", "os montes", "H2022", "Art. + Subst. masc. pl.", "As montanhas de Judá rumo a Sião."),
                        hw("מֵאַיִן", "me'áyin", "de onde", "H370", "Prep. + adv. interr.", "Pergunta sobre a verdadeira fonte de auxílio."),
                        hw("עֶזְרִי", "ezrí", "meu socorro", "H5828", "Subst. masc. + suf. 1cs", "Ajuda eficaz e libertadora.")
                    )
                ),
                Verse(
                    id = "psa_121_2",
                    passageId = "psa_121",
                    number = 2,
                    originalText = "עֶזְרִי מֵעִם יְהוָה עֹשֵׂה שָׁמַיִם וָאָרֶץ",
                    transliteration = "Ezrí me'im YHWH, oseh shamáyim va'árets.",
                    ptBrText = "O meu socorro vem do Senhor, que fez os céus e a terra.",
                    studyNote = "O socorro não vem dos montes em si, mas do próprio Criador que moldou os montes e todo o cosmos.",
                    words = listOf(
                        hw("עֶזְרִי", "ezrí", "meu socorro", "H5828", "Subst. masc. + suf. 1cs", "Resposta imediata à pergunta anterior."),
                        hw("מֵעִם", "me'im", "de junto de", "H5973", "Prep. composta", "Originado diretamente da presença de Deus."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "O fiel protetor."),
                        hw("עֹשֵׂה", "oseh", "que fez / Criador de", "H6213", "Verbo Qal part. constr.", "Aquele que faz e sustenta continuamente."),
                        hw("שָׁמַיִם וָאָרֶץ", "shamáyim va'árets", "céus e terra", "H8064", "Subst. + Conj. + Subst.", "Todo o universo visível e invisível.")
                    )
                ),
                Verse(
                    id = "psa_121_4",
                    passageId = "psa_121",
                    number = 4,
                    originalText = "הִנֵּה לֹא־יָנוּם וְלֹא יִישָׁן שׁוֹמֵר יִשְׂרָאֵל",
                    transliteration = "Hineh lo-yanum velo yishan shomer Yisra'el.",
                    ptBrText = "Eis que não tosquanejará nem dormirá o guarda de Israel.",
                    studyNote = "O verbo 'shamar' (שָׁמַר, guardar/vigiar) aparece seis vezes neste pequeno salmo, formando uma moldura de proteção ininterrupta dia e noite.",
                    words = listOf(
                        hw("הִנֵּה", "hineh", "eis que", "H2009", "Partícula demonstrativa", "Chama atenção para uma verdade consoladora."),
                        hw("לֹא־יָנוּם", "lo-yanum", "não cochilará", "H5123", "Neg. + Verbo Qal impf.", "Nem mesmo um breve adormecimento."),
                        hw("לֹא יִישָׁן", "lo yishan", "nem dormirá", "H3462", "Neg. + Verbo Qal impf.", "Ao contrário dos ídolos antigos, Deus vigia sempre."),
                        hw("שׁוֹמֵר", "shomer", "o guarda de", "H8104", "Verbo Qal part. masc. sing.", "Sentinela incansável."),
                        hw("יִשְׂרָאֵל", "Yisra'el", "Israel", "H3478", "Nome próprio", "Seu povo amado.")
                    )
                ),
                Verse(
                    id = "psa_121_8",
                    passageId = "psa_121",
                    number = 8,
                    originalText = "יְהוָה יִשְׁמָר־צֵאתְךָ וּבוֹאֶךָ מֵעַתָּה וְעַד־עוֹלָם",
                    transliteration = "YHWH yishmor-tsetechá uvo'echá, me'atá ve'ad-olam.",
                    ptBrText = "O Senhor guardará a tua saída e a tua entrada, desde agora e para sempre.",
                    studyNote = "'Tsetechá uvo'echá' (tua saída e tua entrada) é um merismo hebraico que abrange todas as atividades cotidianas, viagens e estações da vida.",
                    words = listOf(
                        hw("יִשְׁמָר", "yishmor", "guardará", "H8104", "Verbo Qal impf. 3ms", "Sexta e última ocorrência de 'shamar' no salmo."),
                        hw("צֵאתְךָ", "tsetechá", "tua saída", "H3318", "Inf. constr. + suf. 2ms", "O início de cada jornada."),
                        hw("וּבוֹאֶךָ", "uvo'echá", "e tua entrada", "H935", "Conj. + Inf. constr. + suf. 2ms", "O retorno seguro ao lar."),
                        hw("מֵעַתָּה", "me'atá", "desde agora", "H6258", "Prep. + Advérbio", "Começando neste exato instante."),
                        hw("וְעַד־עוֹלָם", "ve'ad-olam", "e para sempre", "H5769", "Conj. + Prep. + Subst.", "Por toda a eternidade.")
                    )
                )
            )
        ),
        Passage(
            id = "isa_53",
            testament = Testament.OLD,
            bookNamePt = "Isaías",
            bookNameOriginal = "יְשַׁעְיָהוּ",
            bookTranslit = "Yeshayahu",
            chapter = 53,
            title = "O Servo Sofredor",
            subtitle = "Cântico do sofrimento vicário e da paz",
            verseRangeLabel = "5–6",
            verses = listOf(
                Verse(
                    id = "isa_53_5",
                    passageId = "isa_53",
                    number = 5,
                    originalText = "וְהוּא מְחֹלָל מִפְּשָׁעֵנוּ מְדֻכָּא מֵעֲוֺנֹתֵינוּ מוּסַר שְׁלוֹמֵנוּ עָלָיו וּבַחֲבֻרָתוֹ נִרְפָּא־לָנוּ",
                    transliteration = "Vehu mecholal mipesha'einu, meduká me'avonoteinu; musar shlomeinu alav, uvachavurató nirpá-lanu.",
                    ptBrText = "Mas ele foi traspassado por causa das nossas transgressões e esmagado por causa das nossas iniquidades; o castigo que nos traz a paz estava sobre ele, e pelas suas feridas fomos sarados.",
                    studyNote = "'Mecholal' (מְחֹלָל) indica ferida mortal/perfuração. A expressão 'musar shlomeinu' significa literalmente 'a disciplina que produz a nossa paz (shalom)'.",
                    words = listOf(
                        hw("מְחֹלָל", "mecholal", "traspassado", "H2490", "Verbo Poal part. masc.", "Ferido profundamente, perfurado."),
                        hw("מִפְּשָׁעֵנוּ", "mipesha'einu", "por nossas transgressões", "H6588", "Prep. + Subst. + suf. 1cp", "Rebelião deliberada contra Deus."),
                        hw("מְדֻכָּא", "meduká", "esmagado / moído", "H1792", "Verbo Pual part. masc.", "Sob grande peso moral e dor."),
                        hw("מֵעֲוֺנֹתֵינוּ", "me'avonoteinu", "por nossas iniquidades", "H5771", "Prep. + Subst. + suf. 1cp", "Distorção moral e culpa."),
                        hw("מוּסַר", "musar", "o castigo / disciplina", "H4148", "Subst. masc. constr.", "A pena assumida em favor de outros."),
                        hw("שְׁלוֹמֵנוּ", "shlomeinu", "da nossa paz", "H7965", "Subst. + suf. 1cp", "Reconciliação e restauração com Deus."),
                        hw("נִרְפָּא־לָנוּ", "nirpá-lanu", "fomos sarados", "H7495", "Verbo Nifal perf. 3ms + prep.", "Literalmente 'houve cura para nós'.")
                    )
                ),
                Verse(
                    id = "isa_53_6",
                    passageId = "isa_53",
                    number = 6,
                    originalText = "כֻּלָּנוּ כַּצֹּאן תָּעִינוּ אִישׁ לְדַרְכּוֹ פָּנִינוּ וַיהוָה הִפְגִּיעַ בּוֹ אֵת עֲוֺן כֻּלָּנוּ",
                    transliteration = "Kulanu katson ta'inu, ish ledarkó paninu; vaYHWH hifguía bo et avon kulanu.",
                    ptBrText = "Todos nós andávamos desgarrados como ovelhas; cada um se desviava pelo seu próprio caminho; mas o Senhor fez cair sobre ele a iniquidade de todos nós.",
                    studyNote = "O versículo abre e fecha com 'kulanu' (כֻּלָּנוּ — 'todos nós'), criando uma inclusão poética que destaca tanto a universalidade do extravio quanto a suficiência da redenção.",
                    words = listOf(
                        hw("כֻּלָּנוּ", "kulanu", "todos nós", "H3605", "Subst. + suf. 1cp", "Abre e encerra o verso com ênfase inclusiva."),
                        hw("כַּצֹּאן", "katson", "como ovelhas", "H6629", "Prep. + Art. + Subst.", "Vulneráveis e facilmente desorientadas sem pastor."),
                        hw("תָּעִינוּ", "ta'inu", "nos desgarrávamos", "H8582", "Verbo Qal perf. 1cp", "Vaguear perdido, afastando-se do rumo certo."),
                        hw("לְדַרְכּוֹ", "ledarkó", "para o seu caminho", "H1870", "Prep. + Subst. + suf. 3ms", "Independência egoísta."),
                        hw("הִפְגִּיעַ", "hifguía", "fez cair / convergir", "H6293", "Verbo Hifil perf. 3ms", "Concentrar o peso inteiro sobre um só."),
                        hw("עֲוֺן", "avon", "a iniquidade", "H5771", "Subst. masc. constr.", "A culpa e suas consequências.")
                    )
                )
            )
        ),
        Passage(
            id = "isa_40",
            testament = Testament.OLD,
            bookNamePt = "Isaías",
            bookNameOriginal = "יְשַׁעְיָהוּ",
            bookTranslit = "Yeshayahu",
            chapter = 40,
            title = "Força aos Cansados",
            subtitle = "Os que esperam no Senhor renovam suas forças",
            verseRangeLabel = "31",
            verses = listOf(
                Verse(
                    id = "isa_40_31",
                    passageId = "isa_40",
                    number = 31,
                    originalText = "וְקוֹיֵ יְהוָה יַחֲלִיפוּ כֹחַ יַעֲלוּ אֵבֶר כַּנְּשָׁרִים",
                    transliteration = "Veqoyei YHWH yachalifu chóach; ya'alu éver kanesharim.",
                    ptBrText = "Mas os que esperam no Senhor renovam as suas forças; sobem com asas como águias.",
                    studyNote = "'Qoyei' (קוֹיֵ) vem da raiz 'qavah' — esperar como uma corda entrelaçada com firmeza e expectativa paciente. 'Yachalifu' significa literalmente 'trocar/substituir' força fraca por vigor renovado.",
                    words = listOf(
                        hw("וְקוֹיֵ", "veqoyei", "mas os que esperam", "H6960", "Conj. + Verbo Qal part. constr.", "Esperança ativa e firme confiança."),
                        hw("יְהוָה", "YHWH", "no SENHOR", "H3068", "Nome próprio divino", "O Deus eterno que não se cansa (v.28)."),
                        hw("יַחֲלִיפוּ", "yachalifu", "renovarão / trocarão", "H2498", "Verbo Hifil impf. 3mp", "Substituir o esgotamento por vigor novo."),
                        hw("כֹחַ", "chóach", "força / vigor", "H3581", "Subst. masc. sing.", "Capacidade e resiliência."),
                        hw("יַעֲלוּ", "ya'alu", "subirão", "H5927", "Verbo Qal impf. 3mp", "Erguer-se com leveza acima das tempestades."),
                        hw("אֵבֶר", "éver", "asas / penas", "H83", "Subst. masc. sing.", "Penugem firme de voo."),
                        hw("כַּנְּשָׁרִים", "kanesharim", "como águias", "H5404", "Prep. + Art. + Subst. masc. pl.", "Planando nas correntes térmicas com serenidade.")
                    )
                )
            )
        ),
        Passage(
            id = "pro_3",
            testament = Testament.OLD,
            bookNamePt = "Provérbios",
            bookNameOriginal = "מִשְׁלֵי",
            bookTranslit = "Mishlei",
            chapter = 3,
            title = "Confiança e Sabedoria",
            subtitle = "Entregue seus caminhos ao Senhor",
            verseRangeLabel = "5–6",
            verses = listOf(
                Verse(
                    id = "pro_3_5",
                    passageId = "pro_3",
                    number = 5,
                    originalText = "בְּטַח אֶל־יְהוָה בְּכָל־לִבֶּךָ וְאֶל־בִּינָתְךָ אַל־תִּשָּׁעֵן",
                    transliteration = "Betach el-YHWH bechol-libecha; ve'el-binatechá al-tishá'en.",
                    ptBrText = "Confia no Senhor de todo o teu coração e não te estribes no teu próprio entendimento.",
                    studyNote = "'Betach' (בְּטַח) retrata a entrega segura de quem se apoia sem reservas; já 'tishá'en' evoca apoiar o peso do corpo em uma muleta frágil.",
                    words = listOf(
                        hw("בְּטַח", "betach", "confia", "H982", "Verbo Qal impv. 2ms", "Repousar com confiança segura e firme."),
                        hw("אֶל־יְהוָה", "el-YHWH", "no SENHOR", "H3068", "Prep. + Nome divino", "Direção da confiança."),
                        hw("בְּכָל־לִבֶּךָ", "bechol-libecha", "de todo o teu coração", "H3820", "Prep. + Subst. + suf. 2ms", "Sem dividir lealdades."),
                        hw("בִּינָתְךָ", "binatechá", "teu entendimento", "H998", "Subst. fem. + suf. 2ms", "Percepção humana limitada."),
                        hw("אַל־תִּשָּׁעֵן", "al-tishá'en", "não te apoies", "H8172", "Neg. + Verbo Nifal impf.", "Não descanse todo o peso em si mesmo.")
                    )
                ),
                Verse(
                    id = "pro_3_6",
                    passageId = "pro_3",
                    number = 6,
                    originalText = "בְּכָל־דְּרָכֶיךָ דָעֵהוּ וְהוּא יְיַשֵּׁר אֹרְחֹתֶיךָ",
                    transliteration = "Bechol-deracheicha da'ehu; vehu yeyasher orchoteicha.",
                    ptBrText = "Reconhece-o em todos os teus caminhos, e ele endireitará as tuas veredas.",
                    studyNote = "'Da'ehu' (דָעֵהוּ) significa literalmente 'conheça-o!' — intimidade e consulta contínua com Deus em cada decisão.",
                    words = listOf(
                        hw("דְּרָכֶיךָ", "deracheicha", "teus caminhos", "H1870", "Subst. pl. + suf. 2ms", "Todas as áreas da vida cotidiana."),
                        hw("דָעֵהוּ", "da'ehu", "reconhece-o / conhece-o", "H3045", "Verbo Qal impv. + suf. 3ms", "Incluir Deus ativamente em cada escolha."),
                        hw("יְיַשֵּׁר", "yeyasher", "endireitará / aplainará", "H3474", "Verbo Piel impf. 3ms", "Tornar o percurso reto e transitável."),
                        hw("אֹרְחֹתֶיךָ", "orchoteicha", "tuas veredas", "H734", "Subst. fem. pl. + suf. 2ms", "Trilhas da jornada.")
                    )
                )
            )
        )
    )
}
