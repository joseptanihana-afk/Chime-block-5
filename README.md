# VaultLock

**VaultLock** is an enterprise-grade Android self-lock application built with **Kotlin** and **Jetpack Compose**. It enforces an unbreakable **2-year self-lock commitment** that permanently blocks access to **any banking institution, 10-billion download bank app, online bank, credit union, prepaid bank, Chime, Yahoo Mail, AI Studio, and AI build website or APK** across the Google Play Store, Samsung Galaxy Store, or sideloaded APKs.

Enforcement is powered by **100% real Android OS APIs** with **zero VPN, zero DNS proxying, zero in-app browser, and zero simulation**.

---

## Key Features & Protection Layers

### 1. External Browser Guard (Zero In-App Browser)
- **No Built-in Browser:** VaultLock contains no internal WebView or built-in browser. Users browse normally using their preferred external browsers (**Google Chrome**, **Samsung Internet**, **Mozilla Firefox**, **Microsoft Edge**, **Brave**, **Opera**, or **DuckDuckGo**).
- **HTTP/HTTPS Link Guard:** VaultLock's `LinkGuardActivity` intercepts system web navigation intents (`ACTION_VIEW`). Safe search, YouTube, educational research, Wikipedia, and work sites forward directly to your external browser, while banking and login portals are intercepted immediately.

### 2. Auto-Learning Bank Login Portal Engine
- **Automatic Portal Detection:** Detects when a user attempts to access any financial login URL (including Chime `https://app.chime.com/login...`, Bank of America, Chase, Wells Fargo, Netspend, Green Dot, GO2bank, etc.).
- **Canonical Rule Extraction:** Automatically parses and canonicalizes the portal address, stripping transient tracking query parameters (`_gl=...`, `session=...`), and saves the rule permanently to the learned block list.
- **Future Attempt Blocking:** Once learned, any future attempt to open that bank login portal in any external browser or link is instantly blocked by the VaultLock shield.
- **Custom Additions:** Users can also pre-emptively learn and lock new banking URLs directly from the **Blocked Apps** dashboard.

### 3. Dual Separate PIN Protection
- **Vault Master PIN:** Configured during initial setup to seal the 2-year lock unit.
- **Separate In-App PIN:** A required second PIN that **must be strictly different** from the Vault Master PIN, preventing accidental unlocking or single-PIN reuse.
- **Cryptographic Security:** Salted `PBKDF2WithHmacSHA256` hashing with exponential brute-force backoff protection.

### 4. Sealed 2-Year Lock Unit (No Early Unlocks)
- **Strict 24-Month Enforcement:** The banking block cannot be toggled off, bypassed, or unlocked during the 2-year term.
- **Device Admin Shield:** VaultLock registers as an Android Device Administrator, preventing uninstallation or deactivation from system settings.
- **Anti-Tamper Monitoring:** Real-time foreground detection blocks attempts to force-stop VaultLock, disable usage permissions, or clear app storage.

### 5. Allowed Freely: Non-Bank Uninstallation & Phone Setup
- **Non-Bank App Uninstallation:** Users are free to uninstall unwanted news popups, bloatware, social apps, games, or any non-banking apps they dislike.
- **Phone Settings & OS Updates:** Full access is maintained for Android System Updates, Samsung Software Updates (`fotaagent`), Bluetooth pairing, Wi-Fi configuration, display, audio, and device customization.

### 6. Cool Games & Gemini Financial Focus Hub
- **Offline Reflex Game:** Includes a built-in offline focus mini-game accessible directly from the block overlay.
- **Gemini Financial Focus Insights:** On-device background guidance promoting savings discipline without any chat box interface.

---

## Standalone APK Location

The pre-compiled, production-ready Android APK is located in the repository:

```
apk/VaultLock.apk
```

### Installation Steps on Device
1. Transfer `apk/VaultLock.apk` to your Android device via USB, direct download, or local file transfer.
2. Open your device file manager and tap `VaultLock.apk`. Allow **Install unknown apps** if prompted.
3. Launch **VaultLock** and complete the 4-step initial onboarding:
   - Create your **Vault Master PIN**.
   - Create your **Separate In-App PIN** (must not match the Master PIN).
   - Grant **Usage Access** and **Display Over Other Apps**.
   - Activate **Device Administrator** to prevent uninstallation during the 2-year lock.

---

## Separate Repository & Private Release Guide

To create a new, dedicated Git repository with an independent release link—keeping your custom package strictly private without publishing to the Google Play Store or public package registries:

### Step 1: Create a New Separate Repository on GitHub
1. Log in to [GitHub](https://github.com/new).
2. Choose a repository name (e.g. `vaultlock-android-guard`).
3. Select **Private** (recommended to keep your package ID and configuration confidential).
4. Do **not** initialize with a README (this repository already includes a full codebase and README).

### Step 2: Push to Your New Repository
Run the following commands from this project directory:

```bash
# Verify the current branch is main
git branch -M main

# Add all files (build outputs and cache are automatically excluded by .gitignore)
git add .
git commit -m "Release v4.0.0: VaultLock with Auto-Learning Banking Portal Blocker & External Browser Guard"

# Link to your new repository (replace with your GitHub username and repository name)
git remote add origin https://github.com/<YOUR_GITHUB_USERNAME>/<YOUR_REPOSITORY_NAME>.git

# Push to your new repository
git push -u origin main
```

### Step 3: Create a Release and Generate Direct Download Link
1. Navigate to your new GitHub repository: `https://github.com/<YOUR_GITHUB_USERNAME>/<YOUR_REPOSITORY_NAME>`.
2. Click **Releases** on the right sidebar, then click **Draft a new release**.
3. Choose a tag version: `v4.0.0` (create tag on publish).
4. Release title: `VaultLock v4.0.0 - 2-Year Auto-Learning Anti-Banking Shield`.
5. Under **Attach binaries by dropping them here or selecting them**, upload:
   - `apk/VaultLock.apk`
6. Click **Publish release**.

Your permanent, separate direct release download link will be:
```
https://github.com/<YOUR_GITHUB_USERNAME>/<YOUR_REPOSITORY_NAME>/releases/download/v4.0.0/VaultLock.apk
```

### Keeping Your Package Private (No Public Store Release)
- **Do NOT publish to Google Play Console or Samsung Galaxy Store:** This app is designed for direct standalone sideloading.
- Keeping your repository **Private** ensures your package namespace (`com.aistudio.vaultlock.mkrxqp`) and security rules remain completely private to you.

---

## Building from Source

### Prerequisites
- JDK 17 or higher
- Android SDK 35 (Platform Tools, Build Tools 35.0.0)

### Compile Debug APK
```bash
gradle :app:assembleDebug
```
The compiled APK will be output to:
```
app/build/outputs/apk/debug/app-debug.apk
```

### Run Unit and Robolectric Tests
```bash
gradle :app:testDebugUnitTest
```

All 33 test tasks execute locally without requiring an active Android emulator or physical device.

---

## Architecture Overview

```
app/src/main/java/com/example/
├── MainActivity.kt                  # Compose root and navigation coordinator
├── blocker/
│   ├── BlockerMonitorService.kt     # Foreground service enforcing app and uninstaller blocks
│   ├── BlockedOverlayActivity.kt    # Lock shield overlay & redirection to Games Hub
│   ├── LinkGuardActivity.kt         # HTTP/HTTPS external link router and portal blocker
│   ├── WebBlockFilter.kt            # URL normalization, keyword filter & canonical portal parser
│   ├── BootCompletedReceiver.kt     # Auto-start guard on device reboot
│   └── PackageInstallReceiver.kt    # Real-time inspection of newly installed apps
├── data/
│   ├── db/                          # Room persistence (Audit events & blocked apps)
│   └── repository/
│       └── VaultRepository.kt       # Unified state, portal auto-learning & PIN verification
├── security/
│   ├── SecurityPrefs.kt             # Cryptographic configuration and learned portal storage
│   ├── PinHasher.kt                 # PBKDF2WithHmacSHA256 password hashing
│   └── BlockerDeviceAdminReceiver.kt# Device admin receiver blocking uninstallation
└── ui/
    ├── screens/
    │   ├── VaultDashboardScreen.kt  # 2-Year lock timer, status & quick controls
    │   ├── BlockedAppsScreen.kt     # Learned portals list, manual portal adder & app manager
    │   ├── SecurityCenterScreen.kt  # PIN management & protection layer toggles
    │   ├── GamesAndGeminiHubScreen.kt # Reflex training game & Gemini focus engine
    │   └── PinSetupScreen.kt        # 4-step onboarding and separate PIN setup
    └── theme/                       # Material 3 colors, typography, and shapes
```

---

## License
Confidential and proprietary. Built for personal commitment and financial discipline.
