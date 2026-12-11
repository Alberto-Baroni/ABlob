# ABlob - Azure Blob Storage Client for Android

[![Platform](https://img.shields.io/badge/platform-Android-3DDC84.svg?style=flat-circle&logo=android)](https://developer.android.com)
[![Kotlin Version](https://img.shields.io/badge/kotlin-2.0.0-blue.svg?style=flat-circle&logo=kotlin)](https://kotlinlang.org)
[![Gradle Version](https://img.shields.io/badge/gradle-9.6.1-green.svg?style=flat-circle&logo=gradle)](https://gradle.org)
[![AGP Version](https://img.shields.io/badge/AGP-9.2.0-orange.svg?style=flat-circle)](https://developer.android.com/studio/releases/gradle-plugin)
[![License](https://img.shields.io/badge/License-Apache_2.0-blue.svg)](LICENSE)

> [!NOTE]
> **100% AI Generated**: This project and the entire application source code have been entirely designed, implemented, refined, and documented by the Gemini AI coding assistant, following strict human specifications.

**ABlob** is a lightweight, elegant, and highly secure Android application designed to browse, search, view, and download files stored in Azure Blob Storage. It is built entirely in **Kotlin** using **Jetpack Compose** and follows modern Android development best practices.

![ABlob screenshot](https://github.com/Alberto-Baroni/ABlob/blob/main/store-assets/screenshots/anteprima.jpg)

To maintain a minimal application size and ensure compatibility with the Android runtime, ABlob uses a custom-tailored lightweight OkHttp connection wrapper. This bypasses the heavy Project Reactor and Netty dependencies of the official server-side Azure Java SDK.

---

## Key Features

- 🔐 **Secure Credential Storage**: Account keys and SAS tokens are encrypted with **AES-256 GCM** and saved in `EncryptedSharedPreferences` backed by the Android Keystore. Entra tokens are managed by MSAL; client secrets are not used.
- ☝️ **Biometric Authentication**: Access the application passwordlessly using standard Android fingerprint and face recognition.
- 🌐 **Flexible Connections**: Connect to containers via:
  - **Shared Key**: Computes standard Azure canonical header signatures signed with HMAC-SHA256.
  - **SAS Token**: Connects directly via Shared Access Signature query parameters.
  - **Microsoft Entra ID**: Interactive Microsoft sign-in in the system browser using MSAL and Authorization Code with PKCE. Each user supplies their own tenant, public-client application ID and storage connection. No client secret is requested or stored; MSAL manages the token cache and silent renewal. See [Entra setup](ENTRA_SETUP.md).
- 📁 **Virtual Folder Navigation & Creation**: Seamlessly browse nested virtual directories in the storage container, with interactive breadcrumbs navigation. Create new virtual folders directly from the app (using 0-byte placeholder block blobs).
- ⭐ **Bookmarks & Favorites**: Star folders, files, or images and view them inside a dedicated **Preferiti** tab for instant access.
- 🔍 **Search Terms Highlighting**: Matching characters from search queries are automatically highlighted yellow in list rows and gallery cards.
- ✏️ **Item Renaming**: Seamlessly rename files and virtual folders directly from the UI (copy-and-delete backend automation).
- 🗑️ **Item Deletion (Conditional)**: Delete files and folders directly from the interface. Folder deletion enforces a safety rule: a folder can only be deleted if it is empty.
- 📄 **Paginated Lists**: Lists documents and folders exactly **10 at a time** using continuation tokens (`NextMarker`) to keep network payloads small.
- 👁️ **Internal Document Viewer**: View `.pdf` files (rendered natively page-by-page), `.txt` files, and `.json` files (beautifully formatted and syntax-highlighted) internally with full support for text selection.
- 🔍 **Text Size Controls (A+ / A-)**: Zoom and scale monospace fonts and line heights dynamically from 80% to 200% inside the text/JSON document viewer.
- 📖 **PDF Page Jumping**: Bottom navigation bar inside the PDF viewer tracks scroll visibility, displaying the current page index and allowing scroll-jumping to any page.
- 📤 **Progress Percentages (%) & Multi-Upload**: View real-time progress percentages when uploading/downloading. Supports selecting and uploading multiple files sequentially. Existing destination files are skipped without overwriting; the summary counts successful, failed and skipped uploads.
- **Paged search**: Search filters loaded files. Load more remains available in all tabs, including when the current page has no matches.
- **Connection-specific favorites**: Favorites are stored per storage account and container. Legacy favorites must be selected again because their original container was not recorded. Saving a connection resets folder navigation to its root.
- 🌐 **External App Redirection**: Delegate unsupported file extensions (e.g. `.docx`, `.zip`) to external apps using secure `FileProvider` intents.
- 🖼️ **Image Gallery**: View photos as a grid gallery loaded asynchronously using Coil. Click on any thumbnail to open a fullscreen lightbox with smooth **pinch-to-zoom** and panning capabilities.
- 🎨 **Theme Toggle & AI Branding**: Manually switch between System, Light, and Dark themes. Integrates a modern 3D liquid gradient logo designed by AI.
- 💾 **Optimized Image Caching**: Image RAM cache is capped at **15%** of available memory and the disk cache is restricted to **50MB** inside Android's temporary `cacheDir` directory (allowing OS-level cleaning if disk space is low) to prevent excessive footprint.
- 📥 **Scoped Storage Downloads**: Stream files directly to the public device `Downloads` directory without requiring runtime storage permissions.
- ⚙️ **Connection Management**: Easily update credentials, toggle biometrics, or disconnect account profiles from the settings panel.

---

## Technical Stack

- **UI & Layout**: Jetpack Compose, Compose Navigation3, Material 3 components.
- **Asynchronous Flow**: Kotlin Coroutines & Flow.
- **Image Loading**: Coil Compose.
- **Network Core**: OkHttp 4.12.0.
- **Security & Biometrics**: AndroidX Security Crypto 1.1.0, AndroidX Biometrics 1.1.0.
- **Parser**: XML Pull Parser (native to Android runtime).
- **Target Specifications**: Minimum SDK `24`, Compile/Target SDK `36` (Android 16), Gradle `9.6.1`.

---

## Architecture Overview

The codebase is organized cleanly into modular layers:

```text
com.example.ablob
│
├── data
│   ├── AzureBlobModels.kt    # Schemas for configs, items, and auth types
│   ├── SecurityManager.kt    # Keystore encryption & biometrics logic
│   └── AzureBlobClient.kt    # HTTP Interceptors, OAuth token fetcher, and XML parsing
│
├── ui
│   ├── login                 # Connection and configuration setup screen
│   ├── browser               # Directory tree, document list, gallery, and zoom lightbox
│   └── settings              # App preferences, credential manager, and biometric toggle
│
├── MainActivity.kt           # FragmentActivity binding lifecycle and custom Coil ImageLoader
└── Navigation.kt             # Navigation3 routes graph (Splash, Login, Browser, Settings)
```

---

## Getting Started

### Prerequisites

- Android Studio Koala / Ladybug or newer.
- Android SDK 36 (Android 16) tools installed.
- A physical device or emulator running API level 24 or higher.

### Gradle Configuration

The project utilizes the **Gradle Daemon Toolchain** to automatically locate or download the correct JDK requirements:
- Check the configuration at [gradle-daemon-jvm.properties](file:///d:/Alberto/SVILUPPO/ABlob/gradle/gradle-daemon-jvm.properties).

### Building from Source

To compile the application debug APK, execute the following command in the root directory:

```bash
./gradlew assembleDebug
```

To run unit tests:

```bash
./gradlew test
```

## License

ABlob is licensed under the [Apache License 2.0](LICENSE).
