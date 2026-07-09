package com.example.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests for createDefaultEffect() in AppliedEffect.kt.
 * Pure Kotlin - no Android framework needed.
 */
class EffectDefaultsTest {

    @Test
    fun directionalBlurHasExpectedStrength() {
        val e = createDefaultEffect("Directional Blur", "Blur")
        assertEquals("Directional Blur", e.name)
        assertEquals("Blur", e.category)
        assertEquals(0.25f, e.strength, 0.0001f)
    }

    @Test
    fun colorTemperatureHasDefaultValues() {
        val e = createDefaultEffect("Color Temperature", "Color")
        assertEquals(6.5f, e.temperature, 0.0001f)
        assertEquals(1.0f, e.strength, 0.0001f)
    }

    @Test
    fun pixelateHasExpectedSize() {
        val e = createDefaultEffect("Pixelate", "Stylize")
        assertEquals(20f, e.size, 0.0001f)
    }

    @Test
    fun unknownEffectFallsBackToDefaultStrength() {
        val e = createDefaultEffect("Some Brand New Effect", "Blur")
        assertEquals("Some Brand New Effect", e.name)
        assertEquals(0.2f, e.strength, 0.0001f)
    }

    @Test
    fun everyEffectGetsAUniqueId() {
        val a = createDefaultEffect("Gaussian Blur", "Blur")
        val b = createDefaultEffect("Gaussian Blur", "Blur")
        assertTrue(a.id.isNotEmpty())
        assertTrue(b.id.isNotEmpty())
        assertNotEquals(a.id, b.id)
    }
}
