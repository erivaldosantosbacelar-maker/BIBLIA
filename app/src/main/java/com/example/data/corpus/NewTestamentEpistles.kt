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

object NewTestamentEpistles {
    val passages: List<Passage> = listOf(
        Passage(
            id = "rom_8",
            testament = Testament.NEW,
            bookNamePt = "Romanos",
            bookNameOriginal = "Πρὸς Ῥωμαίους",
            bookTranslit = "Pros Rhōmaious",
            chapter = 8,
            title = "Vida no Espírito e Amor Inseparável",
            subtitle = "Nenhuma condenação e vitória em Cristo",
            verseRangeLabel = "1, 28, 38–39",
            verses = listOf(
                Verse(
                    id = "rom_8_1",
                    passageId = "rom_8",
                    number = 1,
                    originalText = "Οὐδὲν ἄρα νῦν κατάκριμα τοῖς ἐν Χριστῷ Ἰησοῦ.",
                    transliteration = "Ouden ara nyn katakrima tois en Christō Iēsou.",
                    ptBrText = "Portanto, agora nenhuma condenação há para os que estão em Cristo Jesus.",
                    studyNote = "O versículo abre com a negação enfática 'Ouden' (οὐδέν — absolutamente nenhuma!). 'Katakrima' (κατάκριμα) é um termo jurídico que abrange tanto a sentença quanto a pena executada.",
                    words = listOf(
                        gw("Οὐδὲν", "Ouden", "nenhuma", "G3762", "Adj. neutro nom.", "Em primeiro lugar na frase grega para máxima ênfase."),
                        gw("νῦν", "nyn", "agora", "G3568", "Advérbio temporal", "Nova era da graça inaugurada em Cristo."),
                        gw("κατάκριμα", "katakrima", "condenação", "G2631", "Subst. neutro nom.", "Veredito e punição judicial anulados pela cruz."),
                        gw("ἐν Χριστῷ", "en Christō", "em Cristo", "G5547", "Prep. + Nome próprio dat.", "União espiritual salvadora com o Messias.")
                    )
                ),
                Verse(
                    id = "rom_8_28",
                    passageId = "rom_8",
                    number = 28,
                    originalText = "οἴδαμεν δὲ ὅτι τοῖς ἀγαπῶσιν τὸν θεὸν πάντα συνεργεῖ εἰς ἀγαθόν.",
                    transliteration = "Oidamen de hoti tois agapōsin ton theon panta synergei eis agathon.",
                    ptBrText = "E sabemos que todas as coisas cooperam para o bem daqueles que amam a Deus.",
                    studyNote = "'Synergei' (συνεργεῖ) deu origem à palavra 'sinergia': Deus tece soberanamente até mesmo provações para o bem maior de conformar os seus filhos à imagem de Cristo.",
                    words = listOf(
                        gw("οἴδαμεν", "oidamen", "sabemos", "G1492", "Verbo perf. ativo 1pp", "Certeza firme baseada nas promessas divinas."),
                        gw("ἀγαπῶσιν", "agapōsin", "os que amam", "G25", "Part. pres. ativo dat. pl.", "Amor contínuo e devotado a Deus."),
                        gw("πάντα", "panta", "todas as coisas", "G3956", "Adj. neutro nom. pl.", "Cada circunstância, alegre ou dolorosa."),
                        gw("συνεργεῖ", "synergei", "cooperam", "G4903", "Verbo pres. ativo 3ps", "Trabalham em conjunto sob a providência divina."),
                        gw("ἀγαθόν", "agathon", "o bem", "G18", "Adj. neutro acus.", "O bem supremo espiritual e eterno.")
                    )
                ),
                Verse(
                    id = "rom_8_38",
                    passageId = "rom_8",
                    number = 38,
                    originalText = "πέπεισμαι γὰρ ὅτι οὔτε θάνατος οὔτε ζωὴ οὔτε ἄγγελοι οὔτε ἀρχαὶ δυνήσεται ἡμᾶς χωρίσαι ἀπὸ τῆς ἀγάπης τοῦ θεοῦ.",
                    transliteration = "Pepeismai gar hoti oute thanatos oute zōē oute angeloi oute archai dynēsetai hēmas chōrisai apo tēs agapēs tou theou.",
                    ptBrText = "Porque estou certo de que nem a morte, nem a vida, nem anjos, nem principados poderão nos separar do amor de Deus.",
                    studyNote = "'Pepeismai' está no tempo perfeito grego: 'fui plenamente persuadido e permaneço convicto'. Nada no cosmos pode quebrar o vínculo da 'agapē' de Deus em Cristo.",
                    words = listOf(
                        gw("πέπεισμαι", "pepeismai", "estou persuadido", "G3982", "Verbo perf. pass. 1ps", "Convicção inabalável enraizada no evangelho."),
                        gw("θάνατος", "thanatos", "morte", "G2288", "Subst. masc. nom.", "Nem o último inimigo pode nos afastar de Deus."),
                        gw("χωρίσαι", "chōrisai", "separar", "G5563", "Verbo aoristo inf. ativo", "Arrancar ou dividir de modo definitivo."),
                        gw("τῆς ἀγάπης", "tēs agapēs", "do amor", "G26", "Art. + Subst. fem. gen.", "Amor fiel e imutável de Deus em Cristo Jesus.")
                    )
                )
            )
        ),
        Passage(
            id = "cor1_13",
            testament = Testament.NEW,
            bookNamePt = "1 Coríntios",
            bookNameOriginal = "Πρὸς Κορινθίους Αʹ",
            bookTranslit = "Pros Korinthious A",
            chapter = 13,
            title = "O Hino do Amor (Ágape)",
            subtitle = "O caminho sobremodo excelente",
            verseRangeLabel = "4, 8, 13",
            verses = listOf(
                Verse(
                    id = "cor1_13_4",
                    passageId = "cor1_13",
                    number = 4,
                    originalText = "Ἡ ἀγάπη μακροθυμεῖ, χρηστεύεται ἡ ἀγάπη, οὐ ζηλοῖ, οὐ περπερεύεται, οὐ φυσιοῦται.",
                    transliteration = "Hē agapē makrothymei, chrēsteuetai hē agapē, ou zēloi, ou perpereuetai, ou physioutai.",
                    ptBrText = "O amor é paciente, o amor é bondoso; não inveja, não se vangloria, não se orgulha.",
                    studyNote = "Em grego, todos os atributos do amor são VERBOS, não adjetivos! O amor ágape é definido pelo que ele FAZ ativamente. 'Makrothymei' une 'longo' + 'ânimo': demora a irar-se.",
                    words = listOf(
                        gw("Ἡ ἀγάπη", "Hē agapē", "o amor", "G26", "Art. + Subst. fem. nom.", "Amor sacrificial e intencional vindo de Deus."),
                        gw("μακροθυμεῖ", "makrothymei", "é paciente / longânimo", "G3114", "Verbo pres. ativo 3ps", "Literalmente 'tem fôlego longo' diante das ofensas."),
                        gw("χρηστεύεται", "chrēsteuetai", "age com bondade", "G5541", "Verbo pres. médio 3ps", "Demonstra gentileza prática e útil."),
                        gw("οὐ ζηλοῖ", "ou zēloi", "não inveja", "G2206", "Neg. + Verbo pres. ativo", "Alegra-se com o bem do próximo."),
                        gw("οὐ φυσιοῦται", "ou physioutai", "não se ensoberbece", "G5448", "Neg. + Verbo pres. pass.", "Literalmente 'não se infla como fole'.")
                    )
                ),
                Verse(
                    id = "cor1_13_8",
                    passageId = "cor1_13",
                    number = 8,
                    originalText = "Ἡ ἀγάπη οὐδέποτε πίπτει.",
                    transliteration = "Hē agapē oudepote piptei.",
                    ptBrText = "O amor jamais acaba.",
                    studyNote = "O verbo 'piptei' (πίπτει) significa literalmente 'cair por terra' ou 'falhar'. Enquanto dons passageiros cessam, o amor ágape permanece de pé pela eternidade.",
                    words = listOf(
                        gw("Ἡ ἀγάπη", "Hē agapē", "o amor", "G26", "Subst. fem. nom.", "A virtude eterna suprema."),
                        gw("οὐδέποτε", "oudepote", "jamais / nunca", "G3763", "Advérbio de negação", "Em momento algum."),
                        gw("πίπτει", "piptei", "falha / cai", "G4098", "Verbo pres. ativo 3ps", "Não perde valor nem desmorona.")
                    )
                ),
                Verse(
                    id = "cor1_13_13",
                    passageId = "cor1_13",
                    number = 13,
                    originalText = "νυνὶ δὲ μένει πίστις, ἐλπίς, ἀγάπη, τὰ τρία ταῦτα· μείζων δὲ τούτων ἡ ἀγάπη.",
                    transliteration = "Nyni de menei pistis, elpis, agapē, ta tria tauta; meizōn de toutōn hē agapē.",
                    ptBrText = "Agora, pois, permanecem a fé, a esperança e o amor, estes três; mas o maior destes é o amor.",
                    studyNote = "O verbo 'menei' (μένει, permanece) está no singular, abraçando a tríade inseparável — fé ('pistis'), esperança ('elpis') e amor ('agapē').",
                    words = listOf(
                        gw("μένει", "menei", "permanece", "G3306", "Verbo pres. ativo 3ps", "Continua firme mesmo quando tudo muda."),
                        gw("πίστις", "pistis", "fé", "G4102", "Subst. fem. nom.", "Confiança leal em Deus."),
                        gw("ἐλπίς", "elpis", "esperança", "G1680", "Subst. fem. nom.", "Expectativa segura da promessa futura."),
                        gw("ἀγάπη", "agapē", "amor", "G26", "Subst. fem. nom.", "A maior de todas, pois define a própria natureza de Deus."),
                        gw("μείζων", "meizōn", "o maior", "G3187", "Adj. comparativo nom.", "Supremacia eterna sobre as demais.")
                    )
                )
            )
        ),
        Passage(
            id = "eph_2",
            testament = Testament.NEW,
            bookNamePt = "Efésios",
            bookNameOriginal = "Πρὸς Ἐφεσίους",
            bookTranslit = "Pros Ephesious",
            chapter = 2,
            title = "Salvos pela Graça",
            subtitle = "Obra-prima de Deus em Cristo Jesus",
            verseRangeLabel = "8–10",
            verses = listOf(
                Verse(
                    id = "eph_2_8",
                    passageId = "eph_2",
                    number = 8,
                    originalText = "Τῇ γὰρ χάριτί ἐστε σεσῳσμένοι διὰ πίστεως· καὶ τοῦτο οὐκ ἐξ ὑμῶν, θεοῦ τὸ δῶρον.",
                    transliteration = "Tē gar chariti este sesōsmenoi dia pisteōs; kai touto ouk ex hymōn, theou to dōron.",
                    ptBrText = "Porque pela graça sois salvos, mediante a fé; e isso não vem de vós, é dom de Deus.",
                    studyNote = "'Este sesōsmenoi' é um particípio perfeito perifrástico: 'fostes salvos no passado e permaneceis nesse estado de salvação hoje'.",
                    words = listOf(
                        gw("χάριτί", "chariti", "pela graça", "G5485", "Subst. fem. dat.", "Favor completamente imerecido de Deus."),
                        gw("σεσῳσμένοι", "sesōsmenoi", "salvos", "G4982", "Part. perf. pass. nom. pl.", "Salvação realizada e segura."),
                        gw("πίστεως", "pisteōs", "fé", "G4102", "Subst. fem. gen.", "Instrumento que recebe a dádiva gratuita."),
                        gw("τὸ δῶρον", "to dōron", "o dom / presente", "G1435", "Art. + Subst. neutro nom.", "Presente gratuito sem mérito humano.")
                    )
                ),
                Verse(
                    id = "eph_2_10",
                    passageId = "eph_2",
                    number = 10,
                    originalText = "αὐτοῦ γάρ ἐσμεν ποίημα, κτισθέντες ἐν Χριστῷ Ἰησοῦ ἐπὶ ἔργοις ἀγαθοῖς.",
                    transliteration = "Autou gar esmen poiēma, ktisthentes en Christō Iēsou epi ergois agathois.",
                    ptBrText = "Pois somos feitura dele, criados em Cristo Jesus para boas obras.",
                    studyNote = "'Poiēma' (ποίημα) é a raiz da palavra 'poema'! Somos a obra de arte intencional de Deus, recriados em Cristo para frutificar em boas obras.",
                    words = listOf(
                        gw("ποίημα", "poiēma", "obra-prima / feitura", "G4161", "Subst. neutro nom.", "Literalmente 'algo cuidadosamente criado' — raiz de poema."),
                        gw("κτισθέντες", "ktisthentes", "criados", "G2936", "Part. aoristo pass.", "Nova criação realizada por Deus em Cristo."),
                        gw("ἔργοις ἀγαθοῖς", "ergois agathois", "boas obras", "G2041", "Subst. + Adj. dat. pl.", "O fruto natural da graça, não o preço dela.")
                    )
                )
            )
        ),
        Passage(
            id = "phi_4",
            testament = Testament.NEW,
            bookNamePt = "Filipenses",
            bookNameOriginal = "Πρὸς Φιλιππησίους",
            bookTranslit = "Pros Philippēsious",
            chapter = 4,
            title = "Paz que Excede o Entendimento",
            subtitle = "Serenidade em oração e força em Cristo",
            verseRangeLabel = "7, 13",
            verses = listOf(
                Verse(
                    id = "phi_4_7",
                    passageId = "phi_4",
                    number = 7,
                    originalText = "καὶ ἡ εἰρήνη τοῦ θεοῦ ἡ ὑπερέχουσα πάντα νοῦν φρουρήσει τὰς καρδίας ὑμῶν.",
                    transliteration = "Kai hē eirēnē tou theou hē hyperechousa panta noun phrourēsei tas kardias hymōn.",
                    ptBrText = "E a paz de Deus, que excede todo o entendimento, guardará o vosso coração.",
                    studyNote = "'Phrourēsei' (φρουρήσει) é um termo militar: a paz de Deus monta guarda como uma sentinela fiel às portas do coração e da mente.",
                    words = listOf(
                        gw("εἰρήνη", "eirēnē", "paz", "G1515", "Subst. fem. nom.", "Equivalente grego ao שָׁלוֹם (shalom) hebraico."),
                        gw("ὑπερέχουσα", "hyperechousa", "que excede", "G5242", "Part. pres. ativo nom.", "Ultrapassa o alcance da ansiedade e da razão humana."),
                        gw("νοῦν", "noun", "entendimento / mente", "G3563", "Subst. masc. acus.", "Capacidade intelectual humana."),
                        gw("φρουρήσει", "phrourēsei", "guardará / protegerá", "G5432", "Verbo fut. ativo 3ps", "Vigiar como guarnição militar."),
                        gw("καρδίας", "kardias", "corações", "G2588", "Subst. fem. acus. pl.", "O interior emocional e espiritual.")
                    )
                ),
                Verse(
                    id = "phi_4_13",
                    passageId = "phi_4",
                    number = 13,
                    originalText = "πάντα ἰσχύω ἐν τῷ ἐνδυναμοῦντί με.",
                    transliteration = "Panta ischyō en tō endynamounti me.",
                    ptBrText = "Tudo posso naquele que me fortalece.",
                    studyNote = "No contexto (vv.11–12), Paulo fala sobre contentamento tanto na escassez quanto na fartura. 'Endynamounti' expressa o poder contínuo de Cristo derramado de dentro para fora.",
                    words = listOf(
                        gw("πάντα", "panta", "todas as coisas", "G3956", "Adj. neutro acus. pl.", "Enfrentar qualquer circunstância com contentamento."),
                        gw("ἰσχύω", "ischyō", "tenho força / posso", "G2480", "Verbo pres. ativo 1ps", "Capacidade e vigor sustentados."),
                        gw("ἐνδυναμοῦντί", "endynamounti", "que me fortalece", "G1743", "Part. pres. ativo dat.", "Raiz δύναμις (dynamis): infundir força continuamente.")
                    )
                )
            )
        ),
        Passage(
            id = "heb_11",
            testament = Testament.NEW,
            bookNamePt = "Hebreus",
            bookNameOriginal = "Πρὸς Ἑβραίους",
            bookTranslit = "Pros Hebraious",
            chapter = 11,
            title = "A Natureza da Fé",
            subtitle = "Firme fundamento e convicção do invisível",
            verseRangeLabel = "1",
            verses = listOf(
                Verse(
                    id = "heb_11_1",
                    passageId = "heb_11",
                    number = 1,
                    originalText = "Ἔστιν δὲ πίστις ἐλπιζομένων ὑπόστασις, πραγμάτων ἔλεγχος οὐ βλεπομένων.",
                    transliteration = "Estin de pistis elpizomenōn hypostasis, pragmatōn elenchos ou blepomenōn.",
                    ptBrText = "Ora, a fé é o firme fundamento das coisas que se esperam e a prova das coisas que não se veem.",
                    studyNote = "'Hypostasis' (ὑπόστασις) era usado em papiros antigos como 'escritura / título de propriedade' que garante algo real já assegurado, mesmo antes de ser visto.",
                    words = listOf(
                        gw("πίστις", "pistis", "fé", "G4102", "Subst. fem. nom.", "Confiança perseverante na fidelidade de Deus."),
                        gw("ἐλπιζομένων", "elpizomenōn", "das coisas esperadas", "G1679", "Part. pres. pass. gen. pl.", "Promessas futuras de Deus."),
                        gw("ὑπόστασις", "hypostasis", "firme fundamento / garantia", "G5287", "Subst. fem. nom.", "Substância sólida, garantia legal."),
                        gw("ἔλεγχος", "elenchos", "prova / convicção", "G1650", "Subst. masc. nom.", "Evidência interior convincente."),
                        gw("οὐ βλεπομένων", "ou blepomenōn", "não vistas", "G991", "Neg. + Part. pres. pass.", "Realidades espirituais ainda invisíveis.")
                    )
                )
            )
        ),
        Passage(
            id = "rev_21",
            testament = Testament.NEW,
            bookNamePt = "Apocalipse",
            bookNameOriginal = "Ἀποκάλυψις Ἰωάννου",
            bookTranslit = "Apokalypsis Iōannou",
            chapter = 21,
            title = "Novo Céu e Nova Terra",
            subtitle = "Eis que faço novas todas as coisas",
            verseRangeLabel = "4–5",
            verses = listOf(
                Verse(
                    id = "rev_21_4",
                    passageId = "rev_21",
                    number = 4,
                    originalText = "καὶ ἐξαλείψει πᾶν δάκρυον ἐκ τῶν ὀφθαλμῶν αὐτῶν, καὶ ὁ θάνατος οὐκ ἔσται ἔτι.",
                    transliteration = "Kai exaleipsei pan dakryon ek tōn ophthalmōn autōn, kai ho thanatos ouk estai eti.",
                    ptBrText = "E enxugará dos olhos deles toda lágrima; e não haverá mais morte.",
                    studyNote = "'Exaleipsei' (ἐξαλείψει) expressa o gesto terno de apagar por completo — como limpar cada lágrima de um rosto querido com a própria mão de Deus.",
                    words = listOf(
                        gw("ἐξαλείψει", "exaleipsei", "enxugará / apagará", "G1813", "Verbo fut. ativo 3ps", "Remover completamente todo vestígio de dor."),
                        gw("πᾶν δάκρυον", "pan dakryon", "toda lágrima", "G1144", "Adj. + Subst. neutro acus.", "Cada tristeza humana acolhida e encerrada."),
                        gw("ὀφθαλμῶν", "ophthalmōn", "dos olhos", "G3788", "Subst. masc. gen. pl.", "Intimidade pessoal na consolação."),
                        gw("θάνατος", "thanatos", "a morte", "G2288", "Subst. masc. nom.", "O último inimigo definitivamente derrotado."),
                        gw("οὐκ ἔσται ἔτι", "ouk estai eti", "não existirá mais", "G2089", "Neg. + Fut. + Advérbio", "Ausência eterna de luto e separação.")
                    )
                ),
                Verse(
                    id = "rev_21_5",
                    passageId = "rev_21",
                    number = 5,
                    originalText = "Ἰδοὺ καινὰ ποιῶ πάντα.",
                    transliteration = "Idou kaina poiō panta.",
                    ptBrText = "Eis que faço novas todas as coisas.",
                    studyNote = "O grego distingue 'neos' (novo no tempo) de 'kainos' (καινός — renovado em qualidade e natureza). Deus não descarta Sua criação; Ele a redime e renova gloriosamente!",
                    words = listOf(
                        gw("Ἰδοὺ", "Idou", "eis que", "G2400", "Interjeição demonstrativa", "Atenção ao anúncio soberano do trono."),
                        gw("καινὰ", "kaina", "novas (renovadas)", "G2537", "Adj. neutro acus. pl.", "Novidade de qualidade eterna e incorruptível."),
                        gw("ποιῶ", "poiō", "faço", "G4160", "Verbo pres. ativo 1ps", "Ação divina viva e já iniciada."),
                        gw("πάντα", "panta", "todas as coisas", "G3956", "Adj. neutro acus. pl.", "A restauração cósmica integral.")
                    )
                )
            )
        )
    )
}
