package com.example.data.corpus

import com.example.data.model.Testament

enum class CulturalSphere(val label: String, val shortLabel: String) {
    JEWISH_OT("Cultura Judaica (AT)", "Judaica"),
    JEWISH_NT("Judaica (2º Templo)", "Judaica"),
    GREEK_NT("Grega (Helenística)", "Grega"),
    ROMAN_NT("Romana (Imperial)", "Romana")
}

data class CulturalReferenceLink(
    val label: String,
    val bookOrder: Int,
    val chapter: Int
)

data class CulturalTopic(
    val id: String,
    val testament: Testament,
    val sphere: CulturalSphere,
    val category: String,
    val title: String,
    val originalTerm: String,
    val pronunciationPt: String,
    val eraLabel: String,
    val summary: String,
    val details: String,
    val customsHighlights: List<String>,
    val references: List<CulturalReferenceLink>
)

object CulturalContextData {

    val otCategories: List<String> = listOf(
        "Todas",
        "Aliança e Lei",
        "Culto e Festas",
        "Família e Cotidiano",
        "Justiça e Sociedade",
        "Reinado e Profecia"
    )

    val oldTestamentTopics: List<CulturalTopic> = listOf(
        CulturalTopic(
            id = "ot_berit",
            testament = Testament.OLD,
            sphere = CulturalSphere.JEWISH_OT,
            category = "Aliança e Lei",
            title = "Aliança (Berit) e Circuncisão",
            originalTerm = "בְּרִית · בְּרִית מִילָה",
            pronunciationPt = "be-RIT · be-RIT mi-LA",
            eraLabel = "Patriarcas ao Pós-Exílio",
            summary = "Pacto solene de fidelidade entre Deus e Israel, selado por juramento, sangue e o sinal da circuncisão ao oitavo dia.",
            details = "No Antigo Oriente Próximo, uma aliança não era um mero contrato comercial, mas um vínculo de parentesco e lealdade perpétua. A expressão hebraica 'karat berit' significa literalmente 'cortar uma aliança', referindo-se ao rito de dividir animais ao meio (Gn 15), indicando que a quebra do pacto acarretava juízo solene. No Sinai, a estrutura do Deuteronômio segue o formato dos tratados de suserania (preâmbulo, prólogo histórico, estipulações, testemunhas, bênçãos e maldições). A circuncisão ao 8º dia marcava o pertencimento do menino à comunidade da aliança.",
            customsHighlights = listOf(
                "Passar entre animais partidos selava juramentos solenes (Gn 15:9-18).",
                "A circuncisão (brit milah) era realizada no 8º dia de vida (Gn 17:12).",
                "Refeição comunitária da aliança confirmava paz e comunhão (Êx 24:11).",
                "Memoriais de pedras e cânticos serviam como testemunhas históricas (Js 24:27)."
            ),
            references = listOf(
                CulturalReferenceLink("Gênesis 15", 1, 15),
                CulturalReferenceLink("Gênesis 17", 1, 17),
                CulturalReferenceLink("Êxodo 24", 2, 24)
            )
        ),
        CulturalTopic(
            id = "ot_tabernacle",
            testament = Testament.OLD,
            sphere = CulturalSphere.JEWISH_OT,
            category = "Culto e Festas",
            title = "Tabernáculo, Templo e Sistema Sacrificial",
            originalTerm = "מִשְׁכָּן · קָרְבָּן",
            pronunciationPt = "mish-KAN · kor-BAN",
            eraLabel = "Êxodo, Monarquia e 1º Templo",
            summary = "A tenda da habitação de Deus no centro do acampamento e os cinco sacrifícios prescritos para comunhão, gratidão e expiação.",
            details = "O Tabernáculo (Mishkan, 'morada') e depois o Templo de Salomão organizavam o espaço sagrado em graus crescentes de santidade: Átrio Exterior (altar de bronze e pia), Lugar Santo (menorá, mesa dos pães da proposição e altar de incenso) e Santo dos Santos (Arca da Aliança com o propiciatório). O termo 'korban' vem da raiz 'aproximar-se'. Os sacrifícios tinham propósitos distintos: holocausto ('olah', consagração total), oferta de cereais ('minchah', tributo de gratidão), oferta pacífica ('shelamim', refeição de comunhão), oferta pelo pecado ('chattat') e oferta pela culpa ('asham', exigindo restituição acrescida de um quinto).",
            customsHighlights = listOf(
                "Imposição das mãos (semikhah) sobre a cabeça do animal expressava identificação do ofertante (Lv 1:4).",
                "Apenas o Sumo Sacerdote entrava no Santo dos Santos, uma vez ao ano, no Yom Kippur (Lv 16).",
                "O sangue simbolizava a vida entregue em expiação e era estritamente proibido para consumo (Lv 17:11).",
                "Na oferta pacífica, o ofertante e sua família comiam juntos na presença do Senhor (Lv 7:15)."
            ),
            references = listOf(
                CulturalReferenceLink("Êxodo 25", 2, 25),
                CulturalReferenceLink("Levítico 1", 3, 1),
                CulturalReferenceLink("Levítico 16", 3, 16)
            )
        ),
        CulturalTopic(
            id = "ot_feasts",
            testament = Testament.OLD,
            sphere = CulturalSphere.JEWISH_OT,
            category = "Culto e Festas",
            title = "As Sete Festas do Senhor (Mo'adim)",
            originalTerm = "מוֹעֲדִים",
            pronunciationPt = "mo-a-DIM",
            eraLabel = "Calendário Sagrado de Israel",
            summary = "Ciclo anual de convocações sagradas ligadas às colheitas agrícolas e à memória redentora de Israel.",
            details = "As festas bíblicas ('mo'adim', encontros marcados) estruturavam o ano religioso e agrícola em dois grandes ciclos: Primavera (Nisã–Sivã) e Outono (Tishri). Três delas eram festas de peregrinação ('shalosh regalim'), quando os homens subiam a Jerusalém cantando os Salmos dos Degraus (Sl 120–134): Pães Asmos/Páscoa, Semanas (Shavuot/Pentecostes) e Tabernáculos (Sukkot). Cada festa ensinava uma faceta da história redentora: libertação do Egito, sustento no deserto, entrega da Torá, arrependimento nacional e habitação de Deus com seu povo.",
            customsHighlights = listOf(
                "Páscoa (Pesach) e Pães Asmos: cordeiro sem defeito, ervas amargas e remoção do fermento (Êx 12).",
                "Primícias e Shavuot (Pentecostes): celebração da colheita da cevada e do trigo, 50 dias depois (Lv 23).",
                "Trombetas (Yom Teruah) e Dia da Expiação (Yom Kippur): toque do shofar, jejum e purificação anual.",
                "Tabernáculos (Sukkot): habitar 7 dias em tendas de ramos lembrando a peregrinação no deserto."
            ),
            references = listOf(
                CulturalReferenceLink("Êxodo 12", 2, 12),
                CulturalReferenceLink("Levítico 23", 3, 23),
                CulturalReferenceLink("Deuteronômio 16", 5, 16)
            )
        ),
        CulturalTopic(
            id = "ot_shabbat_jubilee",
            testament = Testament.OLD,
            sphere = CulturalSphere.JEWISH_OT,
            category = "Culto e Festas",
            title = "Shabat, Ano Sabático (Shemitá) e Jubileu",
            originalTerm = "שַׁבָּת · שְׁמִטָּה · יוֹבֵל",
            pronunciationPt = "sha-BAT · she-mi-TA · io-VEL",
            eraLabel = "Torá e Economia Teocrática",
            summary = "Ritmo sagrado de descanso semanal e justiça social periódica que impedia a miséria perpétua e a concentração definitiva de terras.",
            details = "O Shabat (do pôr do sol de sexta-feira ao pôr do sol de sábado) era o sinal distintivo da criação e da libertação da escravidão egípcia: senhores, servos, estrangeiros e até animais descansavam. O mesmo princípio se expandia para a terra no 7º ano (Shemitá), quando os campos repousavam e dívidas entre israelitas eram perdoadas. No 50º ano (Jubileu, anunciado pelo toque do chifre de carneiro, yovel), escravos hebreus eram libertados e terras vendidas por necessidade retornavam à família original, lembrando que a terra pertencia a Deus.",
            customsHighlights = listOf(
                "O dia bíblico judaico começa ao pôr do sol ('houve tarde e manhã', Gn 1:5).",
                "Nenhuma colheita comercial no 7º ano; o que brotava espontaneamente ficava aos pobres (Êx 23:11).",
                "No Jubileu, cada clã retomava sua herança tribal, preservando a dignidade familiar (Lv 25:10)."
            ),
            references = listOf(
                CulturalReferenceLink("Êxodo 20", 2, 20),
                CulturalReferenceLink("Levítico 25", 3, 25),
                CulturalReferenceLink("Deuteronômio 15", 5, 15)
            )
        ),
        CulturalTopic(
            id = "ot_family_marriage",
            testament = Testament.OLD,
            sphere = CulturalSphere.JEWISH_OT,
            category = "Família e Cotidiano",
            title = "Família Patriarcal, Casamento e Resgatador (Goel)",
            originalTerm = "בֵּית אָב · גֹּאֵל",
            pronunciationPt = "beit AV · go-EL",
            eraLabel = "Patriarcas e Período dos Juízes",
            summary = "A casa paterna como unidade social, o noivado vinculativo, o casamento por levirato e o papel do parente resgatador.",
            details = "A identidade em Israel era comunitária: tribo ('shevet'), clã ('mishpachah') e casa paterna ('beit av'). O casamento era negociado entre famílias com o 'mohar' (presente/dote entregue à família da noiva como proteção econômica). O noivado ('erusin') já tinha força legal de matrimônio. Quando um homem morria sem filhos, a lei do levirato (Dt 25:5-10) convocava o irmão ou parente próximo ('goel', resgatador) a desposar a viúva para preservar o nome e a herança da família — costume central no livro de Rute. A entrega da sandália selava a transferência de direito de resgate.",
            customsHighlights = listOf(
                "O filho primogênito recebia porção dobrada para sustentar os pais idosos e liderar o clã (Dt 21:17).",
                "O 'goel' resgatava parentes da escravidão por dívidas e protegia a propriedade familiar (Rt 4).",
                "Festas de casamento duravam sete dias com cânticos, cortejo com lâmpadas e bênçãos (Gn 29:27).",
                "O luto envolvia rasgar vestes, vestir pano de saco, colocar cinzas na cabeça e sete dias de lamentação."
            ),
            references = listOf(
                CulturalReferenceLink("Rute 4", 8, 4),
                CulturalReferenceLink("Deuteronômio 25", 5, 25),
                CulturalReferenceLink("Gênesis 24", 1, 24)
            )
        ),
        CulturalTopic(
            id = "ot_hospitality_kashrut",
            testament = Testament.OLD,
            sphere = CulturalSphere.JEWISH_OT,
            category = "Família e Cotidiano",
            title = "Hospitalidade, Mesa, Pureza e Alimentação (Kashrut)",
            originalTerm = "כַּשְׁרוּת · טָהוֹר",
            pronunciationPt = "kash-RUT · ta-HOR",
            eraLabel = "Vida Cotidiana em Israel",
            summary = "Acolhida sagrada ao viajante, leis dietéticas de distinção e solidariedade prática com pobres, viúvas e estrangeiros.",
            details = "No mundo semiárido do Antigo Oriente, negar abrigo a um viajante podia significar sua morte; por isso, a hospitalidade era dever moral sagrado (Gn 18). Receber alguém incluía lavar-lhe os pés, oferecer água, pão fresco e proteção absoluta sob o teto. As leis de pureza ('tahor'/'tame') e alimentação (Lv 11) não eram meras regras de higiene, mas pedagogia diária de santidade ('separação'): animais terrestres deviam ter casco fendido e ruminar; peixes deviam ter escamas e barbatanas. A solidariedade era garantida pela lei da respiga: não se colhiam os cantos do campo nem se recolhiam espigas caídas.",
            customsHighlights = listOf(
                "Comer pão e sal juntos estabelecia pacto de amizade e proteção mútua ('aliança de sal', Nm 18:19).",
                "Pureza ritual ('tahor') distinguia aptidão para o santuário — impureza ritual nem sempre era pecado moral.",
                "Os cantos da lavoura e as sobras da colheita pertenciam por direito ao pobre, à viúva e ao estrangeiro (Lv 19:9-10)."
            ),
            references = listOf(
                CulturalReferenceLink("Gênesis 18", 1, 18),
                CulturalReferenceLink("Levítico 11", 3, 11),
                CulturalReferenceLink("Levítico 19", 3, 19)
            )
        ),
        CulturalTopic(
            id = "ot_city_gates",
            testament = Testament.OLD,
            sphere = CulturalSphere.JEWISH_OT,
            category = "Justiça e Sociedade",
            title = "Portas da Cidade, Anciãos e Cidades de Refúgio",
            originalTerm = "שַׁעַר הָעִיר · זְקֵנִים",
            pronunciationPt = "SHA-ar ha-IR · ze-ke-NIM",
            eraLabel = "Israel Antigo (Juízes e Reis)",
            summary = "A porta fortificada era o centro cívico, judicial e comercial da cidade israelita, presidido pelos anciãos.",
            details = "As cidades muradas de Israel possuíam portas com câmaras internas e bancos de pedra. Ali se sentavam os anciãos ('zekenim') para julgar causas civis e criminais, lavrar contratos de terras (como Boaz em Rute 4) e receber notícias. A justiça israelita exigia pelo menos duas ou três testemunhas (Dt 19:15) e punia o falso testemunho com a mesma pena pretendida contra o acusado. Para evitar ciclos de vingança de sangue em homicídios acidentais, seis Cidades de Refúgio foram designadas estrategicamente em ambos os lados do Jordão.",
            customsHighlights = listOf(
                "Estar 'assentado às portas' significava exercer liderança e autoridade cívica respeitada (Pv 31:23).",
                "A 'lei de talião' (olho por olho) limitava a punição à proporcionalidade, proibindo vingança excessiva (Êx 21:24).",
                "Balanças e pesos justos eram exigência religiosa diante de Deus no comércio à porta (Dt 25:13-16)."
            ),
            references = listOf(
                CulturalReferenceLink("Deuteronômio 19", 5, 19),
                CulturalReferenceLink("Josué 20", 6, 20),
                CulturalReferenceLink("Provérbios 31", 20, 31)
            )
        ),
        CulturalTopic(
            id = "ot_garments_symbols",
            testament = Testament.OLD,
            sphere = CulturalSphere.JEWISH_OT,
            category = "Família e Cotidiano",
            title = "Vestes, Tzitzit, Mezuzah e Símbolos da Torá",
            originalTerm = "צִיצִית · מְזוּזָה · תְּפִלִּין",
            pronunciationPt = "tsi-TSIT · me-zu-ZA · te-fi-LIN",
            eraLabel = "Êxodo ao Retorno do Exílio",
            summary = "Sinais visíveis nas vestes e nos umbrais das casas para lembrar continuamente os mandamentos no cotidiano.",
            details = "O vestuário comum incluía uma túnica interna ('ketonet'), cinto ('ezor'), manto externo ('simlah', que também servia de cobertor à noite e não podia ser retido como penhor após o pôr do sol — Êx 22:26) e sandálias de couro. Nas quatro pontas do manto, os israelitas prendiam franjas ('tzitzit') com um cordão azul-púrpura ('tekhelet', Nm 15:38) para recordar a Torá. Nos umbrais das portas fixava-se a 'mezuzah' com o Shemá (Dt 6:4-9), e posteriormente desenvolveram-se os 'tefillin' (filactérios) usados na testa e no braço durante a oração.",
            customsHighlights = listOf(
                "A borda do manto representava a autoridade e identidade da pessoa (1Sm 24:4; Rt 3:9).",
                "Azeite perfumado era usado na unção de reis, sacerdotes, profetas e na hospitalidade festiva (Sl 23:5).",
                "O Shemá (Dt 6:4) era recitado diariamente ao levantar e ao deitar, transmitido de pais para filhos."
            ),
            references = listOf(
                CulturalReferenceLink("Deuteronômio 6", 5, 6),
                CulturalReferenceLink("Números 15", 4, 15),
                CulturalReferenceLink("Êxodo 22", 2, 22)
            )
        ),
        CulturalTopic(
            id = "ot_agriculture_calendar",
            testament = Testament.OLD,
            sphere = CulturalSphere.JEWISH_OT,
            category = "Família e Cotidiano",
            title = "Agricultura, Chuvas, Pastoreio e Medidas",
            originalTerm = "יוֹרֶה וּמַלְקוֹשׁ · שֶׁקֶל",
            pronunciationPt = "io-RE u-mal-KOSH · SHE-kel",
            eraLabel = "Terra de Canaã",
            summary = "A dependência total das chuvas sazonais, o pastoreio nas colinas da Judeia e o sistema de medidas bíblicas.",
            details = "Diferente do Egito (irrigado pelo Nilo), Israel dependia diretamente das chuvas do céu (Dt 11:10-12): as 'chuvas temporãs' (outubro–novembro, que amoleciam o solo para o arado) e as 'chuvas serôdias' (março–abril, que amadureciam os grãos). O calendário agrícola regia o ritmo da vida: cevada, trigo, figos, uvas (vindima no lagar) e azeitonas (prensa de azeite). O pastor conhecia cada ovelha pelo nome, usava vara ('shevet', para defesa) e cajado ('mish'enet', para guiar). Antes das moedas cunhadas (período persa), a prata era pesada em siclos (~11,4 g).",
            customsHighlights = listOf(
                "Eiras ficavam no alto das colinas para o vento separar a palha do trigo ao entardecer (Sl 1:4).",
                "Cisternas escavadas na rocha armazenavam água da chuva; fontes de 'água viva' (corrente) eram tesouros.",
                "Principais medidas: côvado (~45 cm), ômer (~2,2 litros), efa (~22 litros) e talento (~34 kg)."
            ),
            references = listOf(
                CulturalReferenceLink("Deuteronômio 11", 5, 11),
                CulturalReferenceLink("Salmos 23", 19, 23),
                CulturalReferenceLink("Isaías 5", 23, 5)
            )
        ),
        CulturalTopic(
            id = "ot_kings_prophets",
            testament = Testament.OLD,
            sphere = CulturalSphere.JEWISH_OT,
            category = "Reinado e Profecia",
            title = "Monarquia Davídica, Sacerdócio e Profetismo",
            originalTerm = "מֶלֶךְ · כֹּהֵן · נָבִיא",
            pronunciationPt = "ME-lekh · ko-HEN · na-VI",
            eraLabel = "Monarquia Unida, Dividida e Exílio",
            summary = "A separação singular de poderes em Israel: o rei submetido à Lei, o sacerdote no culto e o profeta como porta-voz da aliança.",
            details = "Ao contrário dos reis divinizados do Egito e da Babilônia, o rei de Israel era um 'irmão' submetido à Torá: devia copiar para si o livro da Lei e lê-lo todos os dias (Dt 17:18-20). O profeta ('navi') atuava como fiscal espiritual da aliança, confrontando tanto a idolatria quanto a opressão social, frequentemente usando ações simbólicas (como o cinto de Jeremias ou o jugo no pescoço). O exílio babilônico (586 a.C.) transformou profundamente a vida judaica: sem o Templo, fortaleceu-se o estudo das Escrituras, a oração voltada para Jerusalém (Dn 6:10) e a preservação da identidade judaica na Diáspora.",
            customsHighlights = listOf(
                "A unção com chifre de azeite conferia legitimidade divina ao rei ('Mashiach', ungido — 1Sm 16:13).",
                "Sacerdotes consultavam o Urim e Tumim no peitoral do sumo sacerdote para decisões nacionais (Êx 28:30).",
                "O retorno do exílio sob Esdras e Neemias inaugurou a leitura pública explicada da Torá (Ne 8:8)."
            ),
            references = listOf(
                CulturalReferenceLink("Deuteronômio 17", 5, 17),
                CulturalReferenceLink("1 Samuel 16", 9, 16),
                CulturalReferenceLink("Neemias 8", 16, 8)
            )
        )
    )

    val newTestamentTopics: List<CulturalTopic> = listOf(
        // ==================== CULTURA JUDAICA (2º TEMPLO) ====================
        CulturalTopic(
            id = "nt_jewish_synagogue",
            testament = Testament.NEW,
            sphere = CulturalSphere.JEWISH_NT,
            category = "Judaica (2º Templo)",
            title = "Sinagoga, Rabinos e Ensino em Parábolas",
            originalTerm = "συναγωγή · בֵּית כְּנֶסֶת",
            pronunciationPt = "si-na-gô-GUÊ · beit ke-NE-set",
            eraLabel = "Judaísmo do 1º Século",
            summary = "Centro comunitário de oração, estudo da Torá e instrução rabínica presente em toda a Galileia, Judeia e Diáspora.",
            details = "A sinagoga ('casa de reunião') era o coração da vida judaica local fora do Templo. Aos sábados, o culto seguia uma liturgia bem definida: recitação do Shemá, orações ('Amidah'), leitura da Torá ('parashah'), leitura dos Profetas ('haftarah') e exposição ('derashah'), muitas vezes confiada a um mestre visitante — exatamente como Jesus fez em Nazaré (Lc 4:16-21) e Paulo nas viagens missionárias (At 13:15). Os rabinos ensinavam sentados, cercados por discípulos ('talmidim') que memorizavam seus ensinos e imitavam seu modo de viver ('halakhah'). O uso de parábolas ('meshalim') era um método clássico de ensino rabínico.",
            customsHighlights = listOf(
                "Dez homens adultos ('minyan') bastavam para constituir uma assembleia de sinagoga.",
                "O 'chazzan' (assistente) guardava e entregava os rolos sagrados na arca da sinagoga (Lc 4:20).",
                "Na Galileia falava-se aramaico no dia a dia, hebraico nas Escrituras e grego no comércio."
            ),
            references = listOf(
                CulturalReferenceLink("Lucas 4", 42, 4),
                CulturalReferenceLink("Atos 13", 44, 13),
                CulturalReferenceLink("Mateus 23", 40, 23)
            )
        ),
        CulturalTopic(
            id = "nt_jewish_groups",
            testament = Testament.NEW,
            sphere = CulturalSphere.JEWISH_NT,
            category = "Judaica (2º Templo)",
            title = "Fariseus, Saduceus, Essênios, Zelotes e Sinédrio",
            originalTerm = "Φαρισαῖοι · Συνέδριον",
            pronunciationPt = "fa-ri-ZAI-oi · si-NE-dri-on",
            eraLabel = "Judeia sob Domínio Romano",
            summary = "Os principais movimentos religiosos e políticos do judaísmo do 1º século e a suprema corte de Jerusalém.",
            details = "O judaísmo do tempo de Jesus era plural e vibrante. Os Fariseus ('separados') valorizavam a Torá escrita e a tradição oral dos anciãos, criam na ressurreição e nos anjos, e eram muito populares nas sinagogas (com escolas como Hillel e Shammai). Os Saduceus formavam a aristocracia sacerdotal ligada ao Templo, aceitavam apenas o Pentateuco como autoridade suprema e negavam a ressurreição. Os Essênios (ligados a Qumran e aos Manuscritos do Mar Morto) viviam em comunidades de pureza rígida aguardando o fim dos tempos. Os Zelotes defendiam resistência armada contra Roma. O Sinédrio (71 membros, presidido pelo Sumo Sacerdote) julgava questões religiosas e civis judaicas sob supervisão do governador romano.",
            customsHighlights = listOf(
                "Escribas ('soferim' / 'grammateis') eram os juristas e copistas especializados na interpretação da Lei.",
                "Paulo se identificou como fariseu instruído aos pés de Gamaliel, neto de Hillel (At 22:3; 23:6).",
                "O Sinédrio não tinha autonomia romana para executar penas capitais sem aval do procurador (Jo 18:31)."
            ),
            references = listOf(
                CulturalReferenceLink("Atos 23", 44, 23),
                CulturalReferenceLink("Marcos 12", 41, 12),
                CulturalReferenceLink("João 11", 43, 11)
            )
        ),
        CulturalTopic(
            id = "nt_jewish_wedding_purity",
            testament = Testament.NEW,
            sphere = CulturalSphere.JEWISH_NT,
            category = "Judaica (2º Templo)",
            title = "Casamento Judaico, Pureza Ritual e Mikveh",
            originalTerm = "מִקְוֶה · κηδεία",
            pronunciationPt = "mik-VE · pureza ritual",
            eraLabel = "Galileia e Judeia (Séc. I)",
            summary = "O noivado em duas etapas, os tanques de imersão ritual (mikva'ot) e as talhas de pedra nos lares judaicos.",
            details = "O casamento judaico do século I ocorria em duas fases separadas por cerca de um ano: o desposório ('kiddushin/erusin', já legalmente vinculativo, exigindo carta de divórcio para desfazê-lo — Mt 1:19) e a celebração ('nissuin'), quando o noivo vinha buscar a noiva em procissão noturna com lâmpadas (Mt 25:1-13) após preparar um lugar na casa do pai (Jo 14:2). Na vida religiosa, tanques escavados de água corrente ('mikva'ot') serviam para imersões de purificação, contexto direto do batismo de João e do Pentecostes. Talhas de pedra (como em Caná, Jo 2:6) eram usadas porque a pedra, segundo a halakhah, não contraía impureza ritual.",
            customsHighlights = listOf(
                "As seis talhas de pedra em Caná (Jo 2:6) eram reservadas às abluções judaicas antes das refeições.",
                "Os vasos de barro impuros precisavam ser quebrados; os de pedra permaneciam ritualmente puros.",
                "O sepultamento ocorria no mesmo dia, em túmulos escavados na rocha; após um ano os ossos iam para um ossuário."
            ),
            references = listOf(
                CulturalReferenceLink("Mateus 1", 40, 1),
                CulturalReferenceLink("Mateus 25", 40, 25),
                CulturalReferenceLink("João 2", 43, 2)
            )
        ),
        CulturalTopic(
            id = "nt_jewish_temple_passover",
            testament = Testament.NEW,
            sphere = CulturalSphere.JEWISH_NT,
            category = "Judaica (2º Templo)",
            title = "Templo de Herodes, Peregrinações e Ceia Pascal",
            originalTerm = "ἱερόν · פֶּסַח",
            pronunciationPt = "hi-e-RON · PE-sakh",
            eraLabel = "Jerusalém (Séc. I até 70 d.C.)",
            summary = "O grandioso complexo do Segundo Templo, os pátios concêntricos, o imposto do templo e a liturgia da Páscoa.",
            details = "Reconstruído por Herodes, o Grande, o Templo era o centro da identidade judaica mundial. Possuía pátios sucessivos: Pátio dos Gentios (onde ficavam cambistas que trocavam moedas romanas com efígies pelo meio-siclo tírio exigido como imposto do Templo), um muro baixo ('soreg', aludido em Ef 2:14) com avisos proibindo gentios de avançar, Pátio das Mulheres, Pátio de Israel e Pátio dos Sacerdotes. Na Páscoa, centenas de milhares de peregrinos enchiam Jerusalém; à noite celebrava-se a refeição pascal reclinada com quatro cálices de vinho, pão ázimo, ervas amargas e o canto dos Salmos do Hallel (Sl 113–118; Mt 26:30).",
            customsHighlights = listOf(
                "Jesus purificou o Pátio dos Gentios, defendendo que o espaço destinado às nações fosse 'casa de oração' (Mc 11:17).",
                "Na Festa dos Tabernáculos ocorriam a cerimônia da água de Siloé e as grandes tochas no Pátio das Mulheres (Jo 7–8).",
                "A destruição do Templo por Tito em 70 d.C. marcou uma virada histórica definitiva para o judaísmo e o cristianismo."
            ),
            references = listOf(
                CulturalReferenceLink("Marcos 11", 41, 11),
                CulturalReferenceLink("João 7", 43, 7),
                CulturalReferenceLink("Efésios 2", 49, 2)
            )
        ),

        // ==================== CULTURA GREGA (HELENÍSTICA) ====================
        CulturalTopic(
            id = "nt_greek_polis_games",
            testament = Testament.NEW,
            sphere = CulturalSphere.GREEK_NT,
            category = "Grega (Helenística)",
            title = "A Polis, Ágora, Teatro e Jogos Atléticos",
            originalTerm = "πόλις · ἀγορά · στέφανος",
            pronunciationPt = "PO-lis · a-go-RA · STE-fa-nos",
            eraLabel = "Mundo Helenístico do Mediterrâneo",
            summary = "A vida urbana nas cidades gregas — praça pública, ginásio, teatro cívico e jogos esportivos que moldam as metáforas do NT.",
            details = "Desde as conquistas de Alexandre, o Grande, a cidade grega ('polis') tornou-se o modelo urbano do Oriente Mediterrâneo (Antioquia, Éfeso, Corinto, Tessalônica, Filipos). O centro era a Ágora (mercado, debates filosóficos e assembleias), cercada por pórticos ('stoai'), ginásio e teatro (como o de Éfeso para 24 mil pessoas em At 19). Os Jogos Ístmicos, celebrados bienalmente perto de Corinto, inspiraram diretamente Paulo em 1Co 9:24-27: atletas treinavam sob disciplina rigorosa ('enkrateia') por dez meses buscando um 'stephanos' — coroa de folhas de aipo ou pinheiro que murchava rapidamente.",
            customsHighlights = listOf(
                "O termo 'ecclesia' (igreja) designava originalmente a assembleia cívica de cidadãos convocados na polis (At 19:39).",
                "O 'bema' era a tribuna elevada de pedra na ágora onde magistrados julgavam causas (At 18:12; 2Co 5:10).",
                "Os jogos incluíam corridas no 'stadion' (~185 m) e pugilato com faixas de couro, citados em 1Co 9 e Hb 12:1."
            ),
            references = listOf(
                CulturalReferenceLink("1 Coríntios 9", 46, 9),
                CulturalReferenceLink("Atos 19", 44, 19),
                CulturalReferenceLink("Hebreus 12", 58, 12)
            )
        ),
        CulturalTopic(
            id = "nt_greek_philosophy",
            testament = Testament.NEW,
            sphere = CulturalSphere.GREEK_NT,
            category = "Grega (Helenística)",
            title = "Filosofia Grega: Estoicos, Epicureus e o Logos",
            originalTerm = "Λόγος · Στωϊκοί · Ἐπικούρειοι",
            pronunciationPt = "LO-gos · stô-i-KOI · e-pi-KU-rei-oi",
            eraLabel = "Atenas, Éfeso e Mundo Greco-Romano",
            summary = "Correntes filosóficas influentes no século I e como os autores do NT dialogam com seus conceitos usando vocabulário preciso.",
            details = "No século I, a filosofia funcionava como guia prático de vida. Os Estoicos criam que o universo era governado por uma razão divina imanente chamada 'Logos' e buscavam a autossuficiência ('autarkeia') e o domínio das paixões. Os Epicureus ensinavam que os deuses não interferiam no mundo, não havia vida após a morte e o bem supremo era a tranquilidade livre de dor ('ataraxia'). Em Atos 17, no Areópago de Atenas, Paulo cita poetas estoicos (Arato e Epimênides) para anunciar o Deus pessoal e a ressurreição — que provocou zombaria justamente por contrariar o dualismo grego que desprezava o corpo físico. No Prólogo de João, 'Logos' une o conceito grego de razão ordenadora à Palavra criadora hebraica ('Davar').",
            customsHighlights = listOf(
                "Paulo ressignifica o ideal estoico de 'autarkeia' (contentamento) em Fp 4:11-13, enraizando-o em Cristo.",
                "Retórica grega (exórdio, proposição, provas e peroração) estrutura cartas como Gálatas, Romanos e Hebreus.",
                "O 'Logos' em João 1:14 ('fez-se carne') chocava filósofos helenistas que viam a matéria como inferior."
            ),
            references = listOf(
                CulturalReferenceLink("Atos 17", 44, 17),
                CulturalReferenceLink("João 1", 43, 1),
                CulturalReferenceLink("Filipenses 4", 50, 4)
            )
        ),
        CulturalTopic(
            id = "nt_greek_koine_paideia",
            testament = Testament.NEW,
            sphere = CulturalSphere.GREEK_NT,
            category = "Grega (Helenística)",
            title = "Grego Koinê, Educação (Paideia) e Cartas Antigas",
            originalTerm = "Κοινή · παιδαγωγός · ἐπιστολή",
            pronunciationPt = "koi-NÊ · pai-da-gô-GOS · e-pis-to-LÊ",
            eraLabel = "Império Greco-Romano",
            summary = "A língua franca do Mediterrâneo, a tradução da Septuaginta, o papel do pedagogo e a arte epistolar antiga.",
            details = "O Grego Koinê ('comum') unificou culturalmente o Mediterrâneo oriental, permitindo que o Evangelho circulasse rapidamente de Jerusalém a Roma. Os judeus da Diáspora já liam as Escrituras em grego na Septuaginta (LXX), frequentemente citada pelos autores do NT. Na educação helenística ('paideia'), o 'paidagogos' (Gl 3:24) não era o professor, mas um servo de confiança que acompanhava o menino à escola, disciplinava sua conduta e o protegia até atingir a maioridade. As cartas eram escritas em papiro com cálamo e tinta por um escrevente ('amanuensis', como Tércio em Rm 16:22) e concluídas com a saudação de próprio punho do autor para autenticar o documento.",
            customsHighlights = listOf(
                "Uma carta grega padrão abria com remetente, destinatário e saudação ('chairein'), que Paulo transforma em 'graça e paz'.",
                "Não havia correio público para cidadãos comuns; cartas viajavam pelas mãos de portadores confiáveis (como Febe em Rm 16:1).",
                "Leitura na antiguidade era quase sempre feita em voz alta diante da comunidade (1Tm 4:13; Ap 1:3)."
            ),
            references = listOf(
                CulturalReferenceLink("Gálatas 3", 48, 3),
                CulturalReferenceLink("Romanos 16", 45, 16),
                CulturalReferenceLink("1 Coríntios 16", 46, 16)
            )
        ),
        CulturalTopic(
            id = "nt_greek_temples_banquets",
            testament = Testament.NEW,
            sphere = CulturalSphere.GREEK_NT,
            category = "Grega (Helenística)",
            title = "Templos Pagãos, Banquetes (Symposion) e Triclinium",
            originalTerm = "εἰδωλόθυτα · τρικλίνιον",
            pronunciationPt = "ei-dô-LO-ti-ta · tri-KLI-ni-on",
            eraLabel = "Corinto, Éfeso e Ásia Menor",
            summary = "O papel social dos templos helenísticos, o mercado de carnes sacrificadas e a etiqueta dos banquetes reclinados.",
            details = "Nas cidades gregas, religião, economia e vida social eram inseparáveis. Grandes templos como o de Ártemis em Éfeso (uma das sete maravilhas do mundo antigo) funcionavam também como bancos, centros de guildas artesanais (os ourives de At 19) e salões de banquetes. Grande parte da carne vendida no açougue público ('makellon', 1Co 10:25) passava antes por sacrifícios a divindades pagãs, gerando debates delicados entre cristãos judeus e gentios. Em banquetes formais, os convidados reclinavam-se sobre o cotovelo esquerdo em divãs dispostos em forma de 'U' ('triclinium'), com os pés estendidos para trás — o que explica como a mulher ungiu os pés de Jesus por trás (Lc 7:38) e como João se reclinou próximo ao peito de Jesus (Jo 13:23).",
            customsHighlights = listOf(
                "A posição no 'triclinium' definia a honra social de cada convidado (Lc 14:7-11).",
                "Guildas profissionais celebravam reuniões em templos pagãos, gerando dilemas éticos às igrejas da Ásia (Ap 2).",
                "A Ceia do Senhor em Corinto sofreu distorções de classe típicas dos banquetes greco-romanos (1Co 11:17-22)."
            ),
            references = listOf(
                CulturalReferenceLink("1 Coríntios 8", 46, 8),
                CulturalReferenceLink("1 Coríntios 11", 46, 11),
                CulturalReferenceLink("Lucas 7", 42, 7)
            )
        ),

        // ==================== CULTURA ROMANA (IMPERIAL) ====================
        CulturalTopic(
            id = "nt_roman_citizenship_law",
            testament = Testament.NEW,
            sphere = CulturalSphere.ROMAN_NT,
            category = "Romana (Imperial)",
            title = "Cidadania Romana, Direito e Adoção (Huiothesia)",
            originalTerm = "Civis Romanus · υἱοθεσία",
            pronunciationPt = "TSI-vis ro-MA-nus · hi-o-te-ZI-a",
            eraLabel = "Império Romano (Séc. I)",
            summary = "Privilégios jurídicos da cidadania, julgamento perante magistrados e a adoção romana como metáfora da filiação espiritual.",
            details = "Menos de 10% dos habitantes do Império possuíam cidadania romana. O cidadão ('civis Romanus') gozava de garantias preciosas: não podia ser açoitado sem julgamento (At 16:37; 22:25), não podia ser crucificado e tinha o direito de apelar diretamente ao tribunal de César em Roma (At 25:11). No direito familiar romano, o pai exercia a 'patria potestas' (autoridade legal suprema). Quando um romano adotava um filho ('huiothesia', usado por Paulo em Rm 8:15 e Gl 4:5), todas as dívidas anteriores do adotado eram legalmente extintas e ele recebia imediatamente nome, status e direito pleno de herdeiro — muitas vezes até como adulto escolhido para suceder o pai.",
            customsHighlights = listOf(
                "Filipos era uma 'colônia romana' (At 16:12), razão pela qual Paulo lembra aos filipenses que nossa 'cidadania' (politeuma) está nos céus (Fp 3:20).",
                "Paulo era cidadão de nascimento (At 22:28), enquanto o tribuno Cláudio Lísias comprara sua cidadania por alto preço.",
                "Na adoção romana, sete testemunhas atestavam o ato, garantindo direitos hereditários irrevogáveis."
            ),
            references = listOf(
                CulturalReferenceLink("Atos 22", 44, 22),
                CulturalReferenceLink("Romanos 8", 45, 8),
                CulturalReferenceLink("Filipenses 3", 50, 3)
            )
        ),
        CulturalTopic(
            id = "nt_roman_military_pax",
            testament = Testament.NEW,
            sphere = CulturalSphere.ROMAN_NT,
            category = "Romana (Imperial)",
            title = "Pax Romana, Estradas, Legiões e Armadura",
            originalTerm = "Pax Romana · πανοπλία · θρίαμβος",
            pronunciationPt = "paks ro-MA-na · pa-no-PLI-a · TRI-am-bos",
            eraLabel = "Império Romano (Augusto a Nero)",
            summary = "A rede viária que facilitou as missões, a disciplina das legiões, a segunda milha e o cortejo do triunfo romano.",
            details = "A 'Pax Romana' (paz imposta pelas armas romanas) manteve mares livres de piratas e conectou províncias por mais de 80 mil km de estradas pavimentadas (como a Via Egnácia e a Via Ápia). Uma legião contava cerca de 6.000 soldados divididos em centúrias comandadas por centuriões (figuras frequentemente elogiadas nos Evangelhos e em Atos). A lei militar da 'angaria' permitia que um soldado romano requisitasse um civil para carregar sua bagagem por uma milha romana (~1,48 km) — contexto exato do ensino de Jesus sobre caminhar a segunda milha (Mt 5:41). Em Efésios 6, preso junto a guardas pretorianos, Paulo descreve peça por peça a 'panoplia' do legionário: cinto, couraça, sandálias cravejadas ('caligae'), escudo retangular ('scutum'), elmo e espada curta ('gladius').",
            customsHighlights = listOf(
                "O 'triunfo romano' era o desfile de vitória do general com cativos e incenso queimado pelas ruas — imagem usada em 2Co 2:14 e Cl 2:15.",
                "O escudo romano ('scutum') era revestido de couro umedecido para apagar dardos incendiários (Ef 6:16).",
                "Em Marcos 5:9, o nome 'Legião' evocava imediatamente a força de ocupação militar romana."
            ),
            references = listOf(
                CulturalReferenceLink("Mateus 5", 40, 5),
                CulturalReferenceLink("Efésios 6", 49, 6),
                CulturalReferenceLink("2 Coríntios 2", 47, 2)
            )
        ),
        CulturalTopic(
            id = "nt_roman_taxes_slavery",
            testament = Testament.NEW,
            sphere = CulturalSphere.ROMAN_NT,
            category = "Romana (Imperial)",
            title = "Impostos, Publicanos, Escravidão e Patronato",
            originalTerm = "δηνάριον · δοῦλος · οἶκος",
            pronunciationPt = "dê-NA-ri-on · DU-los · OI-kos",
            eraLabel = "Economia e Sociedade Imperial",
            summary = "O sistema tributário romano, a estrutura doméstica (oikos), a escravidão antiga e os laços de patronato.",
            details = "Roma cobrava impostos diretos sobre a terra ('tributum soli') e por cabeça ('tributum capitis', pago em denário de prata — salário de um dia de trabalho, Mt 22:19), além de pedágios indiretos arrendados a contratantes chamados publicanos ('telones', como Mateus e Zaqueu). Como lucravam cobrando excedentes e colaboravam com o ocupante estrangeiro, eram vistos pelos judeus como traidores e impuros. Nas cidades romanas, até um terço da população era composta por escravos ('douloi') integrados à casa ampliada ('oikos'), atuando desde trabalhos pesados até medicina, contabilidade e administração. A sociedade funcionava por redes de patronato: patronos ricos concediam favores ('charis/beneficium') a clientes em troca de honra pública e lealdade.",
            customsHighlights = listOf(
                "A carta a Filemom transforma a relação senhor-escravo (Onésimo) chamando-o de 'irmão amado' em Cristo (Fm 16).",
                "As igrejas do NT reuniam-se em casas ('oikos') de patronos e patronas como Lídia, Priscila e Áquila, e Ninfa.",
                "Códigos domésticos (Ef 5–6; Cl 3–4) subvertiam a hierarquia romana exigindo amor sacrificial e justiça mútua."
            ),
            references = listOf(
                CulturalReferenceLink("Mateus 22", 40, 22),
                CulturalReferenceLink("Lucas 19", 42, 19),
                CulturalReferenceLink("Filemom 1", 57, 1)
            )
        ),
        CulturalTopic(
            id = "nt_roman_imperial_cult",
            testament = Testament.NEW,
            sphere = CulturalSphere.ROMAN_NT,
            category = "Romana (Imperial)",
            title = "Culto Imperial, Kyrios, Euangelion e Crucificação",
            originalTerm = "Κύριος · Εὐαγγέλιον · σταυρός",
            pronunciationPt = "KI-ri-os · eu-an-GUE-li-on · stau-ROS",
            eraLabel = "Império Romano (Ásia Menor e Roma)",
            summary = "Títulos políticos do imperador ressignificados pelos cristãos e o significado histórico da cruz sob Roma.",
            details = "Nas províncias orientais (especialmente na Ásia Menor de Apocalipse 2–3), o Culto Imperial venerava César como 'Filho de Deus', 'Senhor' ('Kyrios') e 'Salvador' ('Soter'). Inscrições antigas (como a de Priene, 9 a.C.) chamam o nascimento do imperador Augusto de 'euangelion' ('boas-novas') para o mundo. Quando os primeiros cristãos proclamavam 'Jesus é o Senhor' ('Kyrios Iesous', Rm 10:9; Fp 2:11), faziam uma confissão de profunda carga espiritual e também contracultural diante da exigência de queimar incenso à imagem do imperador. Já a crucificação ('stauros') era a pena capital mais humilhante de Roma, reservada a escravos e rebeldes políticos, com o 'titulus' (placa da acusação) fixado acima da cabeça e a vítima exposta à beira das estradas como advertência pública.",
            customsHighlights = listOf(
                "O termo 'parousia' (vinda/presença) descrevia a visita oficial de um rei ou imperador a uma cidade (1Ts 4:15-17).",
                "Em Apocalipse 2:13, Pérgamo é chamada 'onde está o trono de Satanás' — centro do grande altar de Zeus e do primeiro templo ao culto imperial na Ásia.",
                "Proclamar um Messias crucificado era 'escândalo para judeus e loucura para gregos' (1Co 1:23)."
            ),
            references = listOf(
                CulturalReferenceLink("Lucas 2", 42, 2),
                CulturalReferenceLink("1 Coríntios 1", 46, 1),
                CulturalReferenceLink("Apocalipse 2", 66, 2)
            )
        )
    )

    fun topicsFor(testament: Testament): List<CulturalTopic> =
        if (testament == Testament.OLD) oldTestamentTopics else newTestamentTopics
}
