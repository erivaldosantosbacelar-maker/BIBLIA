package com.example.data.corpus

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

object NewTestamentGospels {
    val passages: List<Passage> = listOf(
        Passage(
            id = "joh_1",
            testament = Testament.NEW,
            bookNamePt = "João",
            bookNameOriginal = "Κατὰ Ἰωάννην",
            bookTranslit = "Kata Iōannēn",
            chapter = 1,
            title = "O Prólogo do Logos",
            subtitle = "O Verbo eterno que se fez carne",
            verseRangeLabel = "1–5, 14",
            verses = listOf(
                Verse(
                    id = "joh_1_1",
                    passageId = "joh_1",
                    number = 1,
                    originalText = "Ἐν ἀρχῇ ἦν ὁ λόγος, καὶ ὁ λόγος ἦν πρὸς τὸν θεόν, καὶ θεὸς ἦν ὁ λόγος.",
                    transliteration = "En archē ēn ho logos, kai ho logos ēn pros ton theon, kai theos ēn ho logos.",
                    ptBrText = "No princípio era o Verbo, e o Verbo estava com Deus, e o Verbo era Deus.",
                    studyNote = "João ecoa intencionalmente Gênesis 1:1 ('Bereshit' / 'En archē'). O verbo imperfeito 'ēn' (ἦν) expressa existência eterna e contínua, enquanto 'pros' (πρός) denota comunhão íntima face a face.",
                    words = listOf(
                        gw("Ἐν", "En", "no", "G1722", "Preposição + dativo", "Indica ponto de partida ou esfera."),
                        gw("ἀρχῇ", "archē", "princípio", "G746", "Subst. fem. dat. sing.", "Eco direto de בְּרֵאשִׁית (Bereshit) em Gn 1:1 na Septuaginta."),
                        gw("ἦν", "ēn", "era / existia", "G1510", "Verbo impf. ativo 3ps", "Existência eterna contínua antes da criação."),
                        gw("ὁ λόγος", "ho logos", "o Verbo / a Palavra", "G3056", "Art. + Subst. masc. nom.", "Autoexpressão eterna de Deus — unindo o 'Davar' hebraico e o 'Logos' grego."),
                        gw("καί", "kai", "e", "G2532", "Conjunção", "Conecta as três grandes afirmações sobre o Logos."),
                        gw("πρὸς", "pros", "com / junto a", "G4314", "Preposição + acusativo", "Relação pessoal dinâmica, 'voltado face a face para'."),
                        gw("τὸν θεόν", "ton theon", "Deus", "G2316", "Art. + Subst. masc. acus.", "O Pai eterno."),
                        gw("θεὸς", "theos", "Deus (divino)", "G2316", "Subst. predicativo nom.", "Sem artigo para enfatizar natureza/qualidade divina plena do Logos.")
                    )
                ),
                Verse(
                    id = "joh_1_4",
                    passageId = "joh_1",
                    number = 4,
                    originalText = "ἐν αὐτῷ ζωὴ ἦν, καὶ ἡ ζωὴ ἦν τὸ φῶς τῶν ἀνθρώπων.",
                    transliteration = "En autō zōē ēn, kai hē zōē ēn to phōs tōn anthrōpōn.",
                    ptBrText = "Nele estava a vida, e a vida era a luz da humanidade.",
                    studyNote = "'Zōē' (ζωή) não é apenas vida biológica ('bios'), mas a vida espiritual verdadeira e eterna que flui de Deus e ilumina os corações.",
                    words = listOf(
                        gw("ἐν αὐτῷ", "en autō", "nele", "G846", "Prep. + Pron. dat. 3ms", "Na pessoa eterna do Logos."),
                        gw("ζωὴ", "zōē", "vida", "G2222", "Subst. fem. nom. sing.", "Vida plena, eterna e autêntica em Deus."),
                        gw("ἦν", "ēn", "estava / era", "G1510", "Verbo impf. ativo 3ps", "Fonte perene."),
                        gw("τὸ φῶς", "to phōs", "a luz", "G5457", "Art. + Subst. neutro nom.", "Revelação verdadeira que dissipa a escuridão."),
                        gw("τῶν ἀνθρώπων", "tōn anthrōpōn", "dos seres humanos", "G444", "Art. + Subst. gen. pl.", "Toda a família humana.")
                    )
                ),
                Verse(
                    id = "joh_1_5",
                    passageId = "joh_1",
                    number = 5,
                    originalText = "καὶ τὸ φῶς ἐν τῇ σκοτίᾳ φαίνει, καὶ ἡ σκοτία αὐτὸ οὐ κατέλαβεν.",
                    transliteration = "Kai to phōs en tē skotia phainei, kai hē skotia auto ou katelaben.",
                    ptBrText = "E a luz resplandece nas trevas, e as trevas não prevaleceram contra ela.",
                    studyNote = "'Katelaben' (κατέλαβεν) possui duplo sentido intencional em João: as trevas não 'compreenderam' nem conseguiram 'vencer/apagar' a luz de Cristo.",
                    words = listOf(
                        gw("τὸ φῶς", "to phōs", "a luz", "G5457", "Subst. neutro nom.", "Cristo como luz eterna."),
                        gw("ἐν τῇ σκοτίᾳ", "en tē skotia", "nas trevas", "G4653", "Prep. + Subst. fem. dat.", "O mundo em escuridão espiritual."),
                        gw("φαίνει", "phainei", "resplandece", "G5316", "Verbo pres. ativo 3ps", "Presente contínuo: continua brilhando agora!"),
                        gw("οὐ κατέλαβεν", "ou katelaben", "não venceram / compreenderam", "G2638", "Neg. + Verbo aoristo ativo", "Não puderam dominar, extinguir nem apreender.")
                    )
                ),
                Verse(
                    id = "joh_1_14",
                    passageId = "joh_1",
                    number = 14,
                    originalText = "Καὶ ὁ λόγος σὰρξ ἐγένετο καὶ ἐσκήνωσεν ἐν ἡμῖν, καὶ ἐθεασάμεθα τὴν δόξαν αὐτοῦ, πλήρης χάριτος καὶ ἀληθείας.",
                    transliteration = "Kai ho logos sarx egeneto kai eskēnōsen en hēmin, kai etheasametha tēn doxan autou, plērēs charitos kai alētheias.",
                    ptBrText = "E o Verbo se fez carne e habitou entre nós; e contemplamos a sua glória, cheio de graça e de verdade.",
                    studyNote = "'Eskēnōsen' (ἐσκήνωσεν) significa literalmente 'armou sua tenda / tabernaculou entre nós' — evocando o Tabernáculo de Êxodo onde a glória de Deus habitava com Israel. 'Charitos kai alētheias' ecoa o par hebraico 'chesed ve'emet'!",
                    words = listOf(
                        gw("ὁ λόγος", "ho logos", "o Verbo", "G3056", "Subst. masc. nom.", "O mesmo Verbo eterno do v.1."),
                        gw("σὰρξ", "sarx", "carne", "G4561", "Subst. fem. nom.", "Natureza humana real, vulnerável e concreta."),
                        gw("ἐγένετο", "egeneto", "se fez / tornou-se", "G1096", "Verbo aoristo médio 3ps", "Evento histórico decisivo da encarnação."),
                        gw("ἐσκήνωσεν", "eskēnōsen", "habitou / tabernaculou", "G4637", "Verbo aoristo ativo 3ps", "Da raiz σκηνή (tenda/tabernáculo)."),
                        gw("ἐν ἡμῖν", "en hēmin", "entre nós", "G1473", "Prep. + Pron. dat. 1pp", "Presença acessível à humanidade."),
                        gw("δόξαν", "doxan", "glória", "G1391", "Subst. fem. acus.", "Equivalente ao hebraico כָּבוֹד (kavod): esplendor divino."),
                        gw("χάριτος", "charitos", "de graça", "G5485", "Subst. fem. gen.", "Favor imerecido; ecoa חֶסֶד (chesed)."),
                        gw("ἀληθείας", "alētheias", "de verdade", "G225", "Subst. fem. gen.", "Fidelidade firme; ecoa אֱמֶת (emet).")
                    )
                )
            )
        ),
        Passage(
            id = "joh_3",
            testament = Testament.NEW,
            bookNamePt = "João",
            bookNameOriginal = "Κατὰ Ἰωάννην",
            bookTranslit = "Kata Iōannēn",
            chapter = 3,
            title = "O Amor de Deus ao Mundo",
            subtitle = "A dádiva do Filho unigênito",
            verseRangeLabel = "16–17",
            verses = listOf(
                Verse(
                    id = "joh_3_16",
                    passageId = "joh_3",
                    number = 16,
                    originalText = "Οὕτως γὰρ ἠγάπησεν ὁ θεὸς τὸν κόσμον, ὥστε τὸν υἱὸν τὸν μονογενῆ ἔδωκεν.",
                    transliteration = "Houtōs gar ēgapēsen ho theos ton kosmon, hōste ton huion ton monogenē edōken.",
                    ptBrText = "Porque Deus amou o mundo de tal maneira que deu o seu Filho unigênito.",
                    studyNote = "'Houtōs' (οὕτως) significa tanto 'de tal maneira' (intensidade) quanto 'desta forma' (modo). O amor 'ēgapēsen' (ἀγαπάω) é um amor sacrificial e voluntário dirigido ao 'kosmos' (mundo inteiro).",
                    words = listOf(
                        gw("Οὕτως", "Houtōs", "de tal maneira", "G3779", "Advérbio de modo", "Enfatiza o modo e a profundidade do amor divino."),
                        gw("ἠγάπησεν", "ēgapēsen", "amou", "G25", "Verbo aoristo ativo 3ps", "Amor ágape: entrega sacrificial decidida."),
                        gw("ὁ θεὸς", "ho theos", "Deus", "G2316", "Art. + Subst. nom.", "O Pai como iniciador da salvação."),
                        gw("τὸν κόσμον", "ton kosmon", "o mundo", "G2889", "Art. + Subst. acus.", "Toda a humanidade, necessitada de redenção."),
                        gw("τὸν υἱὸν", "ton huion", "o Filho", "G5207", "Art. + Subst. acus.", "O dom supremo do Pai."),
                        gw("μονογενῆ", "monogenē", "unigênito / único", "G3439", "Adj. masc. acus.", "Literalmente 'único em sua espécie', amado de modo singular."),
                        gw("ἔδωκεν", "edōken", "deu / entregou", "G1325", "Verbo aoristo ativo 3ps", "Dádiva livre e definitiva na cruz.")
                    )
                ),
                Verse(
                    id = "joh_3_17",
                    passageId = "joh_3",
                    number = 17,
                    originalText = "οὐ γὰρ ἀπέστειλεν ὁ θεὸς τὸν υἱὸν εἰς τὸν κόσμον ἵνα κρίνῃ τὸν κόσμον, ἀλλ᾽ ἵνα σωθῇ ὁ κόσμος δι᾽ αὐτοῦ.",
                    transliteration = "Ou gar apesteilen ho theos ton huion eis ton kosmon hina krinē ton kosmon, all' hina sōthē ho kosmos di' autou.",
                    ptBrText = "Pois Deus enviou o seu Filho ao mundo não para condenar o mundo, mas para que o mundo fosse salvo por meio dele.",
                    studyNote = "'Sōthē' (σωθῇ) vem de 'sōzō' (salvar, libertar, curar e restaurar completamente). A missão primordial do Filho é de resgate, não de condenação.",
                    words = listOf(
                        gw("ἀπέστειλεν", "apesteilen", "enviou", "G649", "Verbo aoristo ativo 3ps", "Raiz de 'apóstolo': enviar com missão autorizada."),
                        gw("κρίνῃ", "krinē", "condene / julgue", "G2919", "Verbo aoristo subj. 3ps", "Pronunciar sentença de condenação."),
                        gw("σωθῇ", "sōthē", "seja salvo", "G4982", "Verbo aoristo pass. subj.", "Liberto, curado e reconciliado com Deus."),
                        gw("δι᾽ αὐτοῦ", "di' autou", "por meio dele", "G1223", "Prep. + Pron. gen. 3ms", "Apenas através da obra de Cristo.")
                    )
                )
            )
        ),
        Passage(
            id = "mat_5",
            testament = Testament.NEW,
            bookNamePt = "Mateus",
            bookNameOriginal = "Κατὰ Ματθαῖον",
            bookTranslit = "Kata Matthaion",
            chapter = 5,
            title = "As Bem-Aventuranças",
            subtitle = "Sermão do Monte — os valores do Reino dos Céus",
            verseRangeLabel = "3–9",
            verses = listOf(
                Verse(
                    id = "mat_5_3",
                    passageId = "mat_5",
                    number = 3,
                    originalText = "Μακάριοι οἱ πτωχοὶ τῷ πνεύματι, ὅτι αὐτῶν ἐστιν ἡ βασιλεία τῶν οὐρανῶν.",
                    transliteration = "Makarioi hoi ptōchoi tō pneumati, hoti autōn estin hē basileia tōn ouranōn.",
                    ptBrText = "Bem-aventurados os pobres de espírito, porque deles é o Reino dos Céus.",
                    studyNote = "'Makarioi' (μακάριοι) traduz o hebraico 'ashrei' (Sl 1:1): não é mera emoção passageira, mas uma condição de profunda alegria e favor divino. 'Ptōchos' designa quem reconhece dependência total de Deus.",
                    words = listOf(
                        gw("Μακάριοι", "Makarioi", "bem-aventurados", "G3107", "Adj. masc. nom. pl.", "Abençoados, plenamente felizes diante de Deus."),
                        gw("οἱ πτωχοὶ", "hoi ptōchoi", "os pobres / mendicantes", "G4434", "Art. + Adj. nom. pl.", "Humilde consciência de total dependência da graça."),
                        gw("τῷ πνεύματι", "tō pneumati", "de espírito", "G4151", "Subst. neutro dat. sing.", "No íntimo da alma e diante de Deus."),
                        gw("ἡ βασιλεία", "hē basileia", "o reino", "G932", "Subst. fem. nom.", "O reinado ativo e soberano de Deus."),
                        gw("τῶν οὐρανῶν", "tōn ouranōn", "dos céus", "G3772", "Art. + Subst. gen. pl.", "Expressão reverente judaica típica de Mateus.")
                    )
                ),
                Verse(
                    id = "mat_5_6",
                    passageId = "mat_5",
                    number = 6,
                    originalText = "μακάριοι οἱ πεινῶντες καὶ διψῶντες τὴν δικαιοσύνην, ὅτι αὐτοὶ χορτασθήσονται.",
                    transliteration = "Makarioi hoi peinōntes kai dipsōntes tēn dikaiosynēn, hoti autoi chortasthēsontai.",
                    ptBrText = "Bem-aventurados os que têm fome e sede de justiça, porque serão fartos.",
                    studyNote = "'Dikaiosynē' (δικαιοσύνη) une justiça relacional diante de Deus e retidão ética para com o próximo.",
                    words = listOf(
                        gw("πεινῶντες", "peinōntes", "os que têm fome", "G3983", "Part. pres. ativo nom. pl.", "Desejo profundo e constante."),
                        gw("διψῶντες", "dipsōntes", "e sede", "G1372", "Part. pres. ativo nom. pl.", "Anelo vital que não se contenta com menos."),
                        gw("δικαιοσύνην", "dikaiosynēn", "justiça / retidão", "G1343", "Subst. fem. acus.", "Conformidade plena com o caráter de Deus."),
                        gw("χορτασθήσονται", "chortasthēsontai", "serão saciados", "G5526", "Verbo fut. passivo 3pp", "Plenamente satisfeitos pela graça divina.")
                    )
                ),
                Verse(
                    id = "mat_5_9",
                    passageId = "mat_5",
                    number = 9,
                    originalText = "μακάριοι οἱ εἰρηνοποιοί, ὅτι αὐτοὶ υἱοὶ θεοῦ κληθήσονται.",
                    transliteration = "Makarioi hoi eirēnopoioi, hoti autoi huioi theou klēthēsontai.",
                    ptBrText = "Bem-aventurados os pacificadores, porque serão chamados filhos de Deus.",
                    studyNote = "'Eirēnopoios' une 'eirēnē' (paz/shalom) e 'poieō' (fazer). Não são apenas passivos amantes da calma, mas construtores ativos de reconciliação.",
                    words = listOf(
                        gw("εἰρηνοποιοί", "eirēnopoioi", "pacificadores", "G1518", "Adj./Subst. nom. pl.", "Aqueles que trabalham ativamente para restaurar a paz."),
                        gw("υἱοὶ θεοῦ", "huioi theou", "filhos de Deus", "G5207", "Subst. nom. pl. + gen.", "Refletem o caráter pacificador do próprio Pai."),
                        gw("κληθήσονται", "klēthēsontai", "serão chamados", "G2564", "Verbo fut. passivo 3pp", "Reconhecidos publicamente como pertencentes a Deus.")
                    )
                )
            )
        ),
        Passage(
            id = "mat_6",
            testament = Testament.NEW,
            bookNamePt = "Mateus",
            bookNameOriginal = "Κατὰ Ματθαῖον",
            bookTranslit = "Kata Matthaion",
            chapter = 6,
            title = "A Oração do Pai Nosso",
            subtitle = "O modelo de intimidade e reverência ao Pai",
            verseRangeLabel = "9–13",
            verses = listOf(
                Verse(
                    id = "mat_6_9",
                    passageId = "mat_6",
                    number = 9,
                    originalText = "Πάτερ ἡμῶν ὁ ἐν τοῖς οὐρανοῖς· ἁγιασθήτω τὸ ὄνομά σου·",
                    transliteration = "Pater hēmōn ho en tois ouranois; hagiasthētō to onoma sou;",
                    ptBrText = "Pai nosso que estás nos céus, santificado seja o teu nome.",
                    studyNote = "O pronome 'hēmōn' (nosso) convida à oração comunitária. 'Hagiasthētō' é um imperativo aoristo passivo reverente: 'seja o teu nome honrado como santo'.",
                    words = listOf(
                        gw("Πάτερ ἡμῶν", "Pater hēmōn", "Pai nosso", "G3962", "Subst. voc. + pron. gen.", "Intimidade filial combinada à comunhão fraterna."),
                        gw("οὐρανοῖς", "ouranois", "céus", "G3772", "Subst. masc. dat. pl.", "Majestade transcendente do Pai."),
                        gw("ἁγιασθήτω", "hagiasthētō", "seja santificado", "G37", "Verbo aoristo pass. impv.", "Que o teu nome seja tratado com absoluta reverência."),
                        gw("ὄνομά σου", "onoma sou", "teu nome", "G3686", "Subst. neutro + gen.", "O próprio caráter e glória revelada de Deus.")
                    )
                ),
                Verse(
                    id = "mat_6_10",
                    passageId = "mat_6",
                    number = 10,
                    originalText = "ἐλθέτω ἡ βασιλεία σου· γενηθήτω τὸ θέλημά σου, ὡς ἐν οὐρανῷ καὶ ἐπὶ γῆς·",
                    transliteration = "Elthetō hē basileia sou; genēthētō to thelēma sou, hōs en ouranō kai epi gēs.",
                    ptBrText = "Venha o teu reino; seja feita a tua vontade, assim na terra como no céu.",
                    studyNote = "A oração pede que o governo amoroso de Deus que já reina plenamente nos céus molde também a realidade presente da terra.",
                    words = listOf(
                        gw("ἐλθέτω", "elthetō", "venha", "G2064", "Verbo aoristo impv. 3ps", "Desejo urgente pela chegada do reinado divino."),
                        gw("βασιλεία", "basileia", "reino", "G932", "Subst. fem. nom.", "Soberania e justiça redentora de Deus."),
                        gw("θέλημά σου", "thelēma sou", "tua vontade", "G2307", "Subst. neutro + gen.", "O bom propósito eterno do Pai."),
                        gw("οὐρανῷ", "ouranō", "no céu", "G3772", "Subst. dat. sing.", "Onde a vontade divina é obedecida perfeitamente."),
                        gw("γῆς", "gēs", "na terra", "G1093", "Subst. fem. gen.", "Onde somos chamados a encarnar esse amor.")
                    )
                ),
                Verse(
                    id = "mat_6_11",
                    passageId = "mat_6",
                    number = 11,
                    originalText = "τὸν ἄρτον ἡμῶν τὸν ἐπιούσιον δὸς ἡμῖν σήμερον·",
                    transliteration = "Ton arton hēmōn ton epiousion dos hēmin sēmeron.",
                    ptBrText = "O pão nosso de cada dia dá-nos hoje.",
                    studyNote = "'Epiousios' (ἐπιούσιος) é uma das palavras mais raras do grego antigo — aparece apenas no Pai Nosso (Mt e Lc)! Significa 'o pão necessário para hoje / para o dia seguinte'.",
                    words = listOf(
                        gw("ἄρτον", "arton", "pão", "G740", "Subst. masc. acus.", "O alimento essencial do corpo e da alma."),
                        gw("ἐπιούσιον", "epiousion", "de cada dia / necessário", "G1967", "Adj. masc. acus.", "Palavra singular: sustento diário suficiente."),
                        gw("δὸς", "dos", "dá", "G1325", "Verbo aoristo impv. 2ps", "Pedido humilde e confiante."),
                        gw("σήμερον", "sēmeron", "hoje", "G4594", "Advérbio", "Dependência diária, como o maná no deserto.")
                    )
                )
            )
        ),
        Passage(
            id = "joh_14",
            testament = Testament.NEW,
            bookNamePt = "João",
            bookNameOriginal = "Κατὰ Ἰωάννην",
            bookTranslit = "Kata Iōannēn",
            chapter = 14,
            title = "O Caminho, a Verdade e a Vida",
            subtitle = "Consolo aos corações turbados",
            verseRangeLabel = "1, 6",
            verses = listOf(
                Verse(
                    id = "joh_14_1",
                    passageId = "joh_14",
                    number = 1,
                    originalText = "Μὴ ταρασσέσθω ὑμῶν ἡ καρδία· πιστεύετε εἰς τὸν θεόν, καὶ εἰς ἐμὲ πιστεύετε.",
                    transliteration = "Mē tarassesthō hymōn hē kardia; pisteuete eis ton theon, kai eis eme pisteuete.",
                    ptBrText = "Não se turbe o vosso coração; credes em Deus, crede também em mim.",
                    studyNote = "'Tarassesthō' descreve águas agitadas por uma tempestade. Jesus oferece serenidade baseada na confiança pessoal em Deus e nele mesmo.",
                    words = listOf(
                        gw("Μὴ ταρασσέσθω", "Mē tarassesthō", "não se agite / turbe", "G5015", "Neg. + Verbo pres. pass. impv.", "Não deixe a ansiedade dominar o coração."),
                        gw("ἡ καρδία", "hē kardia", "o coração", "G2588", "Subst. fem. nom.", "Centro das emoções, mente e confiança."),
                        gw("πιστεύετε", "pisteuete", "crede / confiai", "G4100", "Verbo pres. ativo", "Confiança contínua e entrega pessoal.")
                    )
                ),
                Verse(
                    id = "joh_14_6",
                    passageId = "joh_14",
                    number = 6,
                    originalText = "Ἐγώ εἰμι ἡ ὁδὸς καὶ ἡ ἀλήθεια καὶ ἡ ζωή· οὐδεὶς ἔρχεται πρὸς τὸν πατέρα εἰ μὴ δι᾽ ἐμοῦ.",
                    transliteration = "Egō eimi hē hodos kai hē alētheia kai hē zōē; oudeis erchetai pros ton patera ei mē di' emou.",
                    ptBrText = "Eu sou o caminho, a verdade e a vida; ninguém vem ao Pai senão por mim.",
                    studyNote = "Uma das sete declarações solenes 'Egō eimi' (Eu Sou) de João — ecoando Êxodo 3:14. Jesus não apenas mostra um caminho; Ele próprio é o caminho ao Pai.",
                    words = listOf(
                        gw("Ἐγώ εἰμι", "Egō eimi", "Eu sou", "G1473", "Pron. enfático + Verbo", "Identidade divina solene."),
                        gw("ἡ ὁδὸς", "hē hodos", "o caminho", "G3598", "Art. + Subst. fem. nom.", "A estrada viva de acesso ao Pai."),
                        gw("ἡ ἀλήθεια", "hē alētheia", "a verdade", "G225", "Art. + Subst. fem. nom.", "A revelação fidedigna de Deus."),
                        gw("ἡ ζωή", "hē zōē", "a vida", "G2222", "Art. + Subst. fem. nom.", "A plenitude da vida eterna."),
                        gw("τὸν πατέρα", "ton patera", "o Pai", "G3962", "Art. + Subst. masc. acus.", "Comunhão restaurada com Deus Pai.")
                    )
                )
            )
        )
    )
}
