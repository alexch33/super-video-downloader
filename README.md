# Android Video and Audio Downloader app with browser, player and custom downloaders

## Disclaimer

This project was created for research and educational purposes to explore the downloading of a wide variety of video formats and stream types. The developer does not take any responsibility for illegal actions performed by users of this application.

Recommended way to get the app: **[Download from F-Droid](https://f-droid.org/packages/com.myAllVideoBrowser)**.  
It is published as a **[reproducible build](https://verification.f-droid.org/packages/com.myAllVideoBrowser/)**; F-Droid verifies that the source code matches both their binary and the APK in this repository's [Releases](https://github.com/alexch33/super-video-downloader/releases).

[![F-Droid](https://img.shields.io/f-droid/v/com.myAllVideoBrowser?color=b4eb12&label=F-Droid&logo=fdroid&logoColor=1f78d2)](https://f-droid.org/packages/com.myAllVideoBrowser)
[![Google Play](https://img.shields.io/badge/Google%20Play-Get%20it%20on-green?logo=google-play&logoColor=white)](https://play.google.com/store/apps/details?id=com.myAllVideoBrowser)

<table width="100%">
  <tr>
    <td align="center" width="50%">
      <a href="https://f-droid.org/packages/com.myAllVideoBrowser">
        <img src="https://f-droid.org/badge/get-it-on.png" alt="Get it on F-Droid" height="128">
      </a>
    </td>
    <td align="center" width="50%">
      <a href="https://play.google.com/store/apps/details?id=com.myAllVideoBrowser">
        <img src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png" alt="Get it on Google Play" height="100">
      </a>
    </td>
  </tr>
</table>

# Developer Support. Donations.
**If you like this app, support developer by donating to the address below.**

**Donations state can be found [here](https://www.blockchain.com/explorer/addresses/btc/bc1q97xgwurjf2p5at9kzm96fkxymf3rh6gfmfq8fj).**
*(This is overall amount for app's lifetime)*

| Type | Address |
| :--- | :--- |
| <img src="https://en.bitcoin.it/w/images/en/2/29/BC_Logo_.png" alt="Bitcoin" width="50"/> | `bc1q97xgwurjf2p5at9kzm96fkxymf3rh6gfmfq8fj` |

## Features

- **Extensive Site Support**: Download videos from YouTube, Facebook, Twitter, Instagram, Dailymotion, Vimeo, and over [1000 other sites](http://rg3.github.io/youtube-dl/supportedsites.html).
- **Advanced Stream Interception**: Intercepts and downloads complex stream types like HLS (`.m3u8`) and DASH (`.mpd`), in addition to standard `.mp4` video streams.
- **Live Stream Downloader**: Capture and save live video streams and live audio (e.g., radio) broadcasts as they happen.
- **High-Performance AdBlocker**: Integrated Rust-based ad-blocking engine for a cleaner browsing experience.
- **Full-Featured Browser**: A built-in browser to easily find content, with support for history, bookmarks, and cookies.
- **Powerful Download Manager**: Manages all your download tasks in the background.
- **Offline Playback**: Play downloaded videos and audio offline with the integrated player.
- **Advanced Networking**:
  - **Proxy Chaining**: Route your traffic through multiple proxies (`HTTP`, `SOCKS`) for enhanced privacy.
  - **Encrypted DNS**: Secure your DNS queries with **DNS-over-HTTPS (DoH)** and **DNS-over-TLS (DoT)**, supporting standard and encrypted `sdns://` URLs.

Thanks
to [@cuongpm](https://github.com/cuongpm), [@yausername](https://github.com/yausername) and [@JunkFood02](https://github.com/JunkFood02)

Inspired from [cuongpm/youtube-dl-android](https://github.com/cuongpm/youtube-dl-android)

## Screenshots

<img src="screenshots/screenshot_1.png" width="170"> <img src="screenshots/screenshot_2.png" width="170"> <img src="screenshots/screenshot_3.png" width="170"> <img src="screenshots/screenshot_4.png" width="170">
<img src="screenshots/screenshot_5.png" width="170"> <img src="screenshots/screenshot_6.png" width="170"> <img src="screenshots/screenshot_7.png" width="170"> <img src="screenshots/screenshot_8.png" width="520">

## Translations

Please help with translations using [Weblate](https://toolate.othing.xyz/projects/super-video-downloader/).

<a href="https://toolate.othing.xyz/projects/super-video-downloader/">
<img alt="Translation status" src="https://toolate.othing.xyz/widget/super-video-downloader/multi-auto.svg"/>
</a>

## Major technologies

- **Language**: Kotlin first
- **Architecture**: MVVM (ViewModel, LiveData) with Repository Pattern
- **UI**: Android Views with DataBinding
- **Dependency Injection**: Dagger 2
- **Concurrency**: Coroutines & RxJava
- **Database**: Room
- **Networking**: OkHttp, libv2ray (Go)
- **AdBlocker**: adblock-rust (Rust)

# How to run
A compact set of copy-paste commands to build the app on different OSes.

### Prerequisites

To build this project, you need the following tools installed:
1. **JDK 21**
2. **Android SDK & NDK** (r29 recommended)
3. **Go 1.27.0** (for networking components)
4. **Rust**:
    - **Linux/macOS**: `curl --proto '=https' --tlsv1.2 -sSf https://sh.rustup.rs | sh`
    - **Windows**: Download and run `rustup-init.exe` from [rustup.rs](https://rustup.rs/)
5. **C/C++ Build Tools**:
   - **Linux**: `sudo apt install build-essential`
   - **macOS**: `xcode-select --install`
   - **Windows**: Install [Visual Studio Build Tools](https://visualstudio.microsoft.com/visual-cpp-build-tools/) (Select "Desktop development with C++")
     also
       ensure the following individual components are checked:
       ◦
       MSVC v143 - VS 2022 C++ x64/x86 build tools (or latest)
       ◦
       Windows 11 SDK (or Windows 10 SDK)

### Build Commands

- Initialize Git Submodules (Required after first clone):
```bash
git submodule update --init --recursive
```

- Build debug APK (macOS / Linux):

```bash
# from repository root
./gradlew :app:assembleDebug
```

- Build release APK (macOS / Linux):

```bash
# from repository root
./gradlew :app:assembleRelease
```

- Build debug APK (Windows CMD/PowerShell):

```powershell
# from repository root (PowerShell)
.\\gradlew.bat :app:assembleDebug
```

- Build Go dependencies only:

```bash
./gradlew :app:buildAllGoLibraries
```

- Build Rust AdBlocker only:

```bash
./gradlew :app:buildRustAdblock
```

- Clean build artifacts:

```bash
./gradlew clean
```

- If `go` is not on PATH, override the detected `go` binary:

```bash
# macOS / Linux
export GO_EXECUTABLE=/opt/homebrew/bin/go
./gradlew :app:buildAllGoLibraries

# Or pass as Gradle property
./gradlew -PGO_EXECUTABLE=/opt/homebrew/bin/go :app:buildAllGoLibraries
```

## License

This package is licensed under the [LICENSE](./LICENSE) for details.
