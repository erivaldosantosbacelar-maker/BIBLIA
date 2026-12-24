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

object OldTestamentTorah {
    val passages: List<Passage> = listOf(
        Passage(
            id = "gen_1",
            testament = Testament.OLD,
            bookNamePt = "Gênesis",
            bookNameOriginal = "בְּרֵאשִׁית",
            bookTranslit = "Bereshit",
            chapter = 1,
            title = "A Criação do Universo",
            subtitle = "Princípio, luz e ordenação dos céus e da terra",
            verseRangeLabel = "1–5, 27",
            verses = listOf(
                Verse(
                    id = "gen_1_1",
                    passageId = "gen_1",
                    number = 1,
                    originalText = "בְּרֵאשִׁית בָּרָא אֱלֹהִים אֵת הַשָּׁמַיִם וְאֵת הָאָרֶץ",
                    transliteration = "Bereshit bará Elohim et hashamáyim ve'et ha'árets.",
                    ptBrText = "No princípio, criou Deus os céus e a terra.",
                    studyNote = "O verbo 'bará' (בָּרָא) no Antigo Testamento é usado exclusivamente tendo Deus como sujeito, indicando criação divina soberana e absoluta. 'Et' (אֵת) é o marcador de objeto direto em hebraico e não possui tradução literal em português.",
                    words = listOf(
                        hw("בְּרֵאשִׁית", "bereshit", "no princípio", "H7225", "Prep. + Subst. fem. sing.", "Da raiz רֹאשׁ (rosh, cabeça/começo). Marca o início absoluto da história e da criação."),
                        hw("בָּרָא", "bará", "criou", "H1254", "Verbo Qal perf. 3ms", "Ato criador exclusivo de Deus, trazendo à existência algo novo e ordenado."),
                        hw("אֱלֹהִים", "Elohim", "Deus", "H430", "Subst. masc. pl. (majestático)", "Plural de majestade usado com verbo no singular (בָּרָא), enfatizando plenitude de poder."),
                        hw("אֵת", "et", "[obj. dir.]", "H853", "Partícula de objeto direto", "Indica gramaticalmente que 'os céus' é o objeto direto definido do verbo criar."),
                        hw("הַשָּׁמַיִם", "hashamáyim", "os céus", "H8064", "Art. + Subst. masc. dual", "Designa tanto o firmamento visível quanto a morada celestial."),
                        hw("וְאֵת", "ve'et", "e [obj. dir.]", "H853", "Conj. + Partícula obj. dir.", "Conecta o segundo objeto direto ('a terra') ao ato criador."),
                        hw("הָאָרֶץ", "ha'árets", "a terra", "H776", "Art. + Subst. fem. sing.", "O mundo habitável e a matéria terrestre; junto com 'céus' forma um merismo (tudo o que existe).")
                    )
                ),
                Verse(
                    id = "gen_1_2",
                    passageId = "gen_1",
                    number = 2,
                    originalText = "וְהָאָרֶץ הָיְתָה תֹהוּ וָבֹהוּ וְחֹשֶׁךְ עַל־פְּנֵי תְהוֹם וְרוּחַ אֱלֹהִים מְרַחֶפֶת עַל־פְּנֵי הַמָּיִם",
                    transliteration = "Veha'árets hayetá tohu vavohu, vechóshech al-penei tehom; veruach Elohim merachéfet al-penei hamáyim.",
                    ptBrText = "E a terra era sem forma e vazia; havia trevas sobre a face do abismo, e o Espírito de Deus pairava sobre a face das águas.",
                    studyNote = "A expressão rimada 'tohu vavohu' (תֹהוּ וָבֹהוּ) retrata um estado ainda inabitável e não ordenado. O termo 'ruach' (רוּחַ) significa ao mesmo tempo espírito, vento e sopro — imagem da presença criadora de Deus vibrando sobre o caos.",
                    words = listOf(
                        hw("וְהָאָרֶץ", "veha'árets", "e a terra", "H776", "Conj. + Art. + Subst.", "Retoma a terra recém-mencionada no v.1."),
                        hw("הָיְתָה", "hayetá", "estava / era", "H1961", "Verbo Qal perf. 3fs", "Do verbo 'hayah' (ser, tornar-se, existir)."),
                        hw("תֹהוּ", "tohu", "sem forma", "H8414", "Subst. masc. sing.", "Deserto, desolação, ausência de forma ou ordem."),
                        hw("וָבֹהוּ", "vavohu", "e vazia", "H922", "Conj. + Subst. masc. sing.", "Vazio, sem habitantes. Em par com 'tohu', reforça o estado caótico inicial."),
                        hw("וְחֹשֶׁךְ", "vechóshech", "e trevas", "H2822", "Conj. + Subst. masc. sing.", "Escuridão primordial antes do chamado divino à luz."),
                        hw("עַל־פְּנֵי", "al-penei", "sobre a face de", "H6440", "Prep. + Subst. constr.", "Literalmente 'sobre as faces de'; idioma hebraico para 'sobre a superfície de'."),
                        hw("תְהוֹם", "tehom", "o abismo", "H8415", "Subst. fem. sing.", "Águas profundas, oceano primordial."),
                        hw("וְרוּחַ", "veruach", "e o Espírito", "H7307", "Conj. + Subst. fem. sing.", "Sopro, vento ou Espírito. Ação dinâmica e vivificadora."),
                        hw("אֱלֹהִים", "Elohim", "de Deus", "H430", "Subst. masc. pl.", "Genitivo de posse: o próprio Espírito de Deus."),
                        hw("מְרַחֶפֶת", "merachéfet", "pairava", "H7363", "Verbo Piel part. fem. sing.", "Usado também em Dt 32:11 para a águia que adeja/protege seus filhotes."),
                        hw("הַמָּיִם", "hamáyim", "as águas", "H4325", "Art. + Subst. masc. pl.", "Substantivo sempre no plural em hebraico (máyim).")
                    )
                ),
                Verse(
                    id = "gen_1_3",
                    passageId = "gen_1",
                    number = 3,
                    originalText = "וַיֹּאמֶר אֱלֹהִים יְהִי אוֹר וַיְהִי־אוֹר",
                    transliteration = "Vayómer Elohim: yehi or; vayehi-or.",
                    ptBrText = "E disse Deus: Haja luz! E houve luz.",
                    studyNote = "Em apenas quatro palavras no hebraico ('yehi or, vayehi-or'), a narrativa expressa a eficácia imediata da palavra divina: Deus não luta contra as trevas; Sua fala basta para inaugurar a luz.",
                    words = listOf(
                        hw("וַיֹּאמֶר", "vayómer", "e disse", "H559", "Verbo Qal wayyiqtol 3ms", "Forma narrativa clássica hebraica ('e então Ele disse')."),
                        hw("אֱלֹהִים", "Elohim", "Deus", "H430", "Subst. masc. pl.", "O Criador soberano que fala."),
                        hw("יְהִי", "yehi", "haja / seja", "H1961", "Verbo Qal jussivo 3ms", "Ordem suave ou decreto criativo: 'venha a existir!'"),
                        hw("אוֹר", "or", "luz", "H216", "Subst. com. sing.", "Luminosidade primordial, símbolo de vida, ordem e revelação divina."),
                        hw("וַיְהִי־אוֹר", "vayehi-or", "e houve luz", "H1961", "Wayyiqtol + Subst.", "Cumprimento imediato e eco exato do decreto 'yehi or'.")
                    )
                ),
                Verse(
                    id = "gen_1_4",
                    passageId = "gen_1",
                    number = 4,
                    originalText = "וַיַּרְא אֱלֹהִים אֶת־הָאוֹר כִּי־טוֹב וַיַּבְדֵּל אֱלֹהִים בֵּין הָאוֹר וּבֵין הַחֹשֶׁךְ",
                    transliteration = "Vayar Elohim et-ha'or ki-tov; vayavdel Elohim bein ha'or uvein hachóshech.",
                    ptBrText = "E viu Deus que a luz era boa; e fez Deus separação entre a luz e as trevas.",
                    studyNote = "'Tov' (טוֹב) vai além da beleza estética: significa funcional, íntegro e plenamente alinhado ao propósito do Criador.",
                    words = listOf(
                        hw("וַיַּרְא", "vayar", "e viu", "H7200", "Verbo Qal wayyiqtol 3ms", "Raiz רָאָה (ra'ah, ver/avaliar). Olhar atento do artesão divino."),
                        hw("אֱלֹהִים", "Elohim", "Deus", "H430", "Subst. masc. pl.", "O sujeito que contempla sua obra."),
                        hw("אֶת־הָאוֹר", "et-ha'or", "a luz", "H216", "Obj. dir. + Art. + Subst.", "A luz recém-criada."),
                        hw("כִּי־טוֹב", "ki-tov", "que [era] boa", "H2896", "Conj. + Adj. masc. sing.", "Avaliação de excelência moral e funcional."),
                        hw("וַיַּבְדֵּל", "vayavdel", "e separou", "H914", "Verbo Hifil wayyiqtol 3ms", "Criar limites claros e harmonia no universo."),
                        hw("בֵּין", "bein", "entre", "H996", "Preposição", "Estabelece distinção entre duas esferas."),
                        hw("הַחֹשֶׁךְ", "hachóshech", "as trevas", "H2822", "Art. + Subst.", "Mantida sob controle e limite definido.")
                    )
                ),
                Verse(
                    id = "gen_1_5",
                    passageId = "gen_1",
                    number = 5,
                    originalText = "וַיִּקְרָא אֱלֹהִים לָאוֹר יוֹם וְלַחֹשֶׁךְ קָרָא לָיְלָה וַיְהִי־עֶרֶב וַיְהִי־בֹקֶר יוֹם אֶחָד",
                    transliteration = "Vayiqrá Elohim la'or yom, velachóshech qará láyla; vayehi-érev vayehi-vóqer, yom echad.",
                    ptBrText = "E Deus chamou à luz Dia, e às trevas chamou Noite. E houve tarde e houve manhã: o primeiro dia.",
                    studyNote = "Literalmente o texto diz 'yom echad' (dia um, cardinal) em vez de 'primeiro dia' (ordinal), inaugurando o ritmo sagrado da contagem do tempo bíblico que começa ao entardecer.",
                    words = listOf(
                        hw("וַיִּקְרָא", "vayiqrá", "e chamou", "H7121", "Verbo Qal wayyiqtol 3ms", "No Antigo Oriente, dar nome significava exercer soberania e atribuir vocação."),
                        hw("לָאוֹר", "la'or", "à luz", "H216", "Prep. + Art. + Subst.", "Para a luz."),
                        hw("יוֹם", "yom", "Dia", "H3117", "Subst. masc. sing.", "Período luminoso e ciclo de tempo."),
                        hw("לָיְלָה", "láyla", "Noite", "H3915", "Subst. masc. sing.", "Período de descanso e escuridão."),
                        hw("וַיְהִי־עֶרֶב", "vayehi-érev", "e houve tarde", "H6153", "Wayyiqtol + Subst.", "No calendário bíblico, o dia inicia no crepúsculo."),
                        hw("וַיְהִי־בֹקֶר", "vayehi-vóqer", "e houve manhã", "H1242", "Wayyiqtol + Subst.", "Aurora que completa o ciclo diário."),
                        hw("אֶחָד", "echad", "um / primeiro", "H259", "Numeral cardinal", "Unidade única e inaugural: 'dia um'.")
                    )
                ),
                Verse(
                    id = "gen_1_27",
                    passageId = "gen_1",
                    number = 27,
                    originalText = "וַיִּבְרָא אֱלֹהִים אֶת־הָאָדָם בְּצַלְמוֹ בְּצֶלֶם אֱלֹהִים בָּרָא אֹתוֹ זָכָר וּנְקֵבָה בָּרָא אֹתָם",
                    transliteration = "Vayivrá Elohim et-ha'adam betsalmo, betselem Elohim bará otó; zachar uneqevá bará otam.",
                    ptBrText = "E criou Deus o ser humano à sua imagem; à imagem de Deus o criou; homem e mulher os criou.",
                    studyNote = "O verbo 'bará' aparece três vezes em forma poética. 'Tselem' (צֶלֶם, imagem) evoca uma estátua real colocada por um soberano para representar sua autoridade e cuidado em todo o território.",
                    words = listOf(
                        hw("וַיִּבְרָא", "vayivrá", "e criou", "H1254", "Verbo Qal wayyiqtol 3ms", "Repetido três vezes para destacar o clímax da criação."),
                        hw("אֶת־הָאָדָם", "et-ha'adam", "o ser humano", "H120", "Obj. dir. + Art. + Subst.", "Ligado a אֲדָמָה (adamah, solo/terra). Designa a humanidade em sentido coletivo."),
                        hw("בְּצַלְמוֹ", "betsalmo", "à sua imagem", "H6754", "Prep. + Subst. + suf. 3ms", "Representação visível, dignidade real e relacional de Deus."),
                        hw("אֹתוֹ", "otó", "o / a ele", "H853", "Obj. dir. + suf. 3ms", "Refere-se ao ser humano como unidade."),
                        hw("זָכָר", "zachar", "homem / macho", "H2145", "Adj./Subst. masc. sing.", "Um dos polos complementares da humanidade."),
                        hw("וּנְקֵבָה", "uneqevá", "e mulher / fêmea", "H5347", "Conj. + Subst. fem. sing.", "Igualmente portadora plena da imagem de Deus."),
                        hw("אֹתָם", "otam", "os / a eles", "H853", "Obj. dir. + suf. 3mp", "Plural: ambos refletem juntos a imagem divina.")
                    )
                )
            )
        ),
        Passage(
            id = "exo_3",
            testament = Testament.OLD,
            bookNamePt = "Êxodo",
            bookNameOriginal = "שְׁמוֹת",
            bookTranslit = "Shemot",
            chapter = 3,
            title = "O Nome Revelado na Sarça",
            subtitle = "Eu Sou o que Sou",
            verseRangeLabel = "14–15",
            verses = listOf(
                Verse(
                    id = "exo_3_14",
                    passageId = "exo_3",
                    number = 14,
                    originalText = "וַיֹּאמֶר אֱלֹהִים אֶל־מֹשֶׁה אֶהְיֶה אֲשֶׁר אֶהְיֶה וַיֹּאמֶר כֹּה תֹאמַר לִבְנֵי יִשְׂרָאֵל אֶהְיֶה שְׁלָחַנִי אֲלֵיכֶם",
                    transliteration = "Vayómer Elohim el-Moshe: Ehyeh asher ehyeh; vayómer: ko tomar livnei Yisra'el: Ehyeh shelachani aleichem.",
                    ptBrText = "E disse Deus a Moisés: EU SOU O QUE SOU. Disse mais: Assim dirás aos filhos de Israel: EU SOU me enviou a vós.",
                    studyNote = "'Ehyeh asher ehyeh' deriva da raiz 'hayah' (ser/estar/agir). Não é apenas existência filosófica abstrata, mas presença fiel e ativa: 'Eu estarei presente com vocês como aquele que sempre age'.",
                    words = listOf(
                        hw("אֱלֹהִים", "Elohim", "Deus", "H430", "Subst. masc. pl.", "O Deus da aliança que responde a Moisés."),
                        hw("מֹשֶׁה", "Moshe", "Moisés", "H4872", "Nome próprio", "Significa 'retirado' (das águas)."),
                        hw("אֶהְיֶה", "ehyeh", "EU SOU / ESTAREI", "H1961", "Verbo Qal impf. 1cs", "1ª pessoa de 'hayah'; presença dinâmica e salvadora."),
                        hw("אֲשֶׁר", "asher", "que / quem", "H834", "Pronome relativo", "Conecta a promessa à fidelidade constante."),
                        hw("לִבְנֵי", "livnei", "aos filhos de", "H1121", "Prep. + Subst. constr. pl.", "A descendência de Israel."),
                        hw("יִשְׂרָאֵל", "Yisra'el", "Israel", "H3478", "Nome próprio", "Aquele que luta com Deus."),
                        hw("שְׁלָחַנִי", "shelachani", "me enviou", "H7971", "Verbo Qal perf. 3ms + suf. 1cs", "Credencial profética e missão divina.")
                    )
                ),
                Verse(
                    id = "exo_3_15",
                    passageId = "exo_3",
                    number = 15,
                    originalText = "יְהוָה אֱלֹהֵי אֲבֹתֵיכֶם אֱלֹהֵי אַבְרָהָם אֱלֹהֵי יִצְחָק וֵאלֹהֵי יַעֲקֹב שְׁלָחַנִי אֲלֵיכֶם זֶה־שְּׁמִי לְעֹלָם",
                    transliteration = "YHWH Elohei avoteichem, Elohei Avraham, Elohei Yitschak ve'Elohei Ya'akov, shelachani aleichem; ze-shemi le'olam.",
                    ptBrText = "O Senhor, Deus de vossos pais, o Deus de Abraão, o Deus de Isaque e o Deus de Jacó, me enviou a vós; este é o meu nome eternamente.",
                    studyNote = "O Tetragrama יְהוָה (YHWH) está intimamente ligado a 'Ehyeh' (3ª pessoa: 'Ele é / Ele faz existir'). Na tradição judaica e em muitas traduções brasileiras, é reverentemente lido como 'Adonai' ou 'o SENHOR'.",
                    words = listOf(
                        hw("יְהוָה", "YHWH (Adonai)", "O SENHOR", "H3068", "Nome divino próprio", "Tetragrama sagrado ligado à raiz 'hayah' — fidelidade eterna da aliança."),
                        hw("אֱלֹהֵי", "Elohei", "Deus de", "H430", "Subst. constr. pl.", "Forma construta que liga Deus aos patriarcas."),
                        hw("אֲבֹתֵיכֶם", "avoteichem", "vossos pais", "H1", "Subst. pl. + suf. 2mp", "Ancestrais da promessa."),
                        hw("שְׁמִי", "shemi", "meu nome", "H8034", "Subst. masc. + suf. 1cs", "Caráter, reputação e presença revelada."),
                        hw("לְעֹלָם", "le'olam", "eternamente", "H5769", "Prep. + Subst. masc.", "Para sempre, por todas as gerações.")
                    )
                )
            )
        ),
        Passage(
            id = "num_6",
            testament = Testament.OLD,
            bookNamePt = "Números",
            bookNameOriginal = "בְּמִדְבַּר",
            bookTranslit = "Bamidbar",
            chapter = 6,
            title = "A Bênção Sacerdotal",
            subtitle = "Birkat Kohanim — paz e face resplandecente",
            verseRangeLabel = "24–26",
            verses = listOf(
                Verse(
                    id = "num_6_24",
                    passageId = "num_6",
                    number = 24,
                    originalText = "יְבָרֶכְךָ יְהוָה וְיִשְׁמְרֶךָ",
                    transliteration = "Yevarechecha YHWH veyishmerecha.",
                    ptBrText = "O Senhor te abençoe e te guarde.",
                    studyNote = "A estrutura da bênção sacerdotal cresce em três linhas: 3 palavras (v.24), 5 palavras (v.25) e 7 palavras (v.26) — símbolo poético de proteção crescente e plenitude divina.",
                    words = listOf(
                        hw("יְבָרֶכְךָ", "yevarechecha", "te abençoe", "H1288", "Verbo Piel impf./juss. + suf. 2ms", "Raiz בָּרַךְ (barach): conceder favor, prosperidade espiritual e vida."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "Fonte de toda bênção."),
                        hw("וְיִשְׁמְרֶךָ", "veyishmerecha", "e te guarde", "H8104", "Conj. + Verbo Qal juss. + suf. 2ms", "Raiz שָׁמַר (shamar): vigiar, proteger e preservar com cuidado atento.")
                    )
                ),
                Verse(
                    id = "num_6_25",
                    passageId = "num_6",
                    number = 25,
                    originalText = "יָאֵר יְהוָה פָּנָיו אֵלֶיךָ וִיחֻנֶּךָּ",
                    transliteration = "Ya'er YHWH panav eilecha vichuneka.",
                    ptBrText = "O Senhor faça resplandecer o seu rosto sobre ti e tenha misericórdia de ti.",
                    studyNote = "Na cultura hebraica, um rosto iluminado ('ya'er panav') expressa alegria, acolhimento e favor — o oposto de esconder a face em desagrado.",
                    words = listOf(
                        hw("יָאֵר", "ya'er", "faça resplandecer", "H215", "Verbo Hifil juss. 3ms", "Da raiz אוֹר (or, luz): irradiar luz e alegria."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "O doador da graça."),
                        hw("פָּנָיו", "panav", "seu rosto / face", "H6440", "Subst. pl. + suf. 3ms", "A presença pessoal e acolhedora de Deus."),
                        hw("אֵלֶיךָ", "eilecha", "sobre ti / para ti", "H413", "Prep. + suf. 2ms", "Direcionamento pessoal e íntimo."),
                        hw("וִיחֻנֶּךָּ", "vichuneka", "e te conceda graça", "H2603", "Conj. + Verbo Qal juss. + suf. 2ms", "Raiz חָנַן (chanan): mostrar favor imerecido e compaixão.")
                    )
                ),
                Verse(
                    id = "num_6_26",
                    passageId = "num_6",
                    number = 26,
                    originalText = "יִשָּׂא יְהוָה פָּנָיו אֵלֶיךָ וְיָשֵׂם לְךָ שָׁלוֹם",
                    transliteration = "Yissá YHWH panav eilecha veyasem lecha shalom.",
                    ptBrText = "O Senhor sobre ti levante o seu rosto e te dê a paz.",
                    studyNote = "'Shalom' (שָׁלוֹם) não é apenas ausência de conflito; significa integridade total, harmonia com Deus, saúde da alma e plenitude.",
                    words = listOf(
                        hw("יִשָּׂא", "yissá", "levante / volte", "H5375", "Verbo Qal juss. 3ms", "Erguer a face com afeição e aprovação."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "A fonte última de paz."),
                        hw("פָּנָיו", "panav", "o seu rosto", "H6440", "Subst. pl. + suf. 3ms", "Presença restauradora."),
                        hw("אֵלֶיךָ", "eilecha", "para ti", "H413", "Prep. + suf. 2ms", "Voltado diretamente para o crente."),
                        hw("וְיָשֵׂם", "veyasem", "e estabeleça / dê", "H7760", "Conj. + Verbo Qal juss. 3ms", "Colocar de forma firme e duradoura."),
                        hw("לְךָ", "lecha", "para ti", "H0", "Prep. + suf. 2ms", "Benefício pessoal."),
                        hw("שָׁלוֹם", "shalom", "paz / plenitude", "H7965", "Subst. masc. sing.", "Harmonia completa, bem-estar integral e reconciliação com Deus.")
                    )
                )
            )
        ),
        Passage(
            id = "deu_6",
            testament = Testament.OLD,
            bookNamePt = "Deuteronômio",
            bookNameOriginal = "דְּבָרִים",
            bookTranslit = "Devarim",
            chapter = 6,
            title = "O Shemá Israel",
            subtitle = "A confissão central de fé e amor indivisível",
            verseRangeLabel = "4–5",
            verses = listOf(
                Verse(
                    id = "deu_6_4",
                    passageId = "deu_6",
                    number = 4,
                    originalText = "שְׁמַע יִשְׂרָאֵל יְהוָה אֱלֹהֵינוּ יְהוָה אֶחָד",
                    transliteration = "Shemá Yisra'el: YHWH Eloheinu, YHWH echad.",
                    ptBrText = "Ouve, ó Israel: o Senhor, nosso Deus, é o único Senhor.",
                    studyNote = "O verbo 'shemá' (שְׁמַע) significa tanto ouvir com os ouvidos quanto atender e obedecer com a vida inteira. Jesus citou este versículo como o maior mandamento (Mc 12:29).",
                    words = listOf(
                        hw("שְׁמַע", "shemá", "ouve / obedece", "H8085", "Verbo Qal impv. 2ms", "Escutar ativamente com disposição de obedecer."),
                        hw("יִשְׂרָאֵל", "Yisra'el", "Israel", "H3478", "Nome próprio", "O povo da aliança."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "O Deus vivo e único."),
                        hw("אֱלֹהֵינוּ", "Eloheinu", "nosso Deus", "H430", "Subst. pl. + suf. 1cp", "Relação pessoal e comunitária de aliança."),
                        hw("אֶחָד", "echad", "um / único", "H259", "Numeral cardinal", "Unicidade absoluta de Deus e exclusividade de devoção.")
                    )
                ),
                Verse(
                    id = "deu_6_5",
                    passageId = "deu_6",
                    number = 5,
                    originalText = "וְאָהַבְתָּ אֵת יְהוָה אֱלֹהֶיךָ בְּכָל־לְבָבְךָ וּבְכָל־נַפְשְׁךָ וּבְכָל־מְאֹדֶךָ",
                    transliteration = "Ve'ahavta et YHWH Eloheicha, bechol-levavcha, uvechol-nafshecha, uvechol-me'odecha.",
                    ptBrText = "Amarás, pois, o Senhor, teu Deus, de todo o teu coração, de toda a tua alma e de todas as tuas forças.",
                    studyNote = "'Levav' (לְבָב) abrange mente, vontade e afeições. 'Néfesh' (נֶפֶשׁ) é a própria vida/ser integral. 'Me'od' (מְאֹד) é literalmente 'muito-ness' — toda a tua capacidade e recursos.",
                    words = listOf(
                        hw("וְאָהַבְתָּ", "ve'ahavta", "e amarás", "H157", "Verbo Qal weqatal 2ms", "Amor de aliança expresso em lealdade e ação concreta."),
                        hw("יְהוָה", "YHWH", "O SENHOR", "H3068", "Nome próprio divino", "O único digno de devoção suprema."),
                        hw("אֱלֹהֶיךָ", "Eloheicha", "teu Deus", "H430", "Subst. + suf. 2ms", "Relação íntima pessoal."),
                        hw("בְּכָל־לְבָבְךָ", "bechol-levavcha", "de todo o teu coração", "H3824", "Prep. + Subst. + suf. 2ms", "Sede do pensamento, consciência e decisões."),
                        hw("נַפְשְׁךָ", "nafshecha", "tua alma / vida", "H5315", "Subst. fem. + suf. 2ms", "Todo o ser vivente e suas aspirações."),
                        hw("מְאֹדֶךָ", "me'odecha", "tuas forças / recursos", "H3966", "Adv./Subst. + suf. 2ms", "Toda a energia, empenho e bens disponíveis.")
                    )
                )
            )
        )
    )
}
