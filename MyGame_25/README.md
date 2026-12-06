# My Game

jMonkeyEngine 3.10.0-stable, Java 25 source and bytecode compatibility.

`app` contains shared game code. Put models, textures, and sounds under
`game-assets/src/main/assets/` and refer to them by their relative asset paths.
Each `platform-*` module contains its launcher and platform configuration.

## Prerequisites

Use a compatible host JDK to start the Gradle wrapper. JDK 21 is the recommended
baseline. Set `JAVA_HOME` and check `./gradlew --version` on macOS/Linux or
`.\gradlew.bat --version` in PowerShell. If you need a JDK, use a verified
[Temurin 21 archive](https://adoptium.net/temurin/releases/?version=21).
Once Gradle starts, it uses JDK 25 for compilation and
desktop development runs. Foojay provisions that JDK when it is missing.

## Java formatting

Run `./gradlew spotlessApply` after editing Java sources or tests, then
`./gradlew spotlessCheck` to verify formatting. In PowerShell, use
`.\gradlew.bat` for both commands. Gradle and the recommended VS Code Java
extension use the [jMonkeyEngine formatter profile](.vscode/JME_style.xml).
Open the project root in VS Code and use **Format Document** to format the current file.

## Desktop

Use `./gradlew :platform-desktop:run` on macOS/Linux and
`.\gradlew.bat :platform-desktop:run` on Windows.

Import the Gradle project and debug `DesktopLauncher` in your IDE. Gradle puts
`game-assets/src/main/assets/` directly on the development runtime classpath.
Saved edits are available on the next launch. Desktop distributions use the
split asset JARs.

Use `:app:jar :platform-desktop:jar` for JVM artifacts on any of these hosts.
Use `:platform-desktop:installDist` or `:platform-desktop:distZip` on the target OS
for a distribution. Launch these distributions with Java 25.
The macOS launcher sets `-XstartOnFirstThread`. Linux playtests
on Windows can use a WSL 2 distribution with working WSLg.

To build and test the Windows launcher from x86-64 Linux, run
`./gradlew :platform-desktop:runWithProton`. The task downloads UMU Launcher and
the matching Windows Java runtime and verifies their SHA-256 hashes. It uses
an isolated prefix under `platform-desktop/build/proton`. Install the
[UMU host dependencies](https://github.com/Open-Wine-Components/umu-launcher#requirements)
and run it in a graphical session. The first run may also download Proton and
the Steam runtime.


### Desktop release

```sh
./gradlew :platform-desktop:releaseDesktop -PjmeReleaseProfile=standalone -PjmeReleaseTarget=linux-x64
./gradlew :platform-desktop:releaseDesktop -PjmeReleaseProfile=steam -PjmeReleaseTarget=windows-x64
```

Replace `./gradlew` with `.\gradlew.bat` in PowerShell. Output goes to
`platform-desktop/build/releases/<profile>/<target>/`. JavaPackager 2.0 bundles Temurin 25.
Choose `windows-x64`, `linux-x64`, `linux-arm64`, `macos-x64`, or `macos-arm64`
for an enabled desktop platform. Standalone also offers `linux-proton-x64`
when Windows is enabled. Run the game-named launcher for standalone Linux
exports. For example, `My Game` uses `./my-game`. The export includes verified
UMU and Steam Linux Runtime archives, plus GE-Proton for the Proton target.
The launcher unpacks them locally on first launch using Python 3.10 or later
and `tar` with XZ and gzip support. Steam uses the platform's generated
executable and its own selected runtime.

The launcher enables compact object headers and leaves heap sizing adaptive.
Use `-PjmeReleaseXms=256m` and `-PjmeReleaseXmx=2g` to set measured heap sizes,
or `-PjmeReleaseMaxRamPercentage=20` to set a percentage-based maximum.
The player can override JVM settings with `PACKAGER_JVM_OPTIONS`.

`:platform-desktop:stageDesktopRelease` prepares the inputs without packaging.
Desktop game data is split into deterministic JARs by directory, separate
from the game's code. Keep `jmeAssetBuckets` and asset paths stable between
patch releases. Read the [release guide](https://github.com/jMonkeyEngine/jme-initializer/blob/master/skills/jmonkeyengine/references/release.md)
for signing, native libraries, and Steam deployment.




## Community modules

Repositories are centralized in `settings.gradle.kts`; published artifacts, runtime dependencies,
and engine exclusions are in `app/build.gradle.kts`. Original Library snippets are retained under
`gradle/library-snippets/` as non-executable references. GitHub Packages reads
`GITHUB_PACKAGES_USERNAME` and `GITHUB_PACKAGES_TOKEN` from the environment when required.



[Support jMonkeyEngine](https://jmonkeyengine.org/donate/) and the module authors through their project pages.

## GitHub Actions game builds

Push the generated project, including its `.github` directory, to GitHub. **Build game packages** runs on branch pushes, pull requests, manual runs and published releases. It discovers the enabled launcher projects and registered Gradle tasks on each run. A disabled target is skipped. A build or signing failure on an enabled target fails the workflow.

Download the archives from the workflow run. Publishing a GitHub Release builds the tagged revision and attaches its packages after the enabled builds succeed. Filenames start with the game's title from `jmeGameTitle` in `gradle.properties`, followed by the target. For example, `Canopy Run` produces names such as `Canopy-Run-linux-arm64.AppImage`. The publishing job needs repository contents write permission.

Desktop builds use the standalone profile and bundle a Java runtime. Enabling Windows produces a Windows x64 ZIP plus a `linux-proton-x64.AppImage` and a `linux-proton-x64.tar.gz` for Linux x64 players. Both Proton packages include the Windows Java runtime, GE-Proton, UMU and the Steam Linux Runtime. They are built even when native Linux is disabled. macOS produces app ZIPs for Intel and Apple Silicon.

Enabling native Linux produces a tarball and an AppImage for each of x64 and ARM64. The tarball uses the bundled Steam Linux Runtime. The AppImage uses the host's Linux graphics stack and includes the game's native launcher, Java runtime and separate asset JARs. Download the AppImage for your architecture, mark it executable with `chmod +x`, then launch it. For updates that replace individual asset JARs, distribute the unpacked tarball or Steam depot.

macOS builds use ad-hoc signing by default. For Developer ID signing on published releases, set Actions secrets `MACOS_CERTIFICATE_P12` (base64 Developer ID Application certificate and private key) and `MACOS_CERTIFICATE_PASSWORD`. To notarize the signed app, also set the secret `MACOS_NOTARY_KEY_P8` (the complete multiline App Store Connect team API private key) and Actions variables `MACOS_NOTARY_KEY_ID` and `MACOS_NOTARY_ISSUER`. CI submits the app to Apple, waits for acceptance and staples the ticket before creating the final ZIP. [Apple notarization guide](https://developer.apple.com/documentation/security/notarizing-macos-software-before-distribution)
