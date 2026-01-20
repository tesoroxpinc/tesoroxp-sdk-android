package com.tesoroxp.sdk

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class TesoroTest {

    @Before
    fun setUp() {
        Tesoro.reset()
    }

    @After
    fun tearDown() {
        Tesoro.reset()
    }

    // Configuration Tests

    @Test
    fun `isNotConfiguredInitially`() {
        assertFalse(Tesoro.isConfigured)
        assertNull(Tesoro.currentMode)
    }

    @Test
    fun `configureWithProductionMode`() {
        Tesoro.configure(mode = TesoroMode.PRODUCTION, playerId = "player_123")

        assertTrue(Tesoro.isConfigured)
        assertEquals(TesoroMode.PRODUCTION, Tesoro.currentMode)
    }

    @Test
    fun `configureWithTestMode`() {
        Tesoro.configure(mode = TesoroMode.TEST, playerId = "player_456")

        assertTrue(Tesoro.isConfigured)
        assertEquals(TesoroMode.TEST, Tesoro.currentMode)
    }

    @Test
    fun `configureWithMetadata`() {
        val metadata = mapOf("campaign" to "summer2024", "source" to "app")
        Tesoro.configure(mode = TesoroMode.TEST, playerId = "player_789", metadata = metadata)

        assertTrue(Tesoro.isConfigured)
    }

    @Test
    fun `resetClearsConfiguration`() {
        Tesoro.configure(mode = TesoroMode.PRODUCTION, playerId = "player_123")
        assertTrue(Tesoro.isConfigured)

        Tesoro.reset()
        assertFalse(Tesoro.isConfigured)
        assertNull(Tesoro.currentMode)
    }

    // Mode Tests

    @Test
    fun `productionModeBaseUrl`() {
        assertEquals("https://valuewall.tesoroxp.com", TesoroMode.PRODUCTION.baseUrl)
    }

    @Test
    fun `testModeBaseUrl`() {
        assertEquals("https://test.valuewall.tesoroxp.com", TesoroMode.TEST.baseUrl)
    }

    // URL Building Tests

    @Test
    fun `buildUrlReturnsNullWhenNotConfigured`() {
        assertNull(Tesoro.buildUrl())
    }

    @Test
    fun `buildUrlIncludesPlayerId`() {
        Tesoro.configure(mode = TesoroMode.PRODUCTION, playerId = "player_123")

        val url = Tesoro.buildUrl()
        assertNotNull(url)
        assertTrue(url.toString().contains("playerId=player_123"))
    }

    @Test
    fun `buildUrlIncludesMetadata`() {
        Tesoro.configure(
            mode = TesoroMode.TEST,
            playerId = "player_123",
            metadata = mapOf("campaign" to "summer2024")
        )

        val url = Tesoro.buildUrl()
        assertNotNull(url)
        assertTrue(url.toString().contains("campaign=summer2024"))
    }

    @Test
    fun `buildUrlUsesCorrectBaseUrlForProduction`() {
        Tesoro.configure(mode = TesoroMode.PRODUCTION, playerId = "player_123")

        val url = Tesoro.buildUrl()
        assertNotNull(url)
        assertTrue(url.toString().startsWith("https://valuewall.tesoroxp.com"))
    }

    @Test
    fun `buildUrlUsesCorrectBaseUrlForTest`() {
        Tesoro.configure(mode = TesoroMode.TEST, playerId = "player_123")

        val url = Tesoro.buildUrl()
        assertNotNull(url)
        assertTrue(url.toString().startsWith("https://test.valuewall.tesoroxp.com"))
    }

    // Options Tests

    @Test
    fun `defaultOptions`() {
        val options = TesoroOptions()

        assertNull(options.closeButtonColor)
    }

    @Test
    fun `customCloseButtonColor`() {
        val color = 0xFF0000FF.toInt() // Blue
        val options = TesoroOptions(closeButtonColor = color)

        assertEquals(color, options.closeButtonColor)
    }

    @Test
    fun `optionsBuilder`() {
        val color = 0xFFFF0000.toInt() // Red
        val options = TesoroOptions.builder()
            .closeButtonColor(color)
            .build()

        assertEquals(color, options.closeButtonColor)
    }

    @Test
    fun `optionsBuilderDefaults`() {
        val options = TesoroOptions.builder().build()

        assertNull(options.closeButtonColor)
    }
}
