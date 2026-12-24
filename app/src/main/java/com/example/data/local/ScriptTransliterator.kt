package com.example.data.local

import com.example.data.model.InterlinearWord
import com.example.data.model.Testament
import java.text.Normalizer

object ScriptTransliterator {
    private val strongRegex = Regex("<S>(\\d+)</S>")
    private val anyTagRegex = Regex("<[^>]+>")

    fun stripTags(taggedText: String): String =
        anyTagRegex.replace(taggedText, "").replace(Regex("\\s+"), " ").trim()

    fun parseInterlinearWords(taggedText: String, testament: Testament): List<InterlinearWord> {
        val prefix = if (testament == Testament.OLD) "H" else "G"
        val words = mutableListOf<InterlinearWord>()
        val tokens = taggedText.trim().split(Regex("\\s+")).filter { it.isNotBlank() }

        for (rawToken in tokens) {
            // Split Hebrew tokens separated by maqaf if they carry distinct Strong's tags
            val subTokens = if (testament == Testament.OLD && rawToken.contains('\u05BE') && strongRegex.findAll(rawToken).count() > 1) {
                rawToken.split('\u05BE').filter { it.isNotBlank() }
            } else {
                listOf(rawToken)
            }
            for (sub in subTokens) {
                val strongMatch = strongRegex.find(sub)
                val strongNum = strongMatch?.groupValues?.getOrNull(1)
                val cleanOriginal = anyTagRegex.replace(sub, "").trim()
                if (cleanOriginal.isEmpty()) continue
                val code = if (strongNum != null) "$prefix$strongNum" else "$prefix—"
                val translit = if (testament == Testament.OLD) {
                    transliterateHebrew(cleanOriginal)
                } else {
                    transliterateGreek(cleanOriginal)
                }
                words.add(
                    InterlinearWord(
                        original = cleanOriginal,
                        transliteration = translit,
                        ptGloss = if (strongNum != null) code else "—",
                        strongCode = code,
                        morphology = if (testament == Testament.OLD) {
                            "Hebraico/Aramaico · Westminster Leningrad Codex"
                        } else {
                            "Grego Koinê · Tischendorf 8ª Ed."
                        },
                        rootMeaning = if (strongNum != null) {
                            "Toque em \"Consultar léxico online\" para ver a definição completa de $code (BDB/Thayer)."
                        } else {
                            "Termo original extraído do manuscrito-base."
                        }
                    )
                )
            }
        }
        return words
    }

    fun transliterate(text: String, testament: Testament): String {
        val clean = stripTags(text)
        return if (testament == Testament.OLD) transliterateHebrew(clean) else transliterateGreek(clean)
    }

    fun transliterateHebrew(input: String): String {
        val sb = StringBuilder(input.length * 2)
        val n = input.length
        var i = 0
        while (i < n) {
            val ch = input[i]
            when (ch) {
                '\u05BE' -> {
                    sb.append('-')
                    i++
                    continue
                }
                ' ', ',', '.', ';', ':', '?', '!', '(', ')', '—' -> {
                    sb.append(ch)
                    i++
                    continue
                }
            }

            if (isHebrewConsonant(ch)) {
                var j = i + 1
                var hasDagesh = false
                var hasShinDot = false
                var hasSinDot = false
                val vowels = mutableListOf<Char>()

                while (j < n && isHebrewMark(input[j])) {
                    when (val m = input[j]) {
                        '\u05BC' -> hasDagesh = true
                        '\u05C1' -> hasShinDot = true
                        '\u05C2' -> hasSinDot = true
                        '\u05B0', '\u05B1', '\u05B2', '\u05B3', '\u05B4',
                        '\u05B5', '\u05B6', '\u05B7', '\u05B8', '\u05B9',
                        '\u05BA', '\u05BB', '\u05C7' -> vowels.add(m)
                    }
                    j++
                }

                // Special matres lectionis: Vav with dagesh (shuruk) = "u", Vav with holam = "o"
                if (ch == 'ו' && hasDagesh && vowels.isEmpty() && sb.isNotEmpty() && !sb.last().isWhitespace() && sb.last() != '-') {
                    sb.append('u')
                    i = j
                    continue
                }
                if (ch == 'ו' && vowels.contains('\u05B9') && sb.isNotEmpty() && !sb.last().isWhitespace() && sb.last() != '-') {
                    sb.append('o')
                    i = j
                    continue
                }
                // Silent final he / alef with no vowel
                if ((ch == 'ה' || ch == 'א') && vowels.isEmpty() && !hasDagesh && (j >= n || input[j].isWhitespace() || input[j] == '\u05BE')) {
                    i = j
                    continue
                }
                // Silent yod after chireq/tzere/segol with no vowel
                if (ch == 'י' && vowels.isEmpty() && !hasDagesh && sb.isNotEmpty() && (sb.last() == 'i' || sb.last() == 'e')) {
                    i = j
                    continue
                }

                val cons = mapHebrewConsonant(ch, hasDagesh, hasShinDot, hasSinDot)
                sb.append(cons)

                // Emit vowels
                for (v in vowels) {
                    sb.append(mapHebrewVowel(v, isWordStart = (sb.length == cons.length || (sb.length > cons.length && sb[sb.length - cons.length - 1].isWhitespace()))))
                }
                i = j
            } else {
                // Skip stray marks
                if (!isHebrewMark(ch)) sb.append(ch)
                i++
            }
        }
        return sb.toString()
            .replace("aa", "a")
            .replace("ee", "e")
            .replace("ii", "i")
            .replace("oo", "o")
            .replace("uu", "u")
            .replace(Regex("'-"), "-")
            .trim()
    }

    private fun isHebrewConsonant(c: Char): Boolean = c in '\u05D0'..'\u05EA'
    private fun isHebrewMark(c: Char): Boolean = c in '\u0591'..'\u05C7' && c != '\u05BE' && c != '\u05C3'

    private fun mapHebrewConsonant(c: Char, dagesh: Boolean, shinDot: Boolean, sinDot: Boolean): String = when (c) {
        'א' -> ""
        'ב' -> if (dagesh) "b" else "v"
        'ג' -> "g"
        'ד' -> "d"
        'ה' -> "h"
        'ו' -> "v"
        'ז' -> "z"
        'ח' -> "ch"
        'ט' -> "t"
        'י' -> "y"
        'כ', 'ך' -> if (dagesh) "k" else "ch"
        'ל' -> "l"
        'מ', 'ם' -> "m"
        'נ', 'ן' -> "n"
        'ס' -> "s"
        'ע' -> "'"
        'פ', 'ף' -> if (dagesh) "p" else "f"
        'צ', 'ץ' -> "ts"
        'ק' -> "q"
        'ר' -> "r"
        'ש' -> if (sinDot && !shinDot) "s" else "sh"
        'ת' -> "t"
        else -> ""
    }

    private fun mapHebrewVowel(v: Char, isWordStart: Boolean): String = when (v) {
        '\u05B0' -> if (isWordStart) "e" else "" // sheva
        '\u05B1' -> "e" // hataf segol
        '\u05B2' -> "a" // hataf patach
        '\u05B3' -> "o" // hataf qamats
        '\u05B4' -> "i" // hiriq
        '\u05B5' -> "e" // tsere
        '\u05B6' -> "e" // segol
        '\u05B7' -> "a" // patach
        '\u05B8' -> "a" // qamats
        '\u05C7' -> "o" // qamats qatan
        '\u05B9', '\u05BA' -> "o" // holam
        '\u05BB' -> "u" // qubuts
        else -> ""
    }

    fun transliterateGreek(input: String): String {
        val sb = StringBuilder(input.length * 2)
        // Decompose polytonic accents into base letter + combining marks
        val decomposed = Normalizer.normalize(input, Normalizer.Form.NFD)
        val letters = mutableListOf<Pair<Char, Boolean>>() // (baseLower, hasRoughBreathing)

        var idx = 0
        while (idx < decomposed.length) {
            val c = decomposed[idx]
            if (Character.getType(c) == Character.NON_SPACING_MARK.toInt()) {
                idx++
                continue
            }
            var j = idx + 1
            var rough = false
            var iotaSub = false
            while (j < decomposed.length && Character.getType(decomposed[j]) == Character.NON_SPACING_MARK.toInt()) {
                when (decomposed[j]) {
                    '\u0314' -> rough = true // dasia / rough breathing
                    '\u0345' -> iotaSub = true // iota subscript
                }
                j++
            }
            letters.add(c to rough)
            if (iotaSub) {
                letters.add('ι' to false)
            }
            idx = j
        }

        var i = 0
        while (i < letters.size) {
            val (rawChar, rough) = letters[i]
            val lower = rawChar.lowercaseChar()
            val isUpper = rawChar.isUpperCase()
            val next = letters.getOrNull(i + 1)?.first?.lowercaseChar()
            val nextRough = letters.getOrNull(i + 1)?.second ?: false

            // Check rough breathing on diphthongs or single vowel
            val isVowel = lower in "αεηιουω"
            val chunk = when {
                // Gamma nasals
                lower == 'γ' && (next == 'γ' || next == 'κ' || next == 'ξ' || next == 'χ') -> {
                    "n"
                }
                // Diphthongs
                lower == 'ο' && next == 'υ' -> {
                    i++
                    if (rough || nextRough) "hou" else "ou"
                }
                lower == 'α' && next == 'υ' -> {
                    i++
                    if (rough || nextRough) "hau" else "au"
                }
                lower == 'ε' && next == 'υ' -> {
                    i++
                    if (rough || nextRough) "heu" else "eu"
                }
                lower == 'α' && next == 'ι' -> {
                    i++
                    if (rough || nextRough) "hai" else "ai"
                }
                lower == 'ε' && next == 'ι' -> {
                    i++
                    if (rough || nextRough) "hei" else "ei"
                }
                lower == 'ο' && next == 'ι' -> {
                    i++
                    if (rough || nextRough) "hoi" else "oi"
                }
                lower == 'υ' && next == 'ι' -> {
                    i++
                    if (rough || nextRough) "hui" else "ui"
                }
                else -> {
                    val base = mapGreekChar(lower, rough && (isVowel || lower == 'ρ'))
                    base
                }
            }

            if (isUpper && chunk.isNotEmpty()) {
                sb.append(chunk.replaceFirstChar { it.uppercaseChar() })
            } else {
                sb.append(chunk)
            }
            i++
        }
        return sb.toString()
    }

    private fun mapGreekChar(c: Char, rough: Boolean): String {
        val hPrefix = if (rough) "h" else ""
        return when (c) {
            'α' -> "${hPrefix}a"
            'β' -> "b"
            'γ' -> "g"
            'δ' -> "d"
            'ε' -> "${hPrefix}e"
            'ζ' -> "z"
            'η' -> "${hPrefix}ē"
            'θ' -> "th"
            'ι' -> "${hPrefix}i"
            'κ' -> "k"
            'λ' -> "l"
            'μ' -> "m"
            'ν' -> "n"
            'ξ' -> "x"
            'ο' -> "${hPrefix}o"
            'π' -> "p"
            'ρ' -> if (rough) "rh" else "r"
            'σ', 'ς' -> "s"
            'τ' -> "t"
            'υ' -> "${hPrefix}y"
            'φ' -> "ph"
            'χ' -> "ch"
            'ψ' -> "ps"
            'ω' -> "${hPrefix}ō"
            '·', ';' -> ";"
            else -> c.toString()
        }
    }
}
