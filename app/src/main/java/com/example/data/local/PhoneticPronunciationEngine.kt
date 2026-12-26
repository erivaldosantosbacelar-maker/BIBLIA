package com.example.data.local

import com.example.data.model.GreekPronunciationStyle
import com.example.data.model.HebrewPronunciationStyle
import com.example.data.model.Testament
import java.text.Normalizer

/**
 * Deterministic offline phonetic engine for Biblical Hebrew/Aramaic (WLCa) and
 * Koine Greek (Tischendorf 8th Ed.), generating PT-BR syllabic pronunciation guides
 * with stressed syllables highlighted in UPPERCASE (e.g., "be-re-SHIT ba-RÁ e-lo-HIM",
 * "en ar-KHÊ ên hô LÓ-gos").
 */
object PhoneticPronunciationEngine {
    private val anyTagRegex = Regex("<[^>]+>")

    fun pronounce(
        originalText: String,
        testament: Testament,
        hebrewStyle: HebrewPronunciationStyle = HebrewPronunciationStyle.SEPHARDIC_MODERN,
        greekStyle: GreekPronunciationStyle = GreekPronunciationStyle.ERASMIAN
    ): String {
        val clean = anyTagRegex.replace(originalText, "").replace(Regex("\\s+"), " ").trim()
        if (clean.isEmpty()) return ""
        return when (testament) {
            Testament.OLD -> pronounceHebrew(clean, hebrewStyle)
            Testament.NEW -> pronounceGreek(clean, greekStyle)
        }
    }

    /**
     * Converts hyphenated uppercase-stressed PT-BR phonetic notation (e.g. "be-re-SHIT ba-RÁ")
     * into natural lowercase Portuguese-accented words ("bereshít bará") so Android's
     * offline pt-BR TextToSpeech speaks fluid words instead of spelling out uppercase letters.
     */
    fun toOfflineTtsText(phoneticGuide: String): String {
        if (phoneticGuide.isBlank()) return ""
        return phoneticGuide.split(Regex("\\s+")).joinToString(" ") { token ->
            val parts = token.split("-")
            if (parts.size == 1) {
                parts[0].lowercase()
            } else {
                parts.joinToString("") { syllable ->
                    val letters = syllable.filter { it.isLetter() }
                    val isStressed = letters.isNotEmpty() && letters.all { it.isUpperCase() }
                    val lower = syllable.lowercase()
                    if (isStressed) addPortugueseStressAccent(lower) else lower
                }
            }
        }
            .replace("kh", "rr")
            .replace("ḥ", "rr")
            .replace("'", "")
            .replace("‘", "")
    }

    private fun addPortugueseStressAccent(syllable: String): String {
        if (syllable.any { it in "áéíóúâêôàãõ" }) return syllable
        val idx = syllable.indexOfFirst { it in "aeiou" }
        if (idx < 0) return syllable
        val accented = when (syllable[idx]) {
            'a' -> 'á'
            'e' -> 'é'
            'i' -> 'í'
            'o' -> 'ó'
            'u' -> 'ú'
            else -> syllable[idx]
        }
        return syllable.substring(0, idx) + accented + syllable.substring(idx + 1)
    }

    // -------------------------------------------------------------------------
    // HEBREW / ARAMAIC PHONETIC ENGINE
    // -------------------------------------------------------------------------

    private data class HebrewCluster(
        val consonant: Char,
        val hasDagesh: Boolean,
        val hasShin: Boolean,
        val hasSin: Boolean,
        val vowels: List<Char>,
        val hasCantillationAccent: Boolean
    )

    fun pronounceHebrew(input: String, style: HebrewPronunciationStyle): String {
        val tokens = input.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
        return tokens.joinToString(" ") { rawToken ->
            if (rawToken.contains('\u05BE')) {
                rawToken.split('\u05BE')
                    .filter { it.isNotBlank() }
                    .joinToString("-") { part ->
                        pronounceHebrewWord(part, style, isMaqafPrefix = true)
                    }
            } else {
                pronounceHebrewWord(rawToken, style, isMaqafPrefix = false)
            }
        }
    }

    private fun pronounceHebrewWord(
        rawWord: String,
        style: HebrewPronunciationStyle,
        isMaqafPrefix: Boolean
    ): String {
        // Strip sof pasuq and punctuation while keeping trailing punctuation
        val trailingPunct = buildString {
            for (c in rawWord) {
                if (c in ",.;:?!") append(c)
            }
        }
        val cleaned = rawWord.filter { it !in ",.;:?!\u05C3\u05C0" }
        if (cleaned.isEmpty()) return trailingPunct

        // Check Tetragrammaton (Qere perpetuum: Adonai / Elohim)
        val consonantsOnly = cleaned.filter { isHebrewConsonant(it) }
        val tetragrammaton = matchTetragrammaton(consonantsOnly, cleaned, style)
        if (tetragrammaton != null) {
            return tetragrammaton + trailingPunct
        }

        val clusters = parseHebrewClusters(cleaned)
        if (clusters.isEmpty()) return rawWord

        val syllables = mutableListOf<String>()
        val stressedFlags = mutableListOf<Boolean>()
        var currentSyl = StringBuilder()
        var currentHasVowel = false
        var currentStressed = false

        var i = 0
        while (i < clusters.size) {
            val c = clusters[i]
            val isLast = i == clusters.lastIndex
            val isFirst = i == 0

            // Shuruk (vav + dagesh, no vowel, not word-initial)
            if (c.consonant == 'ו' && c.hasDagesh && c.vowels.isEmpty() && !isFirst) {
                if (currentHasVowel) {
                    syllables.add(currentSyl.toString())
                    stressedFlags.add(currentStressed)
                    currentSyl = StringBuilder()
                    currentStressed = false
                }
                currentSyl.append("u")
                currentHasVowel = true
                if (c.hasCantillationAccent) currentStressed = true
                i++
                continue
            }

            // Holam male (vav + holam, not word-initial)
            if (c.consonant == 'ו' && c.vowels.contains('\u05B9') && !isFirst) {
                if (currentHasVowel) {
                    syllables.add(currentSyl.toString())
                    stressedFlags.add(currentStressed)
                    currentSyl = StringBuilder()
                    currentStressed = false
                }
                currentSyl.append(if (style == HebrewPronunciationStyle.TIBERIAN_CLASSICAL) "ô" else "o")
                currentHasVowel = true
                if (c.hasCantillationAccent) currentStressed = true
                i++
                continue
            }

            // Silent final He / Alef without vowel & dagesh
            if (isLast && (c.consonant == 'ה' || c.consonant == 'א') && c.vowels.isEmpty() && !c.hasDagesh) {
                i++
                continue
            }

            // Mater lectionis Yod after i / e vowel
            if (c.consonant == 'י' && c.vowels.isEmpty() && !c.hasDagesh && currentHasVowel) {
                val lastCh = currentSyl.lastOrNull()
                if (lastCh == 'i' || lastCh == 'e' || lastCh == 'ê' || lastCh == 'é') {
                    i++
                    continue
                }
            }

            // Furtive patach at end of word on ח / ע / הּ
            if (isLast && (c.consonant == 'ח' || c.consonant == 'ע' || (c.consonant == 'ה' && c.hasDagesh)) &&
                c.vowels.contains('\u05B7') && currentHasVowel
            ) {
                syllables.add(currentSyl.toString())
                stressedFlags.add(currentStressed)
                val guttural = mapHebrewConsonantPt(c.consonant, c.hasDagesh, c.hasShin, c.hasSin, style)
                syllables.add("a$guttural")
                stressedFlags.add(false)
                currentSyl = StringBuilder()
                currentHasVowel = false
                currentStressed = false
                i++
                continue
            }

            val consText = mapHebrewConsonantPt(c.consonant, c.hasDagesh, c.hasShin, c.hasSin, style)
            val realVowels = c.vowels.filter { it != '\u05B0' }
            val hasSheva = c.vowels.contains('\u05B0')

            // Decide if sheva is vocal (mobile) or silent (quiescent)
            val isVocalSheva = hasSheva && realVowels.isEmpty() && (
                isFirst ||
                    c.hasDagesh ||
                    (i > 0 && clusters[i - 1].vowels.contains('\u05B0'))
                )

            val vowelText = when {
                realVowels.isNotEmpty() -> mapHebrewVowelPt(realVowels.first(), style)
                isVocalSheva -> "e"
                else -> ""
            }

            if (vowelText.isNotEmpty()) {
                // Starts a new CV syllable if current syllable already has a vowel
                if (currentHasVowel) {
                    syllables.add(currentSyl.toString())
                    stressedFlags.add(currentStressed)
                    currentSyl = StringBuilder()
                    currentStressed = false
                }
                currentSyl.append(consText).append(vowelText)
                currentHasVowel = true
                if (c.hasCantillationAccent) currentStressed = true
            } else {
                // Coda consonant closing current syllable
                currentSyl.append(consText)
                if (c.hasCantillationAccent) currentStressed = true
            }
            i++
        }

        if (currentSyl.isNotEmpty()) {
            if (currentHasVowel || syllables.isEmpty()) {
                syllables.add(currentSyl.toString())
                stressedFlags.add(currentStressed)
            } else {
                val lastIdx = syllables.lastIndex
                syllables[lastIdx] = syllables[lastIdx] + currentSyl.toString()
            }
        }

        if (syllables.isEmpty()) return rawWord

        // Apply Hebrew stress: explicit cantillation accent if present, otherwise Milra (final syllable)
        val stressIdx = when {
            isMaqafPrefix && syllables.size == 1 -> -1
            syllables.size == 1 -> -1 // monosyllabic words don't need shouting caps unless desired
            else -> {
                val accentedIdx = stressedFlags.indexOfLast { it }
                if (accentedIdx >= 0) accentedIdx else syllables.lastIndex
            }
        }

        val formatted = syllables.mapIndexed { idx, syl ->
            val cleanSyl = syl
                .replace("aa", "a")
                .replace("ee", "e")
                .replace("ii", "i")
                .replace("oo", "o")
                .replace("uu", "u")
            if (idx == stressIdx) cleanSyl.uppercase() else cleanSyl
        }.filter { it.isNotEmpty() }.joinToString("-")

        return formatted + trailingPunct
    }

    private fun matchTetragrammaton(
        consonantsOnly: String,
        fullWord: String,
        style: HebrewPronunciationStyle
    ): String? {
        val isElohimPointing = fullWord.contains('\u05B4') && fullWord.contains('\u05B1')
        val core = if (isElohimPointing) "e-lo-HIM" else {
            if (style == HebrewPronunciationStyle.TIBERIAN_CLASSICAL) "a-dhô-NAI" else "a-do-NAI"
        }
        return when (consonantsOnly) {
            "יהוה" -> core
            "ויהוה" -> if (style == HebrewPronunciationStyle.TIBERIAN_CLASSICAL) "wa-$core" else "va-$core"
            "ביהוה" -> "ba-$core"
            "ליהוה" -> "la-$core"
            "מיהוה" -> "me-$core"
            "כיהוה" -> "ka-$core"
            else -> null
        }
    }

    private fun parseHebrewClusters(word: String): List<HebrewCluster> {
        val list = mutableListOf<HebrewCluster>()
        var i = 0
        val n = word.length
        while (i < n) {
            val ch = word[i]
            if (isHebrewConsonant(ch)) {
                var j = i + 1
                var dagesh = false
                var shin = false
                var sin = false
                var accent = false
                val vowels = mutableListOf<Char>()
                while (j < n && isHebrewMark(word[j])) {
                    val m = word[j]
                    when {
                        m == '\u05BC' -> dagesh = true
                        m == '\u05C1' -> shin = true
                        m == '\u05C2' -> sin = true
                        m in '\u0591'..'\u05AF' -> accent = true
                        m in listOf(
                            '\u05B0', '\u05B1', '\u05B2', '\u05B3', '\u05B4',
                            '\u05B5', '\u05B6', '\u05B7', '\u05B8', '\u05B9',
                            '\u05BA', '\u05BB', '\u05C7'
                        ) -> vowels.add(m)
                    }
                    j++
                }
                list.add(HebrewCluster(ch, dagesh, shin, sin, vowels, accent))
                i = j
            } else {
                i++
            }
        }
        return list
    }

    private fun isHebrewConsonant(c: Char): Boolean = c in '\u05D0'..'\u05EA'
    private fun isHebrewMark(c: Char): Boolean = c in '\u0591'..'\u05C7' && c != '\u05BE' && c != '\u05C3'

    private fun mapHebrewConsonantPt(
        c: Char,
        dagesh: Boolean,
        shin: Boolean,
        sin: Boolean,
        style: HebrewPronunciationStyle
    ): String {
        val tiberian = style == HebrewPronunciationStyle.TIBERIAN_CLASSICAL
        return when (c) {
            'א' -> ""
            'ב' -> if (dagesh) "b" else "v"
            'ג' -> if (tiberian && !dagesh) "gh" else "g"
            'ד' -> if (tiberian && !dagesh) "dh" else "d"
            'ה' -> "h"
            'ו' -> if (tiberian) "w" else "v"
            'ז' -> "z"
            'ח' -> if (tiberian) "ḥ" else "kh"
            'ט' -> "t"
            'י' -> "i"
            'כ', 'ך' -> if (dagesh) "k" else "kh"
            'ל' -> "l"
            'מ', 'ם' -> "m"
            'נ', 'ן' -> "n"
            'ס' -> "s"
            'ע' -> if (tiberian) "‘" else "'"
            'פ', 'ף' -> if (dagesh) "p" else "f"
            'צ', 'ץ' -> "ts"
            'ק' -> if (tiberian) "q" else "k"
            'ר' -> "r"
            'ש' -> if (sin && !shin) "s" else "sh"
            'ת' -> if (tiberian && !dagesh) "th" else "t"
            else -> ""
        }
    }

    private fun mapHebrewVowelPt(v: Char, style: HebrewPronunciationStyle): String {
        val tiberian = style == HebrewPronunciationStyle.TIBERIAN_CLASSICAL
        return when (v) {
            '\u05B0' -> "e"
            '\u05B1' -> "e"
            '\u05B2' -> "a"
            '\u05B3' -> "o"
            '\u05B4' -> "i"
            '\u05B5' -> if (tiberian) "ê" else "e"
            '\u05B6' -> if (tiberian) "é" else "e"
            '\u05B7' -> "a"
            '\u05B8' -> if (tiberian) "ó" else "a"
            '\u05C7' -> "o"
            '\u05B9', '\u05BA' -> if (tiberian) "ô" else "o"
            '\u05BB' -> "u"
            else -> ""
        }
    }

    // -------------------------------------------------------------------------
    // KOINE GREEK PHONETIC ENGINE
    // -------------------------------------------------------------------------

    private data class GreekCharInfo(
        val base: Char,
        val rough: Boolean,
        val accented: Boolean,
        val diaeresis: Boolean,
        val iotaSub: Boolean
    )

    fun pronounceGreek(input: String, style: GreekPronunciationStyle): String {
        val tokens = input.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
        return tokens.joinToString(" ") { rawToken ->
            pronounceGreekWord(rawToken, style)
        }
    }

    private fun pronounceGreekWord(rawWord: String, style: GreekPronunciationStyle): String {
        val leadingPunct = rawWord.takeWhile { !it.isLetter() }
        val trailingPunct = rawWord.takeLastWhile { !it.isLetter() }
        val core = rawWord.removePrefix(leadingPunct).removeSuffix(trailingPunct)
        if (core.isEmpty()) return rawWord

        val decomposed = Normalizer.normalize(core, Normalizer.Form.NFD)
        val chars = mutableListOf<GreekCharInfo>()
        var idx = 0
        while (idx < decomposed.length) {
            val c = decomposed[idx]
            if (Character.getType(c) == Character.NON_SPACING_MARK.toInt()) {
                idx++
                continue
            }
            var j = idx + 1
            var rough = false
            var accented = false
            var diaeresis = false
            var iotaSub = false
            while (j < decomposed.length && Character.getType(decomposed[j]) == Character.NON_SPACING_MARK.toInt()) {
                when (decomposed[j]) {
                    '\u0314' -> rough = true
                    '\u0301', '\u0300', '\u0342' -> accented = true
                    '\u0308' -> diaeresis = true
                    '\u0345' -> iotaSub = true
                }
                j++
            }
            chars.add(GreekCharInfo(c.lowercaseChar(), rough, accented, diaeresis, iotaSub))
            idx = j
        }

        if (chars.isEmpty()) return rawWord

        val historic = style == GreekPronunciationStyle.HISTORICAL_KOINE
        val isGreekVowel: (Char) -> Boolean = { it in "αεηιουω" }

        // Tokenize into vowel/consonant phonetic pieces preserving stress flags
        data class Unit(val text: String, val isVowel: Boolean, val stressed: Boolean)
        val units = mutableListOf<Unit>()
        var i = 0
        while (i < chars.size) {
            val cur = chars[i]
            val next = chars.getOrNull(i + 1)

            // Diphthongs (only when next has no diaeresis)
            if (next != null && !next.diaeresis && isGreekVowel(cur.base) && isGreekVowel(next.base)) {
                val pair = "${cur.base}${next.base}"
                val nextAfter = chars.getOrNull(i + 2)?.base
                val voicelessAfter = nextAfter in listOf('π', 'τ', 'κ', 'φ', 'θ', 'χ', 'σ', 'ς', 'ξ', 'ψ', null)
                val diph = when (pair) {
                    "αι" -> if (historic) "e" else "ai"
                    "ει" -> if (historic) "i" else "ei"
                    "οι" -> if (historic) "i" else "oi"
                    "υι" -> if (historic) "i" else "ui"
                    "ου" -> "u"
                    "αυ" -> if (historic) (if (voicelessAfter) "af" else "av") else "au"
                    "ευ" -> if (historic) (if (voicelessAfter) "ef" else "ev") else "eu"
                    "ηυ" -> if (historic) (if (voicelessAfter) "if" else "iv") else "êu"
                    else -> null
                }
                if (diph != null) {
                    val h = if (!historic && (cur.rough || next.rough)) "h" else ""
                    units.add(Unit(h + diph, isVowel = true, stressed = cur.accented || next.accented))
                    i += 2
                    continue
                }
            }

            if (isGreekVowel(cur.base)) {
                val h = if (!historic && cur.rough) "h" else ""
                val v = when (cur.base) {
                    'α' -> "a"
                    'ε' -> "e"
                    'η' -> if (historic) "i" else "ê"
                    'ι' -> "i"
                    'ο' -> "o"
                    'υ' -> if (historic) "i" else "u"
                    'ω' -> "ô"
                    else -> cur.base.toString()
                }
                units.add(Unit(h + v, isVowel = true, stressed = cur.accented))
            } else {
                val cons = when {
                    cur.base == 'γ' && next?.base in listOf('γ', 'κ', 'ξ', 'χ') -> "n"
                    cur.base == 'β' -> if (historic) "v" else "b"
                    cur.base == 'γ' -> if (historic && next?.base in listOf('ε', 'η', 'ι', 'υ')) "y" else "g"
                    cur.base == 'δ' -> if (historic) "dh" else "d"
                    cur.base == 'ζ' -> if (historic) "z" else "dz"
                    cur.base == 'θ' -> "th"
                    cur.base == 'κ' -> "k"
                    cur.base == 'λ' -> "l"
                    cur.base == 'μ' -> "m"
                    cur.base == 'ν' -> "n"
                    cur.base == 'ξ' -> "ks"
                    cur.base == 'π' -> "p"
                    cur.base == 'ρ' -> if (!historic && cur.rough) "rh" else "r"
                    cur.base == 'σ' || cur.base == 'ς' -> "s"
                    cur.base == 'τ' -> "t"
                    cur.base == 'φ' -> "f"
                    cur.base == 'χ' -> "kh"
                    cur.base == 'ψ' -> "ps"
                    else -> cur.base.toString()
                }
                units.add(Unit(cons, isVowel = false, stressed = false))
            }
            i++
        }

        // Syllabify: each vowel nucleus forms a syllable; a single consonant between vowels starts the next syllable
        val syllables = mutableListOf<String>()
        val stressFlags = mutableListOf<Boolean>()
        var current = StringBuilder()
        var currentHasVowel = false
        var currentStress = false

        var uIdx = 0
        while (uIdx < units.size) {
            val u = units[uIdx]
            if (u.isVowel) {
                if (currentHasVowel) {
                    syllables.add(current.toString())
                    stressFlags.add(currentStress)
                    current = StringBuilder()
                    currentStress = false
                }
                current.append(u.text)
                currentHasVowel = true
                if (u.stressed) currentStress = true
                uIdx++
            } else {
                // Count consecutive consonants before next vowel
                var endCons = uIdx
                while (endCons < units.size && !units[endCons].isVowel) endCons++
                val consCount = endCons - uIdx
                val hasFollowingVowel = endCons < units.size

                if (!currentHasVowel || !hasFollowingVowel) {
                    // Word-initial or word-final cluster stays attached
                    for (k in uIdx until endCons) current.append(units[k].text)
                } else if (consCount == 1) {
                    // Single intervocalic consonant starts the next syllable
                    syllables.add(current.toString())
                    stressFlags.add(currentStress)
                    current = StringBuilder(units[uIdx].text)
                    currentHasVowel = false
                    currentStress = false
                } else {
                    // Split cluster: first consonant closes current syllable, rest open next
                    current.append(units[uIdx].text)
                    syllables.add(current.toString())
                    stressFlags.add(currentStress)
                    current = StringBuilder()
                    for (k in (uIdx + 1) until endCons) current.append(units[k].text)
                    currentHasVowel = false
                    currentStress = false
                }
                uIdx = endCons
            }
        }
        if (current.isNotEmpty()) {
            syllables.add(current.toString())
            stressFlags.add(currentStress)
        }

        if (syllables.isEmpty()) return rawWord

        val stressIdx = if (syllables.size > 1) stressFlags.indexOfFirst { it } else -1
        val joined = syllables.mapIndexed { sIdx, syl ->
            if (sIdx == stressIdx) syl.uppercase() else syl
        }.joinToString("-")

        return leadingPunct + joined + trailingPunct
    }
}
