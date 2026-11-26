package com.example.blocker

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import com.example.MainActivity
import com.example.data.repository.VaultRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Intercepts external HTTP/HTTPS links routed to VaultLock without using any VPN or DNS.
 * Forbidden banking institution, online banking, prepaid bank, and Yahoo Mail links are
 * blocked immediately with BlockedOverlayActivity; safe research and video links open in
 * VaultLock's Safe Research Browser.
 */
class LinkGuardActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val targetUrl = intent?.dataString?.trim().orEmpty()
        if (targetUrl.isBlank()) {
            finish()
            return
        }

        val repository = VaultRepository.getInstance(this)
        val config = repository.securityPrefs.getConfig()
        val host = WebBlockFilter.extractHostFromUrl(targetUrl)
        val isBlocked = config.isProtectionActive && WebBlockFilter.isBlockedUrl(
            url = targetUrl,
            blockAiStudio = config.isAiStudioWebBlockerEnabled,
            blockOnlineAndPrepaidBanks = config.isOnlineBankingWebBlockerEnabled
        )

        if (isBlocked) {
            CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
                repository.logSecurityEvent(
                    eventType = VaultRepository.EVENT_WEB_BLOCKED,
                    title = "Blocked Banking / Prepaid Web Link",
                    detail = "Link Guard blocked $host without VPN or DNS.",
                    packageName = host
                )
            }
            val shieldIntent = Intent(this, BlockedOverlayActivity::class.java).apply {
                addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TOP or
                        Intent.FLAG_ACTIVITY_SINGLE_TOP
                )
                putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_PACKAGE, host.ifBlank { targetUrl })
                putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_APP_NAME, "Online & Prepaid Banking (${host.ifBlank { "Web" }})")
                putExtra(BlockedOverlayActivity.EXTRA_IS_WEB_SHIELD, true)
            }
            startActivity(shieldIntent)
        } else {
            val browserIntent = Intent(this, MainActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                putExtra(MainActivity.EXTRA_OPEN_BROWSER_URL, targetUrl)
            }
            startActivity(browserIntent)
        }

        finish()
    }
}
