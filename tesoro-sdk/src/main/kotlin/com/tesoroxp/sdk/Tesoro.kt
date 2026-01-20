package com.tesoroxp.sdk

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import androidx.core.net.toUri

/**
 * The main entry point for the Tesoro SDK.
 *
 * Use the [Tesoro] object to configure the SDK and present the Value Wall.
 *
 * ## Overview
 *
 * Configure the SDK once at app launch:
 * ```kotlin
 * Tesoro.configure(
 *     mode = TesoroMode.PRODUCTION,
 *     playerId = "player_123",
 *     metadata = mapOf("campaign" to "summer2024")
 * )
 * ```
 *
 * Then present the Value Wall when needed:
 * ```kotlin
 * Tesoro.showValueWall(context)
 * ```
 */
object Tesoro {

    private var mode: TesoroMode? = null
    private var playerId: String? = null
    private var metadata: Map<String, String>? = null

    /**
     * Returns `true` if the SDK has been configured.
     */
    val isConfigured: Boolean
        get() = mode != null && playerId != null

    /**
     * Returns the current mode, or `null` if not configured.
     */
    val currentMode: TesoroMode?
        get() = mode

    /**
     * Configures the SDK with the specified mode, player ID, and optional metadata.
     *
     * Call this method once at app launch, typically in [android.app.Application.onCreate].
     *
     * @param mode The environment mode ([TesoroMode.PRODUCTION] or [TesoroMode.TEST]).
     * @param playerId A unique identifier for the current player.
     * @param metadata Optional key-value pairs to pass to the Value Wall.
     */
    @JvmStatic
    @JvmOverloads
    fun configure(
        mode: TesoroMode,
        playerId: String,
        metadata: Map<String, String>? = null
    ) {
        this.mode = mode
        this.playerId = playerId
        this.metadata = metadata
    }

    /**
     * Presents the Value Wall in an embedded web view.
     *
     * The Value Wall is opened in a full-screen WebView with session
     * persistence across app launches.
     *
     * @param context The Android context to launch from.
     * @param options Presentation options for customizing appearance.
     * @return `true` if the Value Wall was presented, `false` otherwise.
     */
    @JvmStatic
    @JvmOverloads
    fun showValueWall(
        context: Context,
        options: TesoroOptions = TesoroOptions()
    ): Boolean {
        if (!isConfigured) {
            throw IllegalStateException("Tesoro SDK is not configured. Call Tesoro.configure() first.")
        }

        val url = buildUrl() ?: return false

        val intent = Intent(context, TesoroWebViewActivity::class.java).apply {
            putExtra(TesoroWebViewActivity.EXTRA_URL, url.toString())
            putExtra(
                TesoroWebViewActivity.EXTRA_CLOSE_BUTTON_COLOR,
                options.closeButtonColor ?: Color.BLACK
            )
        }

        context.startActivity(intent)
        return true
    }

    /**
     * Resets the SDK configuration.
     *
     * This is primarily useful for testing. After calling this method,
     * you must call [configure] again before showing the Value Wall.
     */
    @JvmStatic
    fun reset() {
        mode = null
        playerId = null
        metadata = null
    }

    // Internal for testing
    internal fun buildUrl(): Uri? {
        val currentMode = mode ?: return null
        val currentPlayerId = playerId ?: return null

        val uriBuilder = currentMode.baseUrl.toUri().buildUpon()
            .appendQueryParameter("playerId", currentPlayerId)

        metadata?.toSortedMap()?.forEach { (key, value) ->
            uriBuilder.appendQueryParameter(key, value)
        }

        return uriBuilder.build()
    }
}
