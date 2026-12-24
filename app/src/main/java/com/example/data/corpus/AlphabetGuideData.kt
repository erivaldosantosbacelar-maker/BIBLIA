package com.example.data.corpus

import com.example.data.model.AlphabetEntry

object AlphabetGuideData {
    val hebrewAlphabet: List<AlphabetEntry> = listOf(
        AlphabetEntry("א", null, "Álef", "’ (muda)", "Consoante silenciosa; assume o som da vogal que a acompanha.", "אֱלֹהִים", "Elohim", "Deus", "Consoante"),
        AlphabetEntry("ב", null, "Bet / Vet", "b / v", "Com ponto (daguesh): 'b' de bola. Sem ponto: 'v' de vida.", "בְּרֵאשִׁית", "Bereshit", "No princípio", "Consoante"),
        AlphabetEntry("ג", null, "Guímel", "g", "Som de 'g' forte, como em 'gato'.", "גָּדוֹל", "gadol", "grande", "Consoante"),
        AlphabetEntry("ד", null, "Dálet", "d", "Som de 'd', como em 'dado'.", "דָּבָר", "davar", "palavra / coisa", "Consoante"),
        AlphabetEntry("ה", null, "He", "h", "Som suave e aspirado, como o 'h' do inglês 'house'.", "הָאָרֶץ", "ha'árets", "a terra", "Consoante"),
        AlphabetEntry("ו", null, "Vav", "v / o / u", "Como consoante: 'v'. Com niqqud: serve como vogal 'o' ou 'u'.", "וְאוֹר", "ve'or", "e luz", "Consoante"),
        AlphabetEntry("ז", null, "Záyin", "z", "Som de 'z', como em 'zebra'.", "זָכַר", "zachár", "lembrou-se", "Consoante"),
        AlphabetEntry("ח", null, "Chet", "ch", "Som gutural forte, como o 'r' carioca ou 'rr' em 'carro'.", "חֶסֶד", "chesed", "amor leal / misericórdia", "Consoante"),
        AlphabetEntry("ט", null, "Tet", "t", "Som de 't', como em 'tempo'.", "טוֹב", "tov", "bom", "Consoante"),
        AlphabetEntry("י", null, "Yod", "y / i", "Menor letra do hebraico; som de 'i' curto ou 'y'.", "יְהוָה", "YHWH", "O Senhor", "Consoante"),
        AlphabetEntry("כ", "ך", "Kaf / Chaf", "k / ch", "Com ponto: 'k' de casa. Sem ponto: 'ch' gutural (rr forte).", "כֹּל", "kol", "todo / tudo", "Consoante"),
        AlphabetEntry("ל", null, "Lámed", "l", "Som de 'l', como em 'luz'.", "לֵב", "lev", "coração", "Consoante"),
        AlphabetEntry("מ", "ם", "Mem", "m", "Som de 'm'. Forma final 'ם' usada no fim da palavra.", "מַיִם", "máyim", "águas", "Consoante"),
        AlphabetEntry("נ", "ן", "Nun", "n", "Som de 'n'. Forma final 'ן' usada no fim da palavra.", "נֶפֶשׁ", "néfesh", "alma / vida", "Consoante"),
        AlphabetEntry("ס", null, "Sámech", "s", "Som de 'ss' de 'passo'.", "סֵפֶר", "séfer", "livro / rolo", "Consoante"),
        AlphabetEntry("ע", null, "Áyin", "‘ (gutural)", "Gutural silenciosa no hebraico moderno; dá apoio à vogal.", "עוֹלָם", "olam", "eternidade", "Consoante"),
        AlphabetEntry("פ", "ף", "Pe / Fe", "p / f", "Com ponto: 'p'. Sem ponto: 'f'. Forma final 'ף'.", "פָּנִים", "panim", "face / presença", "Consoante"),
        AlphabetEntry("צ", "ץ", "Tsáde", "ts", "Som de 'ts', como em 'tsunami'. Forma final 'ץ'.", "צֶדֶק", "tsédeq", "justiça", "Consoante"),
        AlphabetEntry("ק", null, "Qof", "q / k", "Som de 'k' gutural ou forte, como em 'casa'.", "קָדוֹשׁ", "qadosh", "santo", "Consoante"),
        AlphabetEntry("ר", null, "Resh", "r", "Som vibrante ou gutural suave de 'r'.", "רוּחַ", "ruach", "Espírito / sopro", "Consoante"),
        AlphabetEntry("ש", null, "Shin / Sin", "sh / s", "Ponto à direita (שׁ): 'sh' de 'chave'. À esquerda (שׂ): 's'.", "שָׁלוֹם", "shalom", "paz / plenitude", "Consoante"),
        AlphabetEntry("ת", null, "Tav", "t", "Som de 't', como em 'terra'.", "תּוֹרָה", "Torah", "lei / instrução", "Consoante"),
        AlphabetEntry("אָ / אַ", null, "Qamats / Patach", "a", "Sinais vocálicos (niqqud) abaixo da consoante: som de 'a'.", "אָדָם", "adam", "homem / humanidade", "Vogal (Niqqud)"),
        AlphabetEntry("אֵ / אֶ", null, "Tsere / Segol", "e / é", "Dois ou três pontos abaixo da consoante: som de 'ê' ou 'é'.", "אֱמֶת", "emet", "verdade / fidelidade", "Vogal (Niqqud)"),
        AlphabetEntry("אִ / אִי", null, "Chiriq", "i", "Um ponto abaixo da consoante: som de 'i'.", "אִישׁ", "ish", "homem / varão", "Vogal (Niqqud)"),
        AlphabetEntry("אֹ / אוֹ", null, "Cholem", "o", "Ponto acima ou sobre o vav: som de 'o'.", "אוֹר", "or", "luz", "Vogal (Niqqud)"),
        AlphabetEntry("אֻ / אוּ", null, "Qubuts / Shuruq", "u", "Três pontos diagonais ou ponto no vav: som de 'u'.", "רוּחַ", "ruach", "sopro / espírito", "Vogal (Niqqud)")
    )

    val greekAlphabet: List<AlphabetEntry> = listOf(
        AlphabetEntry("Α", "α", "Alfa", "a", "Som de 'a', como em 'alma'.", "ἀγάπη", "agápē", "amor sacrificial", "Vogal"),
        AlphabetEntry("Β", "β", "Beta", "b", "Na pronúncia erasmiana/acadêmica: 'b'.", "βασιλεία", "basileia", "reino", "Consoante"),
        AlphabetEntry("Γ", "γ", "Gama", "g", "Som de 'g' forte; antes de γ, κ, χ, ξ soa como 'n' (ng).", "γνῶσις", "gnōsis", "conhecimento", "Consoante"),
        AlphabetEntry("Δ", "δ", "Delta", "d", "Som de 'd', como em 'Deus'.", "δόξα", "dóxa", "glória", "Consoante"),
        AlphabetEntry("Ε", "ε", "Épsilon", "e", "Som de 'e' breve, sempre aberto ou médio.", "εἰρήνη", "eirēnē", "paz", "Vogal"),
        AlphabetEntry("Ζ", "ζ", "Zeta", "z", "Som de 'z' ou 'dz'.", "ζωή", "zōē", "vida", "Consoante"),
        AlphabetEntry("Η", "η", "Eta", "ē", "Vogal longa; na transliteração acadêmica grafa-se 'ē' (som 'ê').", "ἡμέρα", "hēmera", "dia", "Vogal"),
        AlphabetEntry("Θ", "θ", "Teta", "th", "Som de 't' aspirado (ou 'th' inglês de 'thanks').", "Θεός", "Theos", "Deus", "Consoante"),
        AlphabetEntry("Ι", "ι", "Iota", "i", "Som de 'i', como em 'ideia'.", "Ἰησοῦς", "Iēsous", "Jesus", "Vogal"),
        AlphabetEntry("Κ", "κ", "Kapa", "k", "Som de 'k' / 'c' forte de 'casa'.", "κόσμος", "kosmos", "mundo / ordem", "Consoante"),
        AlphabetEntry("Λ", "λ", "Lambda", "l", "Som de 'l', como em 'luz'.", "λόγος", "logos", "palavra / razão", "Consoante"),
        AlphabetEntry("Μ", "μ", "Mi", "m", "Som de 'm', como em 'mestre'.", "μακάριος", "makarios", "bem-aventurado", "Consoante"),
        AlphabetEntry("Ν", "ν", "Ni", "n", "Som de 'n', como em 'novo'.", "νόμος", "nomos", "lei", "Consoante"),
        AlphabetEntry("Ξ", "ξ", "Xi", "x / ks", "Som de 'ks', como em 'táxi'.", "ξύλον", "xylon", "madeiro / árvore", "Consoante"),
        AlphabetEntry("Ο", "ο", "Ômicron", "o", "Vogal 'o' breve.", "ὁδός", "hodos", "caminho", "Vogal"),
        AlphabetEntry("Π", "π", "Pi", "p", "Som de 'p', como em 'paz'.", "πνεῦμα", "pneuma", "espírito / sopro", "Consoante"),
        AlphabetEntry("Ρ", "ρ", "Rô", "r / rh", "Som de 'r'. No início da palavra leva espírito áspero: 'rh'.", "ῥῆμα", "rhēma", "palavra falada", "Consoante"),
        AlphabetEntry("Σ", "σ / ς", "Sigma", "s", "Som de 's'. Forma 'ς' apenas no final da palavra.", "σωτηρία", "sōtēria", "salvação", "Consoante"),
        AlphabetEntry("Τ", "τ", "Tau", "t", "Som de 't', como em 'terra'.", "τίκτω", "tiktō", "gerar / dar à luz", "Consoante"),
        AlphabetEntry("Υ", "υ", "Ípsilon", "u / y", "Como 'u' francês ou 'i'; em ditongos como αυ/ευ soa 'u'.", "υἱός", "huios", "filho", "Vogal"),
        AlphabetEntry("Φ", "φ", "Fi", "ph / f", "Som de 'f', como em 'fé'.", "φῶς", "phōs", "luz", "Consoante"),
        AlphabetEntry("Χ", "χ", "Qui", "ch", "Som aspirado de 'k' ou 'rr' suave.", "χάρις", "charis", "graça / favor", "Consoante"),
        AlphabetEntry("Ψ", "ψ", "Psi", "ps", "Som de 'ps', como em 'salmo'.", "ψυχή", "psychē", "alma / vida", "Consoante"),
        AlphabetEntry("Ω", "ω", "Ômega", "ō", "Vogal 'o' longa; na transliteração acadêmica grafa-se 'ō'.", "ὥρα", "hōra", "hora / tempo", "Vogal"),
        AlphabetEntry("ἁ / ἀ", null, "Espíritos", "h / —", "Espírito áspero (ἁ) adiciona som de 'h' inicial; brando (ἀ) é mudo.", "ἁγιάζω", "hagiazō", "santificar", "Acento/Marca"),
        AlphabetEntry("αι / ει / ου", null, "Ditongos", "ai / ei / ou", "Combinam sons: αι ('ai'), ει ('ei'), ου ('u' longo).", "οὐρανός", "ouranos", "céu", "Ditongo")
    )
}
