package com.example.blocker

import java.net.URI

/**
 * Pure Kotlin HTTP/HTTPS URL and hostname filter for VaultLock's Link Guard
 * and in-app Safe Research Browser.
 *
 * Operates strictly at the URL/WebView navigation layer with NO VPN and NO DNS interception.
 */
object WebBlockFilter {

    val aiStudioDomains: Set<String> = setOf(
        "aistudio.google.com",
        "makersuite.google.com",
        "alkalimakersuite-pa.clients6.google.com",
        "aistudio.sandbox.google.com",
        "ai.studio",
        "aistudio.google",
        "ai.google.dev",
        "developers.generativeai.google",
        "aistudio.dev",
        "aiplatform.google"
    )

    val prepaidBankDomains: Set<String> = setOf(
        "chime.com",
        "chimebank.com",
        "netspend.com",
        "mynetspend.com",
        "greendot.com",
        "go2bank.com",
        "gobank.com",
        "bluebird.com",
        "serve.com",
        "walmartmoneycard.com",
        "brinksprepaid.com",
        "brinksmoney.com",
        "aceflareaccount.com",
        "rushcard.com",
        "payfare.com",
        "sprucemoney.com",
        "accountnow.com",
        "kaiku.com",
        "payactiv.com",
        "dailypay.com",
        "payoneer.com",
        "skrill.com",
        "neteller.com",
        "step.com",
        "one.app",
        "onepay.com",
        "current.com",
        "varomoney.com",
        "varo.com",
        "dave.com",
        "moneylion.com",
        "hellobrigit.com",
        "cash.app",
        "venmo.com",
        "paypal.com",
        "zellepay.com"
    )

    val bankingInstitutionDomains: Set<String> = setOf(
        "chase.com",
        "bankofamerica.com",
        "bofa.com",
        "wellsfargo.com",
        "capitalone.com",
        "citi.com",
        "citibank.com",
        "citicards.com",
        "usbank.com",
        "pnc.com",
        "td.com",
        "tdbank.com",
        "truist.com",
        "regions.com",
        "53.com",
        "huntington.com",
        "citizensbank.com",
        "key.com",
        "mtb.com",
        "bmo.com",
        "bmo.us",
        "usaa.com",
        "navyfederal.org",
        "penfed.org",
        "becu.org",
        "alliantcreditunion.org",
        "sofi.com",
        "ally.com",
        "discover.com",
        "discoverbank.com",
        "marcus.com",
        "synchrony.com",
        "mysynchrony.com",
        "barclaysus.com",
        "americanexpress.com",
        "hsbc.com",
        "santanderbank.com",
        "revolut.com",
        "wise.com",
        "n26.com",
        "monzo.com",
        "schwab.com",
        "fidelity.com",
        "vanguard.com",
        "etrade.com",
        "robinhood.com",
        "coinbase.com",
        "mail.yahoo.com",
        "login.yahoo.com"
    )

    private val bankingHostKeywords: List<String> = listOf(
        "onlinebanking",
        "netbanking",
        "ebanking",
        "mobilebanking",
        "internetbanking",
        "webbanking",
        "prepaid",
        "netspend",
        "greendot",
        "go2bank",
        "gobank",
        "moneycard",
        "creditunion",
        "banklogin",
        "banking",
        "bankof",
        "wellsfargo",
        "bankofamerica",
        "capitalone",
        "citibank",
        "navyfederal",
        "varomoney",
        "moneylion"
    )

    private val researchAndVideoSafeDomains: Set<String> = setOf(
        "google.com",
        "youtube.com",
        "youtu.be",
        "ytimg.com",
        "youtube-nocookie.com",
        "googlevideo.com",
        "wikipedia.org",
        "wikimedia.org",
        "github.com",
        "stackoverflow.com",
        "reddit.com",
        "vimeo.com",
        "dailymotion.com",
        "twitch.tv",
        "khanacademy.org",
        "coursera.org",
        "arxiv.org",
        "bing.com",
        "duckduckgo.com",
        "nih.gov",
        "britannica.com",
        "archive.org",
        "mozilla.org",
        "android.com",
        "microsoft.com",
        "apple.com",
        "medium.com",
        "substack.com",
        "quora.com",
        "w3schools.com",
        "openai.com",
        "chatgpt.com",
        "claude.ai",
        "anthropic.com",
        "perplexity.ai",
        "reuters.com",
        "apnews.com",
        "bbc.com",
        "npr.org",
        "search.yahoo.com",
        "www.yahoo.com"
    )

    val onlineBankingAndPrepaidDomains: Set<String> = prepaidBankDomains + bankingInstitutionDomains

    fun normalizeHost(hostOrDomain: String): String {
        return hostOrDomain.trim().trimEnd('.').lowercase()
    }

    fun extractHostFromUrl(url: String?): String {
        val raw = url?.trim().orEmpty()
        if (raw.isEmpty()) return ""
        val withScheme = if (raw.contains("://")) raw else "https://$raw"
        return try {
            val host = URI(withScheme).host.orEmpty()
            normalizeHost(host)
        } catch (_: Exception) {
            val noScheme = raw.substringAfter("://")
            val hostPort = noScheme.substringBefore('/').substringBefore('?').substringBefore('#')
            normalizeHost(hostPort.substringBefore(':'))
        }
    }

    fun isAiStudioHost(host: String): Boolean {
        val clean = normalizeHost(host)
        if (clean.isEmpty()) return false
        return aiStudioDomains.any { target ->
            clean == target || clean.endsWith(".$target")
        }
    }

    fun isOnlineBankingOrPrepaidHost(host: String): Boolean {
        val clean = normalizeHost(host)
        if (clean.isEmpty()) return false
        if (researchAndVideoSafeDomains.any { safe -> clean == safe || clean.endsWith(".$safe") }) {
            return false
        }
        if (clean.endsWith(".bank") || clean.endsWith(".creditunion")) return true
        if (onlineBankingAndPrepaidDomains.any { target ->
                clean == target || clean.endsWith(".$target")
            }
        ) {
            return true
        }
        if (clean.endsWith(".edu") || clean.endsWith(".gov") || clean.endsWith(".ac.uk")) {
            return false
        }
        return bankingHostKeywords.any { keyword -> clean.contains(keyword) }
    }

    private val loginPathKeywords: List<String> = listOf(
        "login",
        "signin",
        "sign-in",
        "auth",
        "logon",
        "signon",
        "secure",
        "account",
        "portal",
        "access",
        "onlinebanking"
    )

    private val financialDomainKeywords: List<String> = listOf(
        "bank",
        "pay",
        "credit",
        "card",
        "fin",
        "fund",
        "wealth",
        "invest",
        "cash",
        "wallet",
        "loan",
        "trust",
        "secu",
        "money",
        "capital"
    )

    fun isBankingLoginUrl(url: String?): Boolean {
        val raw = url?.trim()?.lowercase().orEmpty()
        if (raw.isEmpty()) return false
        val host = extractHostFromUrl(raw)
        if (researchAndVideoSafeDomains.any { safe -> host == safe || host.endsWith(".$safe") }) {
            return false
        }
        val hasLoginPath = loginPathKeywords.any { raw.contains(it) }
        val hasFinancialHost = financialDomainKeywords.any { host.contains(it) }
        return hasLoginPath && hasFinancialHost
    }

    fun isBlockedHost(
        host: String,
        blockAiStudio: Boolean = false,
        blockOnlineAndPrepaidBanks: Boolean = true
    ): Boolean {
        val clean = normalizeHost(host)
        if (clean.isEmpty()) return false
        if (blockAiStudio && isAiStudioHost(clean)) return true
        if (blockOnlineAndPrepaidBanks && isOnlineBankingOrPrepaidHost(clean)) return true
        return false
    }

    fun isBlockedUrl(
        url: String?,
        blockAiStudio: Boolean = false,
        blockOnlineAndPrepaidBanks: Boolean = true
    ): Boolean {
        val host = extractHostFromUrl(url)
        if (host.isEmpty()) return false
        if (blockOnlineAndPrepaidBanks && isBankingLoginUrl(url)) return true
        return isBlockedHost(
            host = host,
            blockAiStudio = blockAiStudio,
            blockOnlineAndPrepaidBanks = blockOnlineAndPrepaidBanks
        )
    }
}
