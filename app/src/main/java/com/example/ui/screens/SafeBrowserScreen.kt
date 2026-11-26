package com.example.ui.screens

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.net.Uri
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.blocker.WebBlockFilter
import com.example.security.VaultSecurityConfig
import com.example.ui.theme.CrimsonLock
import com.example.ui.theme.EmeraldShield
import com.example.ui.theme.ObsidianVoid
import java.io.ByteArrayInputStream

private data class QuickBookmark(
    val label: String,
    val url: String
)

private val quickResearchBookmarks = listOf(
    QuickBookmark("Google", "https://www.google.com"),
    QuickBookmark("YouTube", "https://www.youtube.com"),
    QuickBookmark("Wikipedia", "https://en.wikipedia.org"),
    QuickBookmark("GitHub", "https://github.com"),
    QuickBookmark("Scholar", "https://scholar.google.com")
)

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun SafeBrowserScreen(
    config: VaultSecurityConfig,
    externalUrlRequest: String?,
    onExternalUrlConsumed: () -> Unit,
    onBlockedWebNavigation: (host: String, fullUrl: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var addressInput by remember { mutableStateOf("https://www.google.com") }
    var currentUrl by remember { mutableStateOf("https://www.google.com") }
    var blockedHost by remember { mutableStateOf<String?>(null) }
    var loadingProgress by remember { mutableIntStateOf(100) }
    var canGoBack by remember { mutableStateOf(false) }
    var canGoForward by remember { mutableStateOf(false) }
    var webViewRef by remember { mutableStateOf<WebView?>(null) }

    fun normalizeUserInputToUrl(input: String): String {
        val trimmed = input.trim()
        if (trimmed.isEmpty()) return "https://www.google.com"
        return when {
            trimmed.startsWith("http://", ignoreCase = true) ||
                trimmed.startsWith("https://", ignoreCase = true) -> trimmed
            trimmed.contains(" ") || !trimmed.contains(".") ->
                "https://www.google.com/search?q=${Uri.encode(trimmed)}"
            else -> "https://$trimmed"
        }
    }

    fun isUrlForbidden(url: String): Boolean {
        if (!config.isProtectionActive) return false
        return WebBlockFilter.isBlockedUrl(
            url = url,
            blockAiStudio = config.isAiStudioWebBlockerEnabled,
            blockOnlineAndPrepaidBanks = config.isOnlineBankingWebBlockerEnabled
        )
    }

    fun navigateToInput(rawInput: String) {
        val targetUrl = normalizeUserInputToUrl(rawInput)
        addressInput = targetUrl
        if (isUrlForbidden(targetUrl)) {
            val host = WebBlockFilter.extractHostFromUrl(targetUrl).ifBlank { targetUrl }
            blockedHost = host
            onBlockedWebNavigation(host, targetUrl)
            webViewRef?.stopLoading()
        } else {
            blockedHost = null
            currentUrl = targetUrl
            webViewRef?.loadUrl(targetUrl)
        }
    }

    LaunchedEffect(externalUrlRequest) {
        val requested = externalUrlRequest ?: return@LaunchedEffect
        navigateToInput(requested)
        onExternalUrlConsumed()
    }

    BackHandler(enabled = blockedHost != null || canGoBack) {
        if (blockedHost != null) {
            blockedHost = null
        } else {
            webViewRef?.goBack()
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            webViewRef?.apply {
                stopLoading()
                destroy()
            }
            webViewRef = null
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Surface(
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(
                        onClick = {
                            blockedHost = null
                            webViewRef?.goBack()
                        },
                        enabled = canGoBack,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("safe_browser_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }

                    IconButton(
                        onClick = {
                            blockedHost = null
                            webViewRef?.goForward()
                        },
                        enabled = canGoForward,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("safe_browser_forward_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Forward"
                        )
                    }

                    OutlinedTextField(
                        value = addressInput,
                        onValueChange = { addressInput = it },
                        singleLine = true,
                        placeholder = { Text("Search or enter URL (No VPN/DNS)") },
                        leadingIcon = {
                            Icon(
                                imageVector = if (blockedHost == null) Icons.Default.Lock else Icons.Default.Block,
                                contentDescription = null,
                                tint = if (blockedHost == null) EmeraldShield else CrimsonLock,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
                        keyboardActions = KeyboardActions(onGo = { navigateToInput(addressInput) }),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("safe_browser_url_input")
                    )

                    IconButton(
                        onClick = { navigateToInput(addressInput) },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("safe_browser_go_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Go",
                            tint = EmeraldShield
                        )
                    }

                    IconButton(
                        onClick = {
                            if (blockedHost == null) {
                                webViewRef?.reload()
                            } else {
                                navigateToInput(currentUrl)
                            }
                        },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("safe_browser_reload_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Reload"
                        )
                    }
                }

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(horizontal = 2.dp)
                ) {
                    items(quickResearchBookmarks) { bookmark ->
                        FilterChip(
                            selected = currentUrl.startsWith(bookmark.url),
                            onClick = { navigateToInput(bookmark.url) },
                            label = {
                                Text(
                                    text = bookmark.label,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Public,
                                    contentDescription = null,
                                    modifier = Modifier.size(15.dp)
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = EmeraldShield.copy(alpha = 0.18f),
                                selectedLabelColor = EmeraldShield
                            )
                        )
                    }
                }

                if (loadingProgress in 1..99) {
                    LinearProgressIndicator(
                        progress = { loadingProgress / 100f },
                        color = EmeraldShield,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.dp)
                    )
                }
            }
        }

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { ctx ->
                    WebView(ctx).apply {
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.setSupportZoom(true)
                        settings.builtInZoomControls = true
                        settings.displayZoomControls = false
                        webChromeClient = object : WebChromeClient() {
                            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                                loadingProgress = newProgress
                            }
                        }
                        webViewClient = object : WebViewClient() {
                            override fun shouldOverrideUrlLoading(
                                view: WebView?,
                                request: WebResourceRequest?
                            ): Boolean {
                                val reqUrl = request?.url?.toString().orEmpty()
                                if (isUrlForbidden(reqUrl)) {
                                    val host = WebBlockFilter.extractHostFromUrl(reqUrl).ifBlank { reqUrl }
                                    blockedHost = host
                                    onBlockedWebNavigation(host, reqUrl)
                                    return true
                                }
                                blockedHost = null
                                return false
                            }

                            override fun shouldInterceptRequest(
                                view: WebView?,
                                request: WebResourceRequest?
                            ): WebResourceResponse? {
                                val reqUrl = request?.url?.toString().orEmpty()
                                if (isUrlForbidden(reqUrl)) {
                                    if (request?.isForMainFrame == true) {
                                        val host = WebBlockFilter.extractHostFromUrl(reqUrl).ifBlank { reqUrl }
                                        post {
                                            blockedHost = host
                                            onBlockedWebNavigation(host, reqUrl)
                                        }
                                    }
                                    return WebResourceResponse(
                                        "text/plain",
                                        "utf-8",
                                        ByteArrayInputStream(ByteArray(0))
                                    )
                                }
                                return super.shouldInterceptRequest(view, request)
                            }

                            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                                val loaded = url.orEmpty()
                                if (loaded.isNotBlank() && !isUrlForbidden(loaded)) {
                                    addressInput = loaded
                                    currentUrl = loaded
                                }
                                canGoBack = view?.canGoBack() == true
                                canGoForward = view?.canGoForward() == true
                            }

                            override fun onPageFinished(view: WebView?, url: String?) {
                                canGoBack = view?.canGoBack() == true
                                canGoForward = view?.canGoForward() == true
                            }
                        }
                        loadUrl(currentUrl)
                        webViewRef = this
                    }
                }
            )

            blockedHost?.let { host ->
                Surface(
                    color = ObsidianVoid.copy(alpha = 0.96f),
                    modifier = Modifier.fillMaxSize()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Block,
                            contentDescription = "Blocked Website",
                            tint = CrimsonLock,
                            modifier = Modifier.size(56.dp)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "ONLINE & PREPAID BANKING BLOCKED",
                            style = MaterialTheme.typography.labelLarge,
                            color = CrimsonLock
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = host,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "VaultLock blocked this banking or prepaid website at the browser URL layer without using any VPN or DNS.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = { navigateToInput("https://www.google.com") },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = EmeraldShield,
                                contentColor = ObsidianVoid
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.testTag("safe_browser_return_research_button")
                        ) {
                            Text("Return to Safe Research")
                        }
                    }
                }
            }
        }
    }
}
