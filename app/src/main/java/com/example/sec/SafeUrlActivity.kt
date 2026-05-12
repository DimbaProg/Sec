package com.example.sec

import android.net.Uri
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.sec.databinding.ContentSafeUrlBinding

class SafeUrlActivity : AppCompatActivity() {

    private lateinit var binding: ContentSafeUrlBinding

    companion object {
        private const val ALLOWED_DOMAIN = "example.com"
        private const val ALLOWED_SCHEME = "https"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ContentSafeUrlBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val url = intent.getStringExtra("URL_EXTRA") ?: intent.dataString ?: ""

        if (isUrlSafe(url)) {
            setupWebViewAndLoad(url)
        } else {
            Toast.makeText(
                this,
                "Недопустимая ссылка: $url\nРазрешены только https://$ALLOWED_DOMAIN",
                Toast.LENGTH_LONG
            ).show()
            finish()
        }
    }

    private fun isUrlSafe(url: String): Boolean {
        return try {
            val uri = Uri.parse(url)
            val scheme = uri.scheme ?: ""
            val host = uri.host ?: ""
            scheme.equals(ALLOWED_SCHEME, ignoreCase = true) &&
                    host.equals(ALLOWED_DOMAIN, ignoreCase = true)
        } catch (e: Exception) {
            false
        }
    }

    private fun setupWebViewAndLoad(url: String) {
        val webView: WebView = binding.Web
        webView.webViewClient = WebViewClient()
        webView.settings.javaScriptEnabled = true
        webView.loadUrl(url)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}