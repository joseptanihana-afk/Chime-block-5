# VaultLock (`Mitsubishi` Repository)

**VaultLock** is an Android self-lock application built with Kotlin and Jetpack Compose that enforces a **2-year commitment** blocking **banking institutions, online banking, prepaid banks, Chime, and Yahoo Mail** using real Android OS enforcement, HTTP/HTTPS Link Guard, and an in-app Safe Research Browser — with **no VPN, no DNS filtering, no simulation, and no currency tracking**.

---

## Direct APK Package Download (`Mitsubishi` GitHub Repo)

All Kotlin, Jetpack Compose, Room database, HTTP/HTTPS Link Guard, Safe Research Browser, and Android resource files are compiled and packaged into **one unified Android APK package** at the root of this `Mitsubishi` repository:

- **Direct APK Package Link (`Mitsubishi` Repo):**
  [Download & Install `VaultLock.apk`](./VaultLock.apk?raw=true)

> **Self-Repo Package Link:** The link above points directly to the `VaultLock.apk` package file inside your own **`Mitsubishi`** GitHub repository (not to a folder, not in a separate APK directory, and never to another person's repository). When pushed to `https://github.com/<your-username>/Mitsubishi`, clicking the link downloads `VaultLock.apk` directly on Android.

### How to Install `VaultLock.apk` on Android

1. Push this entire project (including `VaultLock.apk` at the repository root) to your own **`Mitsubishi`** GitHub repository.
2. Open your `Mitsubishi` GitHub repository on your Android phone and tap **[Download & Install `VaultLock.apk`](./VaultLock.apk?raw=true)**.
3. When prompted, allow **Install unknown apps** for your browser or file manager in Android Settings.
4. Tap **Install** and open **VaultLock**.
5. Complete the 3-step setup to create your **One-Time 2-Year PIN** (1 override allowance per 2-year term).
6. Enable the 4 Android protection layers on the **Vault** dashboard:
   - **Usage Access** (real-time foreground detection for banks, online banking, prepaid banks & Yahoo Mail)
   - **Display Over Other Apps** (projects the instant lock shield over blocked apps)
   - **Device Admin** (blocks standard uninstallation during the 2-year lock)
   - **Background Guard Notification** (keeps monitoring active across restarts)

---

## What VaultLock Blocks & Allows

### Blocked (Apps & Web Portals — No VPN / No DNS)
- **Banking Institutions & Credit Unions:** Chase, Bank of America, Wells Fargo, Capital One, Citi, Discover, U.S. Bank, PNC, TD Bank, Truist, Regions, Fifth Third, Huntington, KeyBank, M&T Bank, Citizens Bank, BMO, USAA, Navy Federal Credit Union, Synchrony, Barclays, American Express, Charles Schwab, Fidelity, and any newly detected or installed bank/credit union app.
- **Prepaid Banks & Reloadable Cards:** Chime, Netspend, Green Dot, GO2bank, GoBank, Bluebird, Amex Serve, Walmart MoneyCard, Brink's Money Prepaid, ACE Flare, Payfare, RushCard, Spruce, Step, Payoneer, OnePay, and One Finance.
- **Online Banking & Neobanks:** SoFi, Ally, Varo, Current, Dave, MoneyLion, Brigit, Revolut, Wise, Marcus, Cash App, Venmo, PayPal, and Zelle.
- **Online Banking & Prepaid Web Portals (Link Guard & Safe Research Browser):** `LinkGuardActivity` (`ACTION_VIEW` HTTP/HTTPS link handler) and the built-in Jetpack Compose `SafeBrowserScreen` (`WebBlockFilter`) block banking institution websites (`.bank`, `.creditunion`, Chase, BofA, Wells Fargo, etc.), prepaid bank portals (Netspend, Green Dot, GO2bank, Bluebird, Chime, Walmart MoneyCard, etc.), and Yahoo Mail web at the HTTP/HTTPS URL layer with **no VPN and no DNS interception**, while leaving all other browsing open.
- **Email & Recovery:** Yahoo Mail and Yahoo Mail Lite.
- **Auto-Lock New Bank Installs & Anti-Tamper:** Locks tamper-sensitive Android Settings screens (App Info, Device Admin removal, Factory Reset) and automatically detects and locks any newly installed banking, prepaid bank, or Yahoo Mail app.

### Allowed Freely
- **Bluetooth Apps & Pairing:** System Bluetooth, companion audio/headphone/wearable apps (Bose, JBL, Sony, Soundcore, Galaxy Wearable, etc.), and Bluetooth Settings screens work freely.
- **Music & Audio Apps:** Spotify, YouTube Music, Apple Music, Samsung Music, SoundCloud, Pandora, Deezer, Tidal, VLC, Poweramp, and any installed music/audio app are allowed.
- **Any Non-Bank App Installations:** Play Store, Galaxy Store, F-Droid, and Package Installers stay open so users can freely install and use any non-banking apps (social media, games, Bluetooth tools, music, video, utilities).
- **Android Software & OS Updates (Including Settings Update Detection):** Automatically detects Android System Updates, Samsung Software Updates (`fotaagent` / `wssyncmldm`), Google Play System Updates, and Settings Update screens so users can update Android software anytime.
- **Any Browser & In-App Safe Browser for Videos & Research:** Chrome, Samsung Internet, Firefox, Edge, Brave, Opera, DuckDuckGo, and VaultLock's built-in Safe Research Browser stay open to search, watch videos, and research anything online.

---

## Security & Commitment Model

- **2-Year Self-Lock Cycle:** Locks automatically for 24 months and can auto-relock every 2 years.
- **One-Time PIN per 2 Years:** Protected with salted `PBKDF2WithHmacSHA256` hashing and brute-force cooldowns. You receive **1 single PIN use per 2-year term** for unblocking or disabling protections; once consumed, overrides seal until the 2-year cycle finishes.
- **Real OS Enforcement Only:** No VPN, no DNS filtering, no simulation, no simulated balances, no currency tracking, and no mock timers.

---

## Rebuild the Single APK Package

```bash
gradle :app:assembleDebug
cp app/build/outputs/apk/debug/app-debug.apk VaultLock.apk
```

Run the unit and Robolectric test suite:

```bash
gradle :app:testDebugUnitTest
```
