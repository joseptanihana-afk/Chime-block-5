package com.example.data.catalog

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import com.example.data.db.BlockedAppEntity

data class CatalogBankApp(
    val packageName: String,
    val displayName: String,
    val category: String,
    val defaultBlocked: Boolean = true
)

data class InstalledDeviceApp(
    val packageName: String,
    val displayName: String
)

object BankingAppCatalog {
    const val CAT_NEOBANK = "Neobank & Online"
    const val CAT_PREPAID = "Prepaid Banks"
    const val CAT_BANK = "Bank Institutions"
    const val CAT_P2P = "P2P & Wallets"
    const val CAT_MAIL = "Email & Recovery"
    const val CAT_TRADING = "Investing & Crypto"
    const val CAT_CUSTOM = "Custom App"

    val knownBankingApps: List<CatalogBankApp> = listOf(
        // Online & Neobanks
        CatalogBankApp("com.onedebit.chime", "Chime Finance", CAT_NEOBANK, true),
        CatalogBankApp("com.sofi.mobile", "SoFi Online Banking", CAT_NEOBANK, true),
        CatalogBankApp("com.ally.MobileBanking", "Ally Online Bank", CAT_NEOBANK, true),
        CatalogBankApp("com.varo.bank", "Varo Bank", CAT_NEOBANK, true),
        CatalogBankApp("com.current.app", "Current", CAT_NEOBANK, true),
        CatalogBankApp("com.dave", "Dave Banking", CAT_NEOBANK, true),
        CatalogBankApp("com.moneylion", "MoneyLion", CAT_NEOBANK, true),
        CatalogBankApp("com.hellobrigit.app", "Brigit", CAT_NEOBANK, true),
        CatalogBankApp("com.onefinance.one", "One Finance", CAT_NEOBANK, true),
        CatalogBankApp("com.onepay", "OnePay", CAT_NEOBANK, true),
        CatalogBankApp("com.revolut.revolut", "Revolut", CAT_NEOBANK, true),
        CatalogBankApp("com.transferwise.android", "Wise", CAT_NEOBANK, true),
        CatalogBankApp("com.gs.marcus", "Marcus by Goldman Sachs", CAT_NEOBANK, true),

        // Prepaid Banks & Reloadable Cards
        CatalogBankApp("com.netspend.android", "Netspend Prepaid", CAT_PREPAID, true),
        CatalogBankApp("com.greendot.android.mobile", "Green Dot Prepaid Bank", CAT_PREPAID, true),
        CatalogBankApp("com.greendot.go2bank", "GO2bank Prepaid", CAT_PREPAID, true),
        CatalogBankApp("com.gobank", "GoBank Prepaid", CAT_PREPAID, true),
        CatalogBankApp("com.americanexpress.bluebird", "Bluebird Prepaid", CAT_PREPAID, true),
        CatalogBankApp("com.americanexpress.serve", "Amex Serve Prepaid", CAT_PREPAID, true),
        CatalogBankApp("com.greendot.walmart", "Walmart MoneyCard", CAT_PREPAID, true),
        CatalogBankApp("com.netspend.brinks", "Brink's Money Prepaid", CAT_PREPAID, true),
        CatalogBankApp("com.netspend.aceflare", "ACE Flare Prepaid", CAT_PREPAID, true),
        CatalogBankApp("com.payfare.android", "Payfare Prepaid", CAT_PREPAID, true),
        CatalogBankApp("com.unirush.rushcard", "RushCard Prepaid", CAT_PREPAID, true),
        CatalogBankApp("com.hrblock.spruce", "Spruce Prepaid Bank", CAT_PREPAID, true),
        CatalogBankApp("com.step.app", "Step Prepaid", CAT_PREPAID, true),
        CatalogBankApp("com.payoneer.android", "Payoneer", CAT_PREPAID, true),

        // Major Banking Institutions & Credit Unions
        CatalogBankApp("com.chase.sig.android", "Chase Mobile", CAT_BANK, true),
        CatalogBankApp("com.infonow.bofa", "Bank of America", CAT_BANK, true),
        CatalogBankApp("com.wf.wellsfargomobile", "Wells Fargo", CAT_BANK, true),
        CatalogBankApp("com.konylabs.capitalone", "Capital One", CAT_BANK, true),
        CatalogBankApp("com.citi.citimobile", "Citi Mobile", CAT_BANK, true),
        CatalogBankApp("com.discover.mobile", "Discover Mobile", CAT_BANK, true),
        CatalogBankApp("com.usbank.mobilebanking", "U.S. Bank", CAT_BANK, true),
        CatalogBankApp("com.pnc.ecommerce.mobile", "PNC Mobile", CAT_BANK, true),
        CatalogBankApp("com.tdbank", "TD Bank", CAT_BANK, true),
        CatalogBankApp("com.truist.mobile", "Truist Mobile", CAT_BANK, true),
        CatalogBankApp("com.regions.mobbanking", "Regions Bank", CAT_BANK, true),
        CatalogBankApp("com.fifththird.mobile", "Fifth Third Bank", CAT_BANK, true),
        CatalogBankApp("com.huntington.m", "Huntington Mobile", CAT_BANK, true),
        CatalogBankApp("com.key.android", "KeyBank Mobile", CAT_BANK, true),
        CatalogBankApp("com.mtb.mbanking", "M&T Mobile Banking", CAT_BANK, true),
        CatalogBankApp("com.citizensbank.androidapp", "Citizens Bank", CAT_BANK, true),
        CatalogBankApp("com.bmo.mobile", "BMO Digital Banking", CAT_BANK, true),
        CatalogBankApp("com.usaa.mobile.android.usaa", "USAA", CAT_BANK, true),
        CatalogBankApp("com.navyfederal.android", "Navy Federal Credit Union", CAT_BANK, true),
        CatalogBankApp("com.syf.mysynchrony", "Synchrony Bank", CAT_BANK, true),
        CatalogBankApp("com.barclays.us.mobile", "Barclays US", CAT_BANK, true),
        CatalogBankApp("com.americanexpress.android.acctsvcs.us", "American Express", CAT_BANK, true),

        // Email & Recovery
        CatalogBankApp("com.yahoo.mobile.client.android.mail", "Yahoo Mail", CAT_MAIL, true),
        CatalogBankApp("com.yahoo.mobile.client.android.mail.lite", "Yahoo Mail Lite", CAT_MAIL, true),

        // P2P & Wallets
        CatalogBankApp("com.squareup.cash", "Cash App", CAT_P2P, true),
        CatalogBankApp("com.venmo", "Venmo", CAT_P2P, true),
        CatalogBankApp("com.paypal.android.p2pmobile", "PayPal", CAT_P2P, true),
        CatalogBankApp("com.zellepay.zelle", "Zelle", CAT_P2P, true),

        // Investing & Brokerage Institutions
        CatalogBankApp("com.robinhood.android", "Robinhood", CAT_TRADING, true),
        CatalogBankApp("com.coinbase.android", "Coinbase", CAT_TRADING, true),
        CatalogBankApp("com.schwab.mobile", "Charles Schwab", CAT_TRADING, true),
        CatalogBankApp("com.fidelity.android", "Fidelity", CAT_TRADING, true)
    )

    val protectedSystemPackages: Set<String> = setOf(
        "com.android.settings",
        "com.google.android.packageinstaller",
        "com.android.packageinstaller",
        "com.samsung.android.packageinstaller"
    )

    /**
     * App stores and system package installers blocked during an active 2-year lock
     * so users cannot install Chime, Yahoo Mail, prepaid banks, or banking institutions.
     */
    val installGuardPackages: Set<String> = setOf(
        "com.google.android.packageinstaller",
        "com.android.packageinstaller",
        "com.samsung.android.packageinstaller",
        "com.sec.android.app.samsungapps",
        "com.amazon.venezia",
        "com.aurora.store"
    )

    val systemUpdatePackages: Set<String> = setOf(
        "com.samsung.android.fotaagent",
        "com.google.android.gms.updater",
        "com.sec.android.app.parser",
        "com.google.android.apps.restore"
    )

    val browserPackages: Set<String> = setOf(
        "com.android.chrome",
        "com.chrome.beta",
        "com.chrome.dev",
        "com.chrome.canary",
        "com.sec.android.app.sbrowser",
        "org.mozilla.firefox",
        "org.mozilla.firefox_beta",
        "org.mozilla.fenix",
        "org.mozilla.focus",
        "com.microsoft.emmx",
        "com.brave.browser",
        "com.opera.browser",
        "com.opera.mini.native",
        "com.opera.gx",
        "com.duckduckgo.mobile.android",
        "com.kiwibrowser.browser",
        "com.vivaldi.browser",
        "com.UCMobile.intl",
        "org.torproject.torbrowser",
        "com.ecosia.android",
        "com.qwant.liberty",
        "com.yandex.browser"
    )

    fun isBrowserApp(packageName: String): Boolean {
        if (browserPackages.contains(packageName)) return true
        val lower = packageName.lowercase()
        return lower.contains("browser") || lower.contains("chrome")
    }

    fun getCatalogMatch(packageName: String): CatalogBankApp? {
        return knownBankingApps.firstOrNull { it.packageName.equals(packageName, ignoreCase = true) }
    }

    fun friendlySystemAppName(packageName: String): String? {
        return when (packageName) {
            "com.android.settings" -> "Android Settings"
            "com.android.vending" -> "Google Play Store"
            "com.samsung.android.fotaagent" -> "Samsung Software Update"
            "com.google.android.gms.updater" -> "Android System Update"
            "com.google.android.packageinstaller",
            "com.android.packageinstaller",
            "com.samsung.android.packageinstaller" -> "Package Installer"
            "com.sec.android.app.samsungapps" -> "Galaxy Store"
            "com.amazon.venezia" -> "Amazon Appstore"
            "com.aurora.store" -> "Aurora Store"
            "com.android.chrome",
            "com.chrome.beta",
            "com.chrome.dev",
            "com.chrome.canary" -> "Google Chrome"
            "com.sec.android.app.sbrowser" -> "Samsung Internet"
            "org.mozilla.firefox",
            "org.mozilla.firefox_beta",
            "org.mozilla.fenix",
            "org.mozilla.focus" -> "Mozilla Firefox"
            "com.microsoft.emmx" -> "Microsoft Edge"
            "com.brave.browser" -> "Brave Browser"
            "com.opera.browser",
            "com.opera.mini.native",
            "com.opera.gx" -> "Opera Browser"
            "com.duckduckgo.mobile.android" -> "DuckDuckGo Browser"
            else -> null
        }
    }

    fun toSeedEntities(): List<BlockedAppEntity> {
        return knownBankingApps.map {
            BlockedAppEntity(
                packageName = it.packageName,
                displayName = it.displayName,
                category = it.category,
                isBlocked = it.defaultBlocked,
                isCustom = false
            )
        }
    }

    private val prepaidKeywords = listOf(
        "prepaid", "netspend", "greendot", "green dot", "go2bank", "gobank",
        "bluebird", "moneycard", "brinks", "aceflare", "ace flare", "payfare",
        "rushcard", "spruce", "serve", "accountnow", "kaiku", "payactiv",
        "dailypay", "payoneer", "skrill", "neteller", "step"
    )

    private val p2pKeywords = listOf(
        "cashapp", "cash app", "venmo", "paypal", "zelle", "momo", "gcash",
        "dana", "truemoney", "zalopay", "viettelpay"
    )

    private val bankingOrMailKeywords = listOf(
        "chime", "yahoo", "bank", "banking", "onlinebank", "ebanking", "netbanking",
        "mobilebank", "creditunion", "credit union", "fcu", "fintech", "neobank",
        "institution", "savings", "checking", "treasury", "mortgage", "brokerage",
        "chase", "wellsfargo", "wells fargo", "bofa", "capitalone", "capital one",
        "citibank", "citi", "sofi", "ally", "discover", "moneylion", "brigit",
        "usbank", "u.s. bank", "pnc", "tdbank", "td bank", "usaa", "navyfederal",
        "navy federal", "truist", "regions", "fifththird", "fifth third",
        "huntington", "keybank", "citizens", "mtb", "bmo", "hsbc", "santander",
        "synchrony", "marcus", "barclays", "amex", "americanexpress", "american express",
        "robinhood", "coinbase", "schwab", "fidelity", "vanguard", "etrade",
        "wise", "revolut", "onepay", "onefinance", "opay", "varo", "current",
        "albert", "klarna", "affirm", "afterpay", "debit", "wallet", "pay",
        "money", "card", "finance", "financial", "capital", "wealth", "trust",
        "loan", "cash", "credit"
    ) + prepaidKeywords + p2pKeywords

    private val excludedSystemPrefixes = listOf(
        "com.android.systemui",
        "com.android.settings",
        "com.android.phone",
        "com.android.dialer",
        "com.android.contacts",
        "com.android.camera",
        "com.android.calculator",
        "com.google.android.gms",
        "com.google.android.gsf",
        "com.google.android.ext.",
        "com.google.android.webview",
        "com.android.vending"
    )

    fun inferCategory(packageName: String, displayName: String): String {
        getCatalogMatch(packageName)?.let { return it.category }
        val combined = "${packageName.lowercase()} ${displayName.lowercase()}"
        return when {
            combined.contains("yahoo") -> CAT_MAIL
            prepaidKeywords.any { combined.contains(it) } -> CAT_PREPAID
            p2pKeywords.any { combined.contains(it) } -> CAT_P2P
            combined.contains("chime") || combined.contains("sofi") ||
                combined.contains("ally") || combined.contains("varo") ||
                combined.contains("current") || combined.contains("neobank") ||
                combined.contains("onlinebank") -> CAT_NEOBANK
            else -> CAT_BANK
        }
    }

    fun isLikelyBankOrMailApp(packageName: String, displayName: String): Boolean {
        if (packageName.isBlank()) return false
        if (getCatalogMatch(packageName) != null) return true
        if (isBrowserApp(packageName) ||
            protectedSystemPackages.contains(packageName) ||
            installGuardPackages.contains(packageName) ||
            systemUpdatePackages.contains(packageName) ||
            excludedSystemPrefixes.any { packageName.startsWith(it) }
        ) {
            return false
        }
        val combined = "${packageName.lowercase()} ${displayName.lowercase()}"
        return bankingOrMailKeywords.any { keyword -> combined.contains(keyword) }
    }
}

object DeviceAppScanner {

    fun isPackageInstalled(context: Context, packageName: String): Boolean {
        val pm = context.packageManager
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pm.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION")
                pm.getPackageInfo(packageName, 0)
            }
            true
        } catch (_: PackageManager.NameNotFoundException) {
            false
        }
    }

    fun getInstalledLauncherApps(context: Context): List<InstalledDeviceApp> {
        val pm = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }
        val resolveInfos = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            pm.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0))
        } else {
            @Suppress("DEPRECATION")
            pm.queryIntentActivities(intent, 0)
        }
        val ownPackage = context.packageName
        return resolveInfos
            .asSequence()
            .mapNotNull { info ->
                val pkg = info.activityInfo?.packageName ?: return@mapNotNull null
                if (pkg == ownPackage) return@mapNotNull null
                val label = info.loadLabel(pm)?.toString()?.takeIf { it.isNotBlank() } ?: pkg
                InstalledDeviceApp(packageName = pkg, displayName = label)
            }
            .distinctBy { it.packageName }
            .sortedBy { it.displayName.lowercase() }
            .toList()
    }
}
