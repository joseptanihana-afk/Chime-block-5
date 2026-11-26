# VaultLock

**VaultLock** is an Android self-lock application built with Kotlin and Jetpack Compose that enforces a **2-year commitment** blocking **banking institutions, online banking, prepaid banks, Chime, and Yahoo Mail** across both native Android apps and mobile browsers—using real Android OS enforcement with **no simulation and no currency tracking**.

---

## Install APK & Browse Code in This GitHub Repository

All Kotlin, Jetpack Compose, Room database, VPN firewall, and Android resource files are compiled and packaged into **one unified Android APK** inside your own GitHub repository:

- **Direct APK Download & Install (This Repo):**
  [Download & Install `VaultLock.apk`](./releases/VaultLock.apk?raw=true)
- **GitHub Releases (This Repo):**
  [View Releases in This Repository](../../releases/latest)
- **All App Source Code Files (This Repo):**
  [Browse All Kotlin & Compose Code Files (`app/src/main/java/com/example`)](./app/src/main/java/com/example)
- **Android Manifest & Resources (This Repo):**
  [View `AndroidManifest.xml`](./app/src/main/AndroidManifest.xml) | [View `res/`](./app/src/main/res)

> **Self-Repo Links Only:** Every link above uses relative GitHub repository paths so it automatically points to **your own GitHub repository** where you push this project—never another person's repository.

### How to Install the APK on Android

1. Push this project to your own GitHub repository (including `releases/VaultLock.apk`).
2. Open your repository on your Android phone and tap **[Download & Install `VaultLock.apk`](./releases/VaultLock.apk?raw=true)**.
3. When prompted, allow **Install unknown apps** for your browser or file manager in Android Settings.
4. Tap **Install** and open **VaultLock**.
5. Complete the 3-step setup to create your **One-Time 2-Year PIN** (1 override allowance per 2-year term).
6. Enable the 5 Android protection layers on the **Vault** dashboard:
   - **Usage Access** (real-time foreground detection for banks, online banking, prepaid banks & Yahoo Mail)
   - **Display Over Other Apps** (projects the instant lock shield over blocked apps)
   - **Device Admin** (blocks standard uninstallation during the 2-year lock)
   - **Background Guard Notification** (keeps monitoring active across restarts)
   - **Online Banking & Web Firewall (VPN DNS)** (blocks online banking, bank institutions & prepaid banks while allowing videos and research across Chrome and all browsers)

---

## What VaultLock Blocks & Allows

### Blocked (Apps & Web Portals)
- **Banking Institutions & Credit Unions:** Chase, Bank of America, Wells Fargo, Capital One, Citi, Discover, U.S. Bank, PNC, TD Bank, Truist, Regions, Fifth Third, Huntington, KeyBank, M&T Bank, Citizens Bank, BMO, USAA, Navy Federal Credit Union, Synchrony, Barclays, American Express, Charles Schwab, Fidelity, and any newly detected or installed bank/credit union app.
- **Prepaid Banks & Reloadable Cards:** Chime, Netspend, Green Dot, GO2bank, GoBank, Bluebird, Amex Serve, Walmart MoneyCard, Brink's Money Prepaid, ACE Flare, Payfare, RushCard, Spruce, Step, Payoneer, OnePay, and One Finance.
- **Online Banking & Neobanks:** SoFi, Ally, Varo, Current, Dave, MoneyLion, Brigit, Revolut, Wise, Marcus, Cash App, Venmo, PayPal, and Zelle.
- **Online Banking & Prepaid Web Portals (All Browsers):** On-device `VpnService` DNS firewall blocks banking institution websites (`.bank`, `.creditunion`, Chase, BofA, Wells Fargo, etc.), prepaid bank portals (Netspend, Green Dot, GO2bank, Bluebird, Chime, Walmart MoneyCard, etc.), Yahoo Mail web, and Secure DNS (DoH) bypass hosts while leaving all other browsing open.
- **Email & Recovery:** Yahoo Mail and Yahoo Mail Lite.
- **Auto-Lock New Bank Installs & Anti-Tamper:** Locks tamper-sensitive Android Settings screens (App Info, Device Admin removal, Factory Reset) and automatically detects, locks, and triggers uninstall for any newly installed banking, prepaid bank, or Yahoo Mail app.

### Allowed Freely
- **Bluetooth Apps & Pairing:** System Bluetooth, companion audio/headphone/wearable apps (Bose, JBL, Sony, Soundcore, Galaxy Wearable, etc.), and Bluetooth Settings screens work freely.
- **Music & Audio Apps:** Spotify, YouTube Music, Apple Music, Samsung Music, SoundCloud, Pandora, Deezer, Tidal, VLC, Poweramp, and any installed music/audio app are allowed.
- **Any Non-Bank App Installations:** Play Store, Galaxy Store, F-Droid, and Package Installers stay open so users can freely install and use any non-banking apps (social media, games, Bluetooth tools, music, video, utilities).
- **Android Software & OS Updates (Including Settings Update Detection):** Automatically detects Android System Updates, Samsung Software Updates (`fotaagent` / `wssyncmldm`), Google Play System Updates, and Settings Update screens so users can update Android software anytime.
- **Any Browser for Videos & Research:** Chrome, Samsung Internet, Firefox, Edge, Brave, Opera, and DuckDuckGo stay open to search, watch videos, and research anything online.

---

## Security & Commitment Model

- **2-Year Self-Lock Cycle:** Locks automatically for 24 months and can auto-relock every 2 years.
- **One-Time PIN per 2 Years:** Protected with salted `PBKDF2WithHmacSHA256` hashing and brute-force cooldowns. You receive **1 single PIN use per 2-year term** for unblocking or disabling protections; once consumed, overrides seal until the 2-year cycle finishes.
- **Real OS Enforcement Only:** No 100% simulation, no simulated balances, no currency tracking, and no mock timers.

---

## Build APK from Source

```bash
gradle :app:assembleDebug
cp app/build/outputs/apk/debug/app-debug.apk releases/VaultLock.apk
```

Run the unit and Robolectric test suite:

```bash
gradle :app:testDebugUnitTest
```
