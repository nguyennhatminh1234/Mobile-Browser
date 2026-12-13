package vn.mobilebrowser.app

import android.app.Activity
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.inputmethod.EditorInfo
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.Toast

/**
 * First WebView proof of concept.
 * Android UI, lifecycle and WebView stay on Kotlin.
 * Rust/JNI will be added only when a concrete native-core need is proven.
 */
class MainActivity : Activity() {
    private lateinit var addressField: EditText
    private lateinit var progressBar: ProgressBar
    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(248, 249, 250)
        window.navigationBarColor = Color.rgb(248, 249, 250)
        window.decorView.systemUiVisibility =
            window.decorView.systemUiVisibility or
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
                View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR

        setContentView(createBrowserView())
        if (savedInstanceState == null || webView.restoreState(savedInstanceState) == null) {
            webView.loadUrl(HOME_URL)
        }
    }

    private fun createBrowserView(): LinearLayout {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(248, 249, 250))
            setPadding(dp(12), dp(10), dp(12), dp(8))
        }

        val addressRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        addressField = EditText(this).apply {
            hint = getString(R.string.address_hint)
            singleLine = true
            imeOptions = EditorInfo.IME_ACTION_GO
            textSize = 16f
            setPadding(dp(14), dp(8), dp(14), dp(8))
            setBackgroundColor(Color.WHITE)
            setSelectAllOnFocus(true)
            setOnEditorActionListener { _, actionId, _ ->
                if (actionId == EditorInfo.IME_ACTION_GO) {
                    navigateFromAddressBar()
                    true
                } else false
            }
        }
        val goButton = Button(this).apply {
            text = getString(R.string.go)
            setOnClickListener { navigateFromAddressBar() }
        }
        addressRow.addView(addressField, LinearLayout.LayoutParams(0, dp(52), 1f))
        addressRow.addView(goButton, LinearLayout.LayoutParams(dp(68), dp(52)))
        root.addView(addressRow)

        progressBar = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
            max = 100
            visibility = View.GONE
        }
        root.addView(progressBar, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, dp(3)
        ))

        webView = WebView(this)
        configureWebView()
        root.addView(webView, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        val controls = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        controls.addView(makeControlButton(R.string.back) {
            if (webView.canGoBack()) webView.goBack()
        }, equalButtonParams())
        controls.addView(makeControlButton(R.string.forward) {
            if (webView.canGoForward()) webView.goForward()
        }, equalButtonParams())
        controls.addView(makeControlButton(R.string.reload) {
            webView.reload()
        }, equalButtonParams())
        controls.addView(makeControlButton(R.string.home) {
            webView.loadUrl(HOME_URL)
        }, equalButtonParams())
        root.addView(controls, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, dp(52)
        ))
        return root
    }

    private fun configureWebView() {
        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            setSupportZoom(true)
            builtInZoomControls = true
            displayZoomControls = false
            allowFileAccess = false
            allowContentAccess = false
            javaScriptCanOpenWindowsAutomatically = false
            setSupportMultipleWindows(false)
            mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                safeBrowsingEnabled = true
            }
        }
        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView?, request: WebResourceRequest?
            ): Boolean {
                val scheme = request?.url?.scheme ?: return true
                return scheme != "https" && scheme != "http"
            }

            override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
                super.onPageStarted(view, url, favicon)
                addressField.setText(url.orEmpty())
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                addressField.setText(url.orEmpty())
            }
        }
        webView.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                progressBar.progress = newProgress
                progressBar.visibility = if (newProgress in 1..99) View.VISIBLE else View.GONE
            }
        }
        if (BuildConfig.DEBUG) WebView.setWebContentsDebuggingEnabled(true)
    }

    private fun navigateFromAddressBar() {
        val input = addressField.text.toString().trim()
        if (input.isEmpty()) return
        val destination = when {
            input.startsWith("https://", true) || input.startsWith("http://", true) -> input
            input.contains(" ") || !input.contains(".") ->
                "https://www.google.com/search?q=" + Uri.encode(input)
            else -> "https://$input"
        }
        val scheme = Uri.parse(destination).scheme
        if (scheme != "https" && scheme != "http") {
            Toast.makeText(this, R.string.invalid_address, Toast.LENGTH_SHORT).show()
            return
        }
        webView.loadUrl(destination)
        addressField.clearFocus()
    }

    private fun makeControlButton(labelId: Int, action: () -> Unit) =
        Button(this).apply {
            text = getString(labelId)
            textSize = 12f
            minWidth = 0
            setOnClickListener { action() }
        }

    private fun equalButtonParams() = LinearLayout.LayoutParams(0, dp(48), 1f)
    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

    override fun onSaveInstanceState(outState: Bundle) {
        webView.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) webView.goBack()
        else super.onBackPressed()
    }

    override fun onDestroy() {
        if (::webView.isInitialized) {
            webView.stopLoading()
            webView.webChromeClient = null
            webView.webViewClient = WebViewClient()
            webView.destroy()
        }
        super.onDestroy()
    }

    companion object {
        private const val HOME_URL = "https://www.google.com/"
    }
}
