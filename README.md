# VaultLock

**VaultLock** is an Android self-lock application built with Kotlin and Jetpack Compose that enforces a **2-year commitment** blocking **any banking institution, 10-billion download bank app, online bank, credit union, prepaid bank, Chime, Yahoo Mail, AI Studio, and AI build website/APK** from the Google Play Store, Samsung Galaxy Store, or any app store — using real Android OS enforcement, HTTP/HTTPS Link Guard, and an in-app Safe Research Browser with **no VPN, no DNS filtering, no simulation, and no currency tracking**.

---

## APK Package Location

The compiled Android APK containing all Kotlin, Jetpack Compose, Room database, HTTP/HTTPS Link Guard, Safe Research Browser, and Android resources is stored in a separate folder:

- `apk/VaultLock.apk`

### Setup After Installing on Android

1. Install `apk/VaultLock.apk` on your Android device (allow **Install unknown apps** for your file manager when prompted).
2. Open **VaultLock** and complete the 4-step setup to create two **strictly separate 6-digit PINs**:
   - **Vault Master PIN** (seals the 2-year lock term)
   - **Separate In-App PIN** (must be different from the Vault Master PIN)
3. Enable the 4 Android protection layers on the **Vault** dashboard:
   - **Usage Access** (real-time foreground detection for Play Store / Samsung Store bank apps, prepaid banks, AI studio/build apps, and uninstaller screens)
   - **Display Over Other Apps** (projects the instant lock shield over blocked apps and uninstaller attempts)
   - **Device Admin** (blocks uninstalling VaultLock during the 2-year lock)
   - **Background Guard Notification** (keeps monitoring active across restarts)

---

## What VaultLock Blocks & Allows

### Blocked (Any Bank APK from Play Store & Samsung Store, AI Studio, Uninstaller & Web Portals — No VPN / No DNS)
- **Any Bank App (Play Store & Samsung Galaxy Store):** Automatically discovers and blocks **any** banking app, online bank, credit union, financial institution, or prepaid bank APK downloaded from the Google Play Store, Samsung Galaxy Store, Amazon Appstore, or sideloaded from any source (whether 10-billion download apps or niche bank apps) and immediately prompts system uninstallation.
- **AI Studio & AI Build (Websites, APKs & Packages):** Google AI Studio (`aistudio.google.com`), MakerSuite, `ai.google.dev`, AI code generators, AI builders, and any AI development website or Play Store/Chrome package are blocked by default and sealed for the 2-year term.
- **No APK Inactivity & No Uninstalling VaultLock:** Making the VaultLock APK inactive, pausing protection, disabling Device Admin, opening App Info / Force Stop / Battery Optimization, or launching Android Package Uninstaller screens is blocked for the entire 2-year unit.
- **No Unlocking Per 2-Year Unit:** Locked banking, prepaid, Yahoo Mail, and AI Studio/Build apps cannot be unlocked, overridden, or removed at any point during the active 2-year commitment unit.
- **Online Banking, Prepaid & AI Studio Web Portals (Link Guard & Safe Research Browser):** `LinkGuardActivity` (`ACTION_VIEW` HTTP/HTTPS link handler) and the built-in Jetpack Compose `SafeBrowserScreen` (`WebBlockFilter`) block banking websites, prepaid bank portals, Yahoo Mail web, and AI Studio/Build domains at the HTTP/HTTPS URL layer with **no VPN and no DNS interception**, while leaving all other video and research browsing open.

### Allowed Freely
- **Bluetooth Apps & Pairing:** System Bluetooth, companion audio/headphone/wearable apps (Bose, JBL, Sony, Soundcore, Galaxy Wearable, etc.), and Bluetooth Settings screens work freely.
- **Music & Audio Apps:** Spotify, YouTube Music, Apple Music, Samsung Music, SoundCloud, Pandora, Deezer, Tidal, VLC, Poweramp, and any installed music/audio app are allowed.
- **Any Non-Bank App Installations:** Play Store, Galaxy Store, F-Droid, and Package Installers stay open for installing non-banking apps (social media, games, Bluetooth tools, music, video, utilities), while package uninstaller and bank/AI builder apps remain blocked.
- **Android Software & OS Updates (Including Settings Update Detection):** Automatically detects Android System Updates, Samsung Software Updates (`fotaagent` / `wssyncmldm`), Google Play System Updates, and Settings Update screens so users can update Android software anytime.
- **Any Browser & In-App Safe Browser for Videos & Research:** Chrome, Samsung Internet, Firefox, Edge, Brave, Opera, DuckDuckGo, and VaultLock's built-in Safe Research Browser stay open to search, watch videos, and research anything online (excluding AI Studio, AI build portals, and bank websites).

---

## Security & Commitment Model

- **Dual Separate PINs:** Protected with salted `PBKDF2WithHmacSHA256` hashing and brute-force cooldowns. The **Separate In-App PIN** cannot match the **Vault Master PIN**.
- **Sealed 2-Year Self-Lock Unit:** Locks automatically for 24 months with zero unlocks, zero deactivation, bank/AI Studio blocking, and auto-relock every 2 years.
- **Real OS Enforcement Only:** No VPN, no DNS filtering, no simulation, no simulated balances, no currency tracking, and no mock timers.

---

## Build APK from Source

```bash
gradle :app:assembleDebug
mkdir -p apk
cp app/build/outputs/apk/debug/app-debug.apk apk/VaultLock.apk
```

Run the unit and Robolectric test suite:

```bash
gradle :app:testDebugUnitTest
```
