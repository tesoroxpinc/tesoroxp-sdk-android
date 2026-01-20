package com.tesoroxp.sdk

import android.annotation.SuppressLint
import android.graphics.Color
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.os.Bundle
import android.view.View
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageButton
import android.widget.ProgressBar
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat

/**
 * Internal activity for displaying the Value Wall in a WebView.
 */
class TesoroWebViewActivity : AppCompatActivity() {

    companion object {
        internal const val EXTRA_URL = "com.tesoroxp.sdk.EXTRA_URL"
        internal const val EXTRA_CLOSE_BUTTON_COLOR = "com.tesoroxp.sdk.EXTRA_CLOSE_BUTTON_COLOR"
    }

    private lateinit var webView: WebView
    private lateinit var progressBar: ProgressBar
    private lateinit var closeButton: ImageButton

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge display
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContentView(R.layout.activity_tesoro_webview)

        webView = findViewById(R.id.webView)
        progressBar = findViewById(R.id.progressBar)
        closeButton = findViewById(R.id.closeButton)

        setupCloseButton()
        setupWebView()
        setupBackNavigation()

        val url = intent.getStringExtra(EXTRA_URL)
        if (url != null) {
            webView.loadUrl(url)
        } else {
            finish()
        }
    }

    private fun setupCloseButton() {
        val closeButtonColor = intent.getIntExtra(EXTRA_CLOSE_BUTTON_COLOR, Color.BLACK)
        closeButton.drawable?.colorFilter = PorterDuffColorFilter(closeButtonColor, PorterDuff.Mode.SRC_IN)

        closeButton.setOnClickListener {
            finish()
        }
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun setupWebView() {
        // Enable cookies for session persistence
        CookieManager.getInstance().apply {
            setAcceptCookie(true)
            setAcceptThirdPartyCookies(webView, true)
        }

        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            databaseEnabled = true
        }

        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                progressBar.visibility = View.GONE
            }
        }

        webView.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                if (newProgress < 100) {
                    progressBar.visibility = View.VISIBLE
                } else {
                    progressBar.visibility = View.GONE
                }
            }
        }
    }

    private fun setupBackNavigation() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack()
                } else {
                    finish()
                }
            }
        })
    }

    override fun onDestroy() {
        // Ensure cookies are persisted
        CookieManager.getInstance().flush()
        super.onDestroy()
    }
}
