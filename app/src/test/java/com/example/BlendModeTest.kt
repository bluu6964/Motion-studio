package com.example

import androidx.compose.ui.graphics.BlendMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

/**
 * Unit tests for the blend-mode string -> Compose BlendMode mapping in
 * BlendingOpacity.kt. Pure JVM: BlendMode is a plain enum available via
 * compose-ui-graphics on the unit-test classpath (Robolectric is available
 * as a fallback if the runner needs the Android framework).
 */
class BlendModeTest {

    @Test
    fun normalMapsToSrcOver() {
        assertEquals(BlendMode.SrcOver, getComposeBlendMode("Normal"))
    }

    @Test
    fun unknownMapsToSrcOver() {
        assertEquals(BlendMode.SrcOver, getComposeBlendMode("DefinitelyNotAMode"))
    }

    @Test
    fun multiplyIsNotNormal() {
        assertNotEquals(getComposeBlendMode("Normal"), getComposeBlendMode("Multiply"))
    }

    @Test
    fun mappingIsDeterministic() {
        assertEquals(getComposeBlendMode("Screen"), getComposeBlendMode("Screen"))
    }

    @Test
    fun allDocumentedModesResolveWithoutThrowing() {
        listOf(
            "Normal", "Multiply", "Screen", "Overlay", "Darken", "Lighten",
            "Color Dodge", "Color Burn", "Hard Light", "Soft Light",
            "Difference", "Exclusion", "Hue", "Saturation", "Color",
            "Luminosity", "Mask", "Exclude",
        ).forEach { mode -> getComposeBlendMode(mode) }
    }
}
