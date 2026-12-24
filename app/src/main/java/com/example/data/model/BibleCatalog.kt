package com.example.data.model

data class BibleBook(
    val order: Int,
    val code: String,
    val namePt: String,
    val nameOriginal: String,
    val translit: String,
    val testament: Testament,
    val section: CanonSection,
    val chapterCount: Int
)

object BibleCatalog {
    const val TOTAL_BOOKS = 66
    const val TOTAL_CHAPTERS = 1189

    val books: List<BibleBook> = listOf(
        // Pentateuco (5)
        BibleBook(1, "GEN", "Gênesis", "בְּרֵאשִׁית", "Bereshit", Testament.OLD, CanonSection.PENTATEUCH, 50),
        BibleBook(2, "EXO", "Êxodo", "שְׁמוֹת", "Shemot", Testament.OLD, CanonSection.PENTATEUCH, 40),
        BibleBook(3, "LEV", "Levítico", "וַיִּקְרָא", "Vayiqra", Testament.OLD, CanonSection.PENTATEUCH, 27),
        BibleBook(4, "NUM", "Números", "בְּמִדְבַּר", "Bamidbar", Testament.OLD, CanonSection.PENTATEUCH, 36),
        BibleBook(5, "DEU", "Deuteronômio", "דְּבָרִים", "Devarim", Testament.OLD, CanonSection.PENTATEUCH, 34),

        // Livros Históricos (12)
        BibleBook(6, "JOS", "Josué", "יְהוֹשֻׁעַ", "Yehoshua", Testament.OLD, CanonSection.HISTORICAL_OT, 24),
        BibleBook(7, "JDG", "Juízes", "שׁוֹפְטִים", "Shoftim", Testament.OLD, CanonSection.HISTORICAL_OT, 21),
        BibleBook(8, "RUT", "Rute", "רוּת", "Rut", Testament.OLD, CanonSection.HISTORICAL_OT, 4),
        BibleBook(9, "1SA", "1 Samuel", "שְׁמוּאֵל א׳", "Shmuel Alef", Testament.OLD, CanonSection.HISTORICAL_OT, 31),
        BibleBook(10, "2SA", "2 Samuel", "שְׁמוּאֵל ב׳", "Shmuel Bet", Testament.OLD, CanonSection.HISTORICAL_OT, 24),
        BibleBook(11, "1KI", "1 Reis", "מְלָכִים א׳", "Melachim Alef", Testament.OLD, CanonSection.HISTORICAL_OT, 22),
        BibleBook(12, "2KI", "2 Reis", "מְלָכִים ב׳", "Melachim Bet", Testament.OLD, CanonSection.HISTORICAL_OT, 25),
        BibleBook(13, "1CH", "1 Crônicas", "דִּבְרֵי הַיָּמִים א׳", "Divrei Hayamim Alef", Testament.OLD, CanonSection.HISTORICAL_OT, 29),
        BibleBook(14, "2CH", "2 Crônicas", "דִּבְרֵי הַיָּמִים ב׳", "Divrei Hayamim Bet", Testament.OLD, CanonSection.HISTORICAL_OT, 36),
        BibleBook(15, "EZR", "Esdras", "עֶזְרָא", "Ezra", Testament.OLD, CanonSection.HISTORICAL_OT, 10),
        BibleBook(16, "NEH", "Neemias", "נְחֶמְיָה", "Nechemyah", Testament.OLD, CanonSection.HISTORICAL_OT, 13),
        BibleBook(17, "EST", "Ester", "אֶסְתֵּר", "Ester", Testament.OLD, CanonSection.HISTORICAL_OT, 10),

        // Poéticos e Sapienciais (5)
        BibleBook(18, "JOB", "Jó", "אִיּוֹב", "Iyov", Testament.OLD, CanonSection.POETRY, 42),
        BibleBook(19, "PSA", "Salmos", "תְּהִלִּים", "Tehillim", Testament.OLD, CanonSection.POETRY, 150),
        BibleBook(20, "PRO", "Provérbios", "מִשְׁלֵי", "Mishlei", Testament.OLD, CanonSection.POETRY, 31),
        BibleBook(21, "ECC", "Eclesiastes", "קֹהֶלֶת", "Qohelet", Testament.OLD, CanonSection.POETRY, 12),
        BibleBook(22, "SNG", "Cantares", "שִׁיר הַשִּׁירִים", "Shir Hashirim", Testament.OLD, CanonSection.POETRY, 8),

        // Profetas Maiores (5)
        BibleBook(23, "ISA", "Isaías", "יְשַׁעְיָהוּ", "Yeshayahu", Testament.OLD, CanonSection.MAJOR_PROPHETS, 66),
        BibleBook(24, "JER", "Jeremias", "יִרְמְיָהוּ", "Yirmeyahu", Testament.OLD, CanonSection.MAJOR_PROPHETS, 52),
        BibleBook(25, "LAM", "Lamentações", "אֵיכָה", "Eichah", Testament.OLD, CanonSection.MAJOR_PROPHETS, 5),
        BibleBook(26, "EZK", "Ezequiel", "יְחֶזְקֵאל", "Yechezkel", Testament.OLD, CanonSection.MAJOR_PROPHETS, 48),
        BibleBook(27, "DAN", "Daniel", "דָּנִיֵּאל", "Daniyel", Testament.OLD, CanonSection.MAJOR_PROPHETS, 12),

        // Profetas Menores (12)
        BibleBook(28, "HOS", "Oséias", "הוֹשֵׁעַ", "Hoshea", Testament.OLD, CanonSection.MINOR_PROPHETS, 14),
        BibleBook(29, "JOL", "Joel", "יוֹאֵל", "Yoel", Testament.OLD, CanonSection.MINOR_PROPHETS, 3),
        BibleBook(30, "AMO", "Amós", "עָמוֹס", "Amos", Testament.OLD, CanonSection.MINOR_PROPHETS, 9),
        BibleBook(31, "OBA", "Obadias", "עֹבַדְיָה", "Ovadyah", Testament.OLD, CanonSection.MINOR_PROPHETS, 1),
        BibleBook(32, "JON", "Jonas", "יוֹנָה", "Yonah", Testament.OLD, CanonSection.MINOR_PROPHETS, 4),
        BibleBook(33, "MIC", "Miquéias", "מִיכָה", "Michah", Testament.OLD, CanonSection.MINOR_PROPHETS, 7),
        BibleBook(34, "NAM", "Naum", "נַחוּם", "Nachum", Testament.OLD, CanonSection.MINOR_PROPHETS, 3),
        BibleBook(35, "HAB", "Habacuque", "חֲבַקּוּק", "Chavaquq", Testament.OLD, CanonSection.MINOR_PROPHETS, 3),
        BibleBook(36, "ZEP", "Sofonias", "צְפַנְיָה", "Tsefanyah", Testament.OLD, CanonSection.MINOR_PROPHETS, 3),
        BibleBook(37, "HAG", "Ageu", "חַגַּי", "Chagai", Testament.OLD, CanonSection.MINOR_PROPHETS, 2),
        BibleBook(38, "ZEC", "Zacarias", "זְכַרְיָה", "Zecharyah", Testament.OLD, CanonSection.MINOR_PROPHETS, 14),
        BibleBook(39, "MAL", "Malaquias", "מַלְאָכִי", "Mal'achi", Testament.OLD, CanonSection.MINOR_PROPHETS, 4),

        // Evangelhos (4)
        BibleBook(40, "MAT", "Mateus", "Κατὰ Ματθαῖον", "Kata Matthaion", Testament.NEW, CanonSection.GOSPELS, 28),
        BibleBook(41, "MRK", "Marcos", "Κατὰ Μᾶρκον", "Kata Markon", Testament.NEW, CanonSection.GOSPELS, 16),
        BibleBook(42, "LUK", "Lucas", "Κατὰ Λουκᾶν", "Kata Loukan", Testament.NEW, CanonSection.GOSPELS, 24),
        BibleBook(43, "JHN", "João", "Κατὰ Ἰωάννην", "Kata Iōannēn", Testament.NEW, CanonSection.GOSPELS, 21),

        // Atos (1)
        BibleBook(44, "ACT", "Atos", "Πράξεις Ἀποστόλων", "Praxeis Apostolōn", Testament.NEW, CanonSection.ACTS, 28),

        // Epístolas Paulinas (13)
        BibleBook(45, "ROM", "Romanos", "Πρὸς Ῥωμαίους", "Pros Rhōmaious", Testament.NEW, CanonSection.PAULINE_EPISTLES, 16),
        BibleBook(46, "1CO", "1 Coríntios", "Πρὸς Κορινθίους Αʹ", "Pros Korinthious A", Testament.NEW, CanonSection.PAULINE_EPISTLES, 16),
        BibleBook(47, "2CO", "2 Coríntios", "Πρὸς Κορινθίους Βʹ", "Pros Korinthious B", Testament.NEW, CanonSection.PAULINE_EPISTLES, 13),
        BibleBook(48, "GAL", "Gálatas", "Πρὸς Γαλάτας", "Pros Galatas", Testament.NEW, CanonSection.PAULINE_EPISTLES, 6),
        BibleBook(49, "EPH", "Efésios", "Πρὸς Ἐφεσίους", "Pros Ephesious", Testament.NEW, CanonSection.PAULINE_EPISTLES, 6),
        BibleBook(50, "PHP", "Filipenses", "Πρὸς Φιλιππησίους", "Pros Philippēsious", Testament.NEW, CanonSection.PAULINE_EPISTLES, 4),
        BibleBook(51, "COL", "Colossenses", "Πρὸς Κολοσσαεῖς", "Pros Kolossaeis", Testament.NEW, CanonSection.PAULINE_EPISTLES, 4),
        BibleBook(52, "1TH", "1 Tessalonicenses", "Πρὸς Θεσσαλονικεῖς Αʹ", "Pros Thessalonikeis A", Testament.NEW, CanonSection.PAULINE_EPISTLES, 5),
        BibleBook(53, "2TH", "2 Tessalonicenses", "Πρὸς Θεσσαλονικεῖς Βʹ", "Pros Thessalonikeis B", Testament.NEW, CanonSection.PAULINE_EPISTLES, 3),
        BibleBook(54, "1TI", "1 Timóteo", "Πρὸς Τιμόθεον Αʹ", "Pros Timotheon A", Testament.NEW, CanonSection.PAULINE_EPISTLES, 6),
        BibleBook(55, "2TI", "2 Timóteo", "Πρὸς Τιμόθεον Βʹ", "Pros Timotheon B", Testament.NEW, CanonSection.PAULINE_EPISTLES, 4),
        BibleBook(56, "TIT", "Tito", "Πρὸς Τίτον", "Pros Titon", Testament.NEW, CanonSection.PAULINE_EPISTLES, 3),
        BibleBook(57, "PHM", "Filemom", "Πρὸς Φιλήμονα", "Pros Philēmona", Testament.NEW, CanonSection.PAULINE_EPISTLES, 1),

        // Epístolas Gerais (8)
        BibleBook(58, "HEB", "Hebreus", "Πρὸς Ἑβραίους", "Pros Hebraious", Testament.NEW, CanonSection.GENERAL_EPISTLES, 13),
        BibleBook(59, "JAS", "Tiago", "Ἰακώβου", "Iakōbou", Testament.NEW, CanonSection.GENERAL_EPISTLES, 5),
        BibleBook(60, "1PE", "1 Pedro", "Πέτρου Αʹ", "Petrou A", Testament.NEW, CanonSection.GENERAL_EPISTLES, 5),
        BibleBook(61, "2PE", "2 Pedro", "Πέτρου Βʹ", "Petrou B", Testament.NEW, CanonSection.GENERAL_EPISTLES, 3),
        BibleBook(62, "1JN", "1 João", "Ἰωάννου Αʹ", "Iōannou A", Testament.NEW, CanonSection.GENERAL_EPISTLES, 5),
        BibleBook(63, "2JN", "2 João", "Ἰωάννου Βʹ", "Iōannou B", Testament.NEW, CanonSection.GENERAL_EPISTLES, 1),
        BibleBook(64, "3JN", "3 João", "Ἰωάννου Γʹ", "Iōannou G", Testament.NEW, CanonSection.GENERAL_EPISTLES, 1),
        BibleBook(65, "JUD", "Judas", "Ἰούδα", "Iouda", Testament.NEW, CanonSection.GENERAL_EPISTLES, 1),

        // Profético (1)
        BibleBook(66, "REV", "Apocalipse", "Ἀποκάλυψις Ἰωάννου", "Apokalypsis Iōannou", Testament.NEW, CanonSection.APOCALYPSE, 22)
    )

    private val byOrder: Map<Int, BibleBook> = books.associateBy { it.order }

    val otBooksCount: Int = books.count { it.testament == Testament.OLD }
    val ntBooksCount: Int = books.count { it.testament == Testament.NEW }
    val otChaptersCount: Int = books.filter { it.testament == Testament.OLD }.sumOf { it.chapterCount }
    val ntChaptersCount: Int = books.filter { it.testament == Testament.NEW }.sumOf { it.chapterCount }

    fun getBook(order: Int): BibleBook? = byOrder[order]

    fun chapterId(bookOrder: Int, chapter: Int): String = "ch_${bookOrder}_${chapter}"

    fun parseChapterId(id: String): Pair<Int, Int>? {
        if (!id.startsWith("ch_")) return null
        val parts = id.split("_")
        if (parts.size != 3) return null
        val b = parts[1].toIntOrNull() ?: return null
        val c = parts[2].toIntOrNull() ?: return null
        return if (byOrder.containsKey(b) && c in 1..(byOrder[b]?.chapterCount ?: 0)) b to c else null
    }

    fun adjacentChapter(bookOrder: Int, chapter: Int): Pair<Pair<Int, Int>?, Pair<Int, Int>?> {
        val book = byOrder[bookOrder] ?: return null to null
        val prev = when {
            chapter > 1 -> bookOrder to (chapter - 1)
            bookOrder > 1 -> {
                val prevBook = byOrder[bookOrder - 1]
                if (prevBook != null) prevBook.order to prevBook.chapterCount else null
            }
            else -> null
        }
        val next = when {
            chapter < book.chapterCount -> bookOrder to (chapter + 1)
            bookOrder < TOTAL_BOOKS -> (bookOrder + 1) to 1
            else -> null
        }
        return prev to next
    }
}
