package com.tesoroxp.sdk

/**
 * Defines the environment mode for the Tesoro SDK.
 *
 * Use [PRODUCTION] for live deployments and [TEST] for integration testing.
 */
enum class TesoroMode(
    /**
     * The base URL for the Value Wall based on the current mode.
     */
    val baseUrl: String
) {
    /**
     * Production environment pointing to the live Value Wall.
     */
    PRODUCTION("https://valuewall.tesoroxp.com"),

    /**
     * Test environment for integration testing.
     */
    TEST("https://test.valuewall.tesoroxp.com")
}
