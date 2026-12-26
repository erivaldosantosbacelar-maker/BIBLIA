package com.example

import com.example.data.local.PhoneticPronunciationEngine
import com.example.data.model.GreekPronunciationStyle
import com.example.data.model.HebrewPronunciationStyle
import com.example.data.model.Testament
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PhoneticPronunciationEngineTest {

    @Test
    fun hebrewSephardicPronouncesGenesisOneAndTetragrammaton() {
        val bereshit = PhoneticPronunciationEngine.pronounce(
            originalText = "בְּרֵאשִׁית בָּרָא אֱלֹהִים",
            testament = Testament.OLD,
            hebrewStyle = HebrewPronunciationStyle.SEPHARDIC_MODERN
        )
        assertTrue("Expected 'be-re-SHIT' in '$bereshit'", bereshit.contains("be-re-SHIT"))
        assertTrue("Expected 'ba-RA' in '$bereshit'", bereshit.contains("ba-RA"))
        assertTrue("Expected 'e-lo-HIM' in '$bereshit'", bereshit.contains("e-lo-HIM"))

        val yhwh = PhoneticPronunciationEngine.pronounce(
            originalText = "יְהוָה",
            testament = Testament.OLD,
            hebrewStyle = HebrewPronunciationStyle.SEPHARDIC_MODERN
        )
        assertTrue("Expected Tetragrammaton Qere 'a-do-NAI', got '$yhwh'", yhwh == "a-do-NAI")

        val yhwhElohim = PhoneticPronunciationEngine.pronounce(
            originalText = "יֱהוִה",
            testament = Testament.OLD,
            hebrewStyle = HebrewPronunciationStyle.SEPHARDIC_MODERN
        )
        assertTrue("Expected 'e-lo-HIM' for יֱהוִה, got '$yhwhElohim'", yhwhElohim == "e-lo-HIM")
    }

    @Test
    fun hebrewTiberianDistinguishesWawAndFurtivePatach() {
        val ruachSeph = PhoneticPronunciationEngine.pronounce(
            originalText = "רוּחַ",
            testament = Testament.OLD,
            hebrewStyle = HebrewPronunciationStyle.SEPHARDIC_MODERN
        )
        assertTrue("Expected furtive patach in '$ruachSeph'", ruachSeph.lowercase().contains("ru") && ruachSeph.lowercase().contains("a"))

        val vavSeph = PhoneticPronunciationEngine.pronounce(
            originalText = "וַיֹּאמֶר",
            testament = Testament.OLD,
            hebrewStyle = HebrewPronunciationStyle.SEPHARDIC_MODERN
        )
        val vavTib = PhoneticPronunciationEngine.pronounce(
            originalText = "וַיֹּאמֶר",
            testament = Testament.OLD,
            hebrewStyle = HebrewPronunciationStyle.TIBERIAN_CLASSICAL
        )
        assertTrue("Expected Sephardic 'v' onset in '$vavSeph'", vavSeph.lowercase().startsWith("v"))
        assertTrue("Expected Tiberian 'w' onset in '$vavTib'", vavTib.lowercase().startsWith("w"))
    }

    @Test
    fun greekErasmianAndHistoricalDistinguishTraditions() {
        val john1Erasmian = PhoneticPronunciationEngine.pronounce(
            originalText = "Ἐν ἀρχῇ ἦν ὁ λόγος",
            testament = Testament.NEW,
            greekStyle = GreekPronunciationStyle.ERASMIAN
        )
        val john1Historical = PhoneticPronunciationEngine.pronounce(
            originalText = "Ἐν ἀρχῇ ἦν ὁ λόγος",
            testament = Testament.NEW,
            greekStyle = GreekPronunciationStyle.HISTORICAL_KOINE
        )

        assertTrue("Expected rough breathing 'ho' in Erasmian '$john1Erasmian'", john1Erasmian.contains(" ho "))
        assertTrue("Expected 'LO-gos' in Erasmian '$john1Erasmian'", john1Erasmian.contains("LO-gos"))
        assertFalse("Expected no 'h' in Historical Koine '$john1Historical'", john1Historical.lowercase().contains(" ho "))
        assertTrue("Expected eta as 'i' in Historical Koine '$john1Historical'", john1Historical.lowercase().contains("in"))

        val angel = PhoneticPronunciationEngine.pronounce(
            originalText = "ἄγγελος",
            testament = Testament.NEW,
            greekStyle = GreekPronunciationStyle.ERASMIAN
        )
        assertTrue("Expected gamma nasal 'n-g' in '$angel'", angel.lowercase().contains("ng") || angel.lowercase().contains("n-g"))
    }

    @Test
    fun offlineTtsTextRemovesHyphensAndAllCaps() {
        val phonetic = "be-re-SHIT ba-RA e-lo-HIM"
        val ttsText = PhoneticPronunciationEngine.toOfflineTtsText(phonetic)
        assertFalse("TTS text should not contain hyphens: '$ttsText'", ttsText.contains("-"))
        assertFalse("TTS text should not contain ALL-CAPS chunks: '$ttsText'", ttsText.contains("SHIT"))
        assertTrue("TTS text should remain non-blank: '$ttsText'", ttsText.isNotBlank())
    }
}
