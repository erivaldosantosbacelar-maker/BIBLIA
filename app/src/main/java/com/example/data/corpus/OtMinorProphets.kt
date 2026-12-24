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

object OtMinorProphets {
    val passages: List<Passage> = listOf(
        Passage(
            id = "hos_6",
            testament = Testament.OLD,
            bookNamePt = "Oséias",
            bookNameOriginal = "הוֹשֵׁעַ",
            bookTranslit = "Hoshea",
            chapter = 6,
            title = "Misericórdia, Não Sacrifício",
            subtitle = "O desejo do coração de Deus",
            verseRangeLabel = "6",
            bookOrder = 28,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "hos_6_6",
                    passageId = "hos_6",
                    number = 6,
                    originalText = "כִּי חֶסֶד חָפַצְתִּי וְלֹא־זָבַח וְדַעַת אֱלֹהִים מֵעֹלוֹת",
                    transliteration = "Ki chesed chafatsti velo-závach, veda'at Elohim me'olot.",
                    ptBrText = "Porque eu desejo misericórdia, e não sacrifício; e o conhecimento de Deus, mais do que holocaustos.",
                    studyNote = "Jesus citou este verso duas vezes em Mateus (9:13 e 12:7): o ritual externo jamais substitui o amor leal ('chesed') e a intimidade genuína com Deus.",
                    words = listOf(
                        hw("חֶסֶד", "chesed", "misericórdia / amor leal", "H2617", "Subst. masc. sing.", "Fidelidade compassiva da aliança."),
                        hw("חָפַצְתִּי", "chafatsti", "desejo / tenho prazer", "H2654", "Verbo Qal perf. 1cs", "Aquilo que alegra profundamente a Deus."),
                        hw("זָבַח", "závach", "sacrifício", "H2077", "Subst. masc. sing.", "Ritual vazio sem coração transformado."),
                        hw("וְדַעַת", "veda'at", "e conhecimento", "H1847", "Conj. + Subst. fem.", "Relacionamento íntimo e fiel.")
                    )
                )
            )
        ),
        Passage(
            id = "jol_2",
            testament = Testament.OLD,
            bookNamePt = "Joel",
            bookNameOriginal = "יוֹאֵל",
            bookTranslit = "Yoel",
            chapter = 2,
            title = "O Derramamento do Espírito",
            subtitle = "A promessa universal cumprida em Pentecostes",
            verseRangeLabel = "28",
            bookOrder = 29,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "jol_2_28",
                    passageId = "jol_2",
                    number = 28,
                    originalText = "אֶשְׁפּוֹךְ אֶת־רוּחִי עַל־כָּל־בָּשָׂר",
                    transliteration = "Eshpoch et-ruchí al-kol-basar.",
                    ptBrText = "Derramarei o meu Espírito sobre toda a carne.",
                    studyNote = "Na Bíblia Hebraica é Jl 3:1. Pedro cita esta profecia no Pentecostes (Atos 2:17) proclamando a nova era em que o Espírito alcança todas as pessoas.",
                    words = listOf(
                        hw("אֶשְׁפּוֹךְ", "eshpoch", "derramarei", "H8210", "Verbo Qal impf. 1cs", "Efusão generosa e abundante."),
                        hw("רוּחִי", "ruchí", "meu Espírito", "H7307", "Subst. fem. + suf. 1cs", "O próprio Espírito vivificador de Deus."),
                        hw("כָּל־בָּשָׂר", "kol-basar", "toda a carne", "H1320", "Subst. + Subst.", "Toda a humanidade, sem barreiras.")
                    )
                )
            )
        ),
        Passage(
            id = "amo_5",
            testament = Testament.OLD,
            bookNamePt = "Amós",
            bookNameOriginal = "עָמוֹס",
            bookTranslit = "Amos",
            chapter = 5,
            title = "Justiça Como um Rio",
            subtitle = "A retidão que nunca seca",
            verseRangeLabel = "24",
            bookOrder = 30,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "amo_5_24",
                    passageId = "amo_5",
                    number = 24,
                    originalText = "וְיִגַּל כַּמַּיִם מִשְׁפָּט וּצְדָקָה כְּנַחַל אֵיתָן",
                    transliteration = "Veyigal kamáyim mishpat, utsedaká kenachal eitan.",
                    ptBrText = "Corra, porém, o juízo como as águas, e a justiça como um ribeiro perene.",
                    studyNote = "'Nachal eitan' descreve um riacho perene que nunca seca mesmo no verão árido — imagem da justiça constante que Deus espera do Seu povo.",
                    words = listOf(
                        hw("וְיִגַּל", "veyigal", "e role / corra", "H1556", "Verbo Qal juss. 3ms", "Fluir com força imparável."),
                        hw("מִשְׁפָּט", "mishpat", "juízo / justiça social", "H4941", "Subst. masc. sing.", "Equidade e defesa do vulnerável."),
                        hw("וּצְדָקָה", "utsedaká", "e retidão", "H6666", "Conj. + Subst. fem.", "Integridade moral em todas as relações."),
                        hw("נַחַל אֵיתָן", "nachal eitan", "ribeiro perene", "H386", "Subst. + Adj. masc.", "Corrente contínua que não falha.")
                    )
                )
            )
        ),
        Passage(
            id = "oba_1",
            testament = Testament.OLD,
            bookNamePt = "Obadias",
            bookNameOriginal = "עֹבַדְיָה",
            bookTranslit = "Ovadyah",
            chapter = 1,
            title = "O Reino é do Senhor",
            subtitle = "Justiça soberana sobre as nações",
            verseRangeLabel = "15",
            bookOrder = 31,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "oba_1_15",
                    passageId = "oba_1",
                    number = 15,
                    originalText = "כִּי־קָרוֹב יוֹם־יְהוָה עַל־כָּל־הַגּוֹיִם",
                    transliteration = "Ki-qarov yom-YHWH al-kol-hagoyim.",
                    ptBrText = "Porque o dia do Senhor está perto, sobre todas as nações.",
                    studyNote = "O livro mais curto do Antigo Testamento anuncia que o orgulho humano passa, mas a justiça e o reino pertencem para sempre ao Senhor (v.21).",
                    words = listOf(
                        hw("קָרוֹב", "qarov", "perto / próximo", "H7138", "Adj. masc. sing.", "A intervenção justa de Deus não tardará."),
                        hw("יוֹם־יְהוָה", "yom-YHWH", "o dia do SENHOR", "H3117", "Subst. constr. + Nome divino", "Tempo decisivo de julgamento e restauração."),
                        hw("כָּל־הַגּוֹיִם", "kol-hagoyim", "todas as nações", "H1471", "Subst. + Art. + Subst. pl.", "Alcance universal da soberania divina.")
                    )
                )
            )
        ),
        Passage(
            id = "jon_2",
            testament = Testament.OLD,
            bookNamePt = "Jonas",
            bookNameOriginal = "יוֹנָה",
            bookTranslit = "Yonah",
            chapter = 2,
            title = "A Salvação Vem do Senhor",
            subtitle = "Oração desde as profundezas",
            verseRangeLabel = "9",
            bookOrder = 32,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "jon_2_9",
                    passageId = "jon_2",
                    number = 9,
                    originalText = "יְשׁוּעָתָה לַיהוָה",
                    transliteration = "Yeshu'ata laYHWH.",
                    ptBrText = "Ao Senhor pertence a salvação!",
                    studyNote = "Na Bíblia Hebraica é Jn 2:10. A palavra 'yeshu'ah' (יְשׁוּעָה, salvação/libertação) ressoa no próprio nome hebraico de Jesus — Yeshua!",
                    words = listOf(
                        hw("יְשׁוּעָתָה", "yeshu'ata", "a salvação", "H3444", "Subst. fem. (forma enfática)", "Livramento completo e soberano."),
                        hw("לַיהוָה", "laYHWH", "ao SENHOR pertence", "H3068", "Prep. + Nome divino", "Só Deus tem poder para resgatar e perdoar.")
                    )
                )
            )
        ),
        Passage(
            id = "mic_6",
            testament = Testament.OLD,
            bookNamePt = "Miquéias",
            bookNameOriginal = "מִיכָה",
            bookTranslit = "Michah",
            chapter = 6,
            title = "O Que o Senhor Pede",
            subtitle = "Justiça, misericórdia e humildade",
            verseRangeLabel = "8",
            bookOrder = 33,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "mic_6_8",
                    passageId = "mic_6",
                    number = 8,
                    originalText = "עֲשׂוֹת מִשְׁפָּט וְאַהֲבַת חֶסֶד וְהַצְנֵעַ לֶכֶת עִם־אֱלֹהֶיךָ",
                    transliteration = "Asot mishpat, ve'ahavat chesed, vehatsnea léchet im-Eloheicha.",
                    ptBrText = "Praticar a justiça, amar a misericórdia e andar humildemente com o teu Deus.",
                    studyNote = "Um dos resumos éticos mais sublimes da Escritura: três atitudes inseparáveis que refletem o caráter do próprio Deus em nossa vida diária.",
                    words = listOf(
                        hw("עֲשׂוֹת מִשְׁפָּט", "asot mishpat", "praticar a justiça", "H4941", "Verbo inf. + Subst.", "Agir com retidão e equidade."),
                        hw("אַהֲבַת חֶסֶד", "ahavat chesed", "amar a misericórdia", "H2617", "Subst. constr. + Subst.", "Afeiçoar-se ao amor leal e compassivo."),
                        hw("וְהַצְנֵעַ לֶכֶת", "vehatsnea léchet", "e andar humildemente", "H6800", "Verbo Hifil inf. + inf.", "Simplicidade, modéstia e reverência."),
                        hw("עִם־אֱלֹהֶיךָ", "im-Eloheicha", "com teu Deus", "H430", "Prep. + Subst. + suf. 2ms", "Comunhão contínua na jornada.")
                    )
                )
            )
        ),
        Passage(
            id = "nam_1",
            testament = Testament.OLD,
            bookNamePt = "Naum",
            bookNameOriginal = "נַחוּם",
            bookTranslit = "Nachum",
            chapter = 1,
            title = "Refúgio no Dia da Angústia",
            subtitle = "A bondade protetora de Deus",
            verseRangeLabel = "7",
            bookOrder = 34,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "nam_1_7",
                    passageId = "nam_1",
                    number = 7,
                    originalText = "טוֹב יְהוָה לְמָעוֹז בְּיוֹם צָרָה וְיֹדֵעַ חֹסֵי בוֹ",
                    transliteration = "Tov YHWH lema'oz beyom tsará, veyodea chosei vo.",
                    ptBrText = "O Senhor é bom, uma fortaleza no dia da angústia, e conhece os que confiam nele.",
                    studyNote = "O nome 'Naum' significa 'consolo'. Em meio ao anúncio de juízo contra a opressão, este verso oferece abrigo seguro aos que se refugiam em Deus.",
                    words = listOf(
                        hw("טוֹב", "tov", "bom", "H2896", "Adj. masc. sing.", "Caráter fiel e acolhedor."),
                        hw("לְמָעוֹז", "lema'oz", "fortaleza / abrigo", "H4581", "Prep. + Subst. masc.", "Bastião seguro nas tempestades."),
                        hw("בְּיוֹם צָרָה", "beyom tsará", "no dia da angústia", "H6869", "Prep. + Subst. + Subst.", "Na hora do aperto extremo."),
                        hw("חֹסֵי בוֹ", "chosei vo", "os que se refugiam nele", "H2620", "Verbo Qal part. pl. + prep.", "Abrigar-se sob as asas do Altíssimo.")
                    )
                )
            )
        ),
        Passage(
            id = "hab_2",
            testament = Testament.OLD,
            bookNamePt = "Habacuque",
            bookNameOriginal = "חֲבַקּוּק",
            bookTranslit = "Chavaquq",
            chapter = 2,
            title = "O Justo Viverá Pela Fé",
            subtitle = "Fidelidade firme em tempos difíceis",
            verseRangeLabel = "4",
            bookOrder = 35,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "hab_2_4",
                    passageId = "hab_2",
                    number = 4,
                    originalText = "וְצַדִּיק בֶּאֱמוּנָתוֹ יִחְיֶה",
                    transliteration = "Vetsadiq be'emunató yichyeh.",
                    ptBrText = "Mas o justo viverá pela sua fé.",
                    studyNote = "Citado três vezes no Novo Testamento (Rm 1:17, Gl 3:11, Hb 10:38), este verso ensina que 'emunah' é confiança firme e lealdade perseverante em Deus.",
                    words = listOf(
                        hw("וְצַדִּיק", "vetsadiq", "e o justo", "H6662", "Conj. + Adj. masc. sing.", "Aquele que permanece reto diante de Deus."),
                        hw("בֶּאֱמוּנָתוֹ", "be'emunató", "pela sua fé / fidelidade", "H530", "Prep. + Subst. fem. + suf. 3ms", "Confiança constante e inabalável."),
                        hw("יִחְיֶה", "yichyeh", "viverá", "H2421", "Verbo Qal impf. 3ms", "Terá vida plena e verdadeira em Deus.")
                    )
                )
            )
        ),
        Passage(
            id = "zep_3",
            testament = Testament.OLD,
            bookNamePt = "Sofonias",
            bookNameOriginal = "צְפַנְיָה",
            bookTranslit = "Tsefanyah",
            chapter = 3,
            title = "Deus Canta Com Júbilo",
            subtitle = "O Senhor poderoso para salvar",
            verseRangeLabel = "17",
            bookOrder = 36,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "zep_3_17",
                    passageId = "zep_3",
                    number = 17,
                    originalText = "יְהוָה אֱלֹהַיִךְ בְּקִרְבֵּךְ גִּבּוֹר יוֹשִׁיעַ יָשִׂישׂ עָלַיִךְ בְּשִׂמְחָה",
                    transliteration = "YHWH Elohayich bekirbech gibor yoshia; yasis aláyich besimchá.",
                    ptBrText = "O Senhor, teu Deus, está no meio de ti, poderoso para salvar; ele se deleitará em ti com alegria.",
                    studyNote = "Uma das imagens mais ternas das Escrituras: o Deus guerreiro ('gibor yoshia') repousa o Seu amor e canta de alegria sobre o Seu povo redimido.",
                    words = listOf(
                        hw("בְּקִרְבֵּךְ", "bekirbech", "no meio de ti", "H7130", "Prep. + Subst. + suf. 2fs", "Presença íntima dentro da comunidade."),
                        hw("גִּבּוֹר", "gibor", "poderoso / valente", "H1368", "Adj./Subst. masc. sing.", "Herói invencível que defende seu povo."),
                        hw("יוֹשִׁיעַ", "yoshia", "salvará", "H3467", "Verbo Hifil impf. 3ms", "Da mesma raiz do nome Yeshua."),
                        hw("בְּשִׂמְחָה", "besimchá", "com alegria", "H8057", "Prep. + Subst. fem.", "Deleite puro e exultação divina.")
                    )
                )
            )
        ),
        Passage(
            id = "hag_2",
            testament = Testament.OLD,
            bookNamePt = "Ageu",
            bookNameOriginal = "חַגַּי",
            bookTranslit = "Chagai",
            chapter = 2,
            title = "A Glória da Nova Casa",
            subtitle = "Neste lugar darei a paz",
            verseRangeLabel = "9",
            bookOrder = 37,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "hag_2_9",
                    passageId = "hag_2",
                    number = 9,
                    originalText = "גָּדוֹל יִהְיֶה כְּבוֹד הַבַּיִת הַזֶּה וּבַמָּקוֹם הַזֶּה אֶתֵּן שָׁלוֹם",
                    transliteration = "Gadol yihyeh kevod habáyit hazeh; uvamaqom hazeh eten shalom.",
                    ptBrText = "A glória desta última casa será maior do que a da primeira, e neste lugar darei a paz.",
                    studyNote = "'Kavod' (כָּבוֹד, glória) evoca o peso luminoso da presença divina — que supera qualquer esplendor arquitetônico e culmina em paz ('shalom').",
                    words = listOf(
                        hw("גָּדוֹל", "gadol", "maior", "H1419", "Adj. masc. sing.", "Supera o esplendor anterior."),
                        hw("כְּבוֹד", "kevod", "a glória de", "H3519", "Subst. masc. constr.", "Presença majestosa de Deus."),
                        hw("הַבַּיִת", "habáyit", "a casa / templo", "H1004", "Art. + Subst. masc.", "Morada de adoração e comunhão."),
                        hw("שָׁלוֹם", "shalom", "paz", "H7965", "Subst. masc. sing.", "Harmonia e reconciliação definitiva.")
                    )
                )
            )
        ),
        Passage(
            id = "zec_4",
            testament = Testament.OLD,
            bookNamePt = "Zacarias",
            bookNameOriginal = "זְכַרְיָה",
            bookTranslit = "Zecharyah",
            chapter = 4,
            title = "Pelo Meu Espírito",
            subtitle = "Não por força nem por poder",
            verseRangeLabel = "6",
            bookOrder = 38,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "zec_4_6",
                    passageId = "zec_4",
                    number = 6,
                    originalText = "לֹא בְחַיִל וְלֹא בְכֹחַ כִּי אִם־בְּרוּחִי אָמַר יְהוָה צְבָאוֹת",
                    transliteration = "Lo vecháyil velo vechóach, ki im-beruchí, amar YHWH tseva'ot.",
                    ptBrText = "Não por força nem por poder, mas pelo meu Espírito, diz o Senhor dos Exércitos.",
                    studyNote = "A obra de Deus não avança pela força militar ('cháyil') ou energia humana ('kóach'), mas pela ação soberana do Seu Espírito ('ruach').",
                    words = listOf(
                        hw("לֹא בְחַיִל", "lo vecháyil", "não por força", "H2428", "Neg. + Prep. + Subst.", "Poderio militar ou recursos humanos."),
                        hw("וְלֹא בְכֹחַ", "velo vechóach", "nem por poder", "H3581", "Conj. + Neg. + Subst.", "Capacidade individual limitada."),
                        hw("בְּרוּחִי", "beruchí", "pelo meu Espírito", "H7307", "Prep. + Subst. fem. + suf. 1cs", "O sopro vivo e eficaz de Deus."),
                        hw("צְבָאוֹת", "tseva'ot", "dos Exércitos", "H6635", "Subst. masc. pl.", "Soberano sobre todas as hostes celestes.")
                    )
                )
            )
        ),
        Passage(
            id = "mal_3",
            testament = Testament.OLD,
            bookNamePt = "Malaquias",
            bookNameOriginal = "מַלְאָכִי",
            bookTranslit = "Mal'achi",
            chapter = 3,
            title = "O Deus Que Não Muda",
            subtitle = "Fidelidade eterna no fechamento do Antigo Testamento",
            verseRangeLabel = "10",
            bookOrder = 39,
            section = CanonSection.MINOR_PROPHETS,
            verses = listOf(
                Verse(
                    id = "mal_3_10",
                    passageId = "mal_3",
                    number = 10,
                    originalText = "אִם־לֹא אֶפְתַּח לָכֶם אֵת אֲרֻבּוֹת הַשָּׁמַיִם וַהֲרִיקֹתִי לָכֶם בְּרָכָה עַד־בְּלִי־דָי",
                    transliteration = "Im-lo eftach lachem et arubot hashamáyim, vahariqoti lachem berachá ad-beli-dai.",
                    ptBrText = "Se eu não vos abrir as janelas do céu e não derramar sobre vós uma bênção tal que não haja lugar onde a recolherdes.",
                    studyNote = "Malaquias encerra os Profetas hebraicos lembrando a generosidade inesgotável de Deus: 'ad-beli-dai' significa literalmente 'até transbordar sem medida'.",
                    words = listOf(
                        hw("אֶפְתַּח", "eftach", "abrirei", "H6605", "Verbo Qal impf. 1cs", "Abrir de par em par os tesouros do céu."),
                        hw("אֲרֻבּוֹת", "arubot", "as janelas / comportas", "H699", "Subst. fem. pl. constr.", "Mesma palavra usada na chuva de Gênesis."),
                        hw("בְּרָכָה", "berachá", "bênção", "H1293", "Subst. fem. sing.", "Favor e provisão vindos de Deus."),
                        hw("עַד־בְּלִי־דָי", "ad-beli-dai", "sem medida / até transbordar", "H1767", "Prep. + Neg. + Subst.", "Mais do que o suficiente.")
                    )
                )
            )
        )
    )
}
