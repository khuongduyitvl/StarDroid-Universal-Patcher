# StarDroid Universal Patcher

## V2.2.8 Official - StarDroid 1.9.81

[Download V2.2.8 Official](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.8) · [Upstream release and source](https://github.com/kinopiowarrior/StarDroid/releases/tag/v1.9.81) · [Player guide](https://github.com/kinopiowarrior/StarDroid/blob/v1.9.81/docs/PLAYER-GUIDE.md)

- Both engines use the [upstream Supply HUD fix](https://github.com/kinopiowarrior/StarDroid/issues/33). Unlimited supply shows your main race and any additional race using or providing supply.
- **Radio Free Zerg** requires music from your game installation. Check **App Options → Installed content**. If needed, import your original `BroodWar.mpq` or a complete Remastered installation containing the track. Play Zerg in single-player Brood War and select **Miscellaneous → Cheats → Radio Free Zerg**, or type `radio free zerg`.
- Extended Single Player retains the 10,000-unit option and the reversible Reveal Map switch across saves. Original Mode uses the upstream multiplayer engine.
- ARM64-v8a and x86_64. Patcher versionCode 18, game versionCode 266, signed catalog sequence 13.

Install the Patcher update and choose **Apply Patch & Install**. Keep your existing patched installation when the signing certificate matches.

| APK | SHA-256 |
| --- | --- |
| Patcher | `967AAF66CE35482E9D231CA67F5C89B2F2FE2CFB3128F7E3ECA0769A1E34FD14` |
| Game | `CF12C7CBA5861D0C273A47F0F28A95704191B49D13948E2129743EE3DD6A7BF7` |

An unofficial Android patcher for StarDroid, providing optional extended single-player capacity while preserving the original multiplayer engine.

**Status: V2.2.8 Stable for StarDroid 1.9.81. Upstream fork permission was reported by the maintainer; third-party license terms apply.**

## What's new in V2.2

- Clean installation guidance for official APKs with a different signer; back up and verify data before uninstalling.
- Same-signer patched updates retain application data in tested scenarios.
- Unified Windows builder with release verification, rebuild and catalog approval checks.
- Historical V2.2 baseline: catalog sequence 3 (game versionCode 222).

## Inherited V2.1 features

- Automatic switching between Original Mode and Extended Single Player without manually closing the app.
- Signed update catalogs with offline installation and HTTPS payload retrieval.
- Integrated build pipeline for the currently supported upstream release.
- Updated launcher icon and production patcher.

## Features

- No root required.
- Original multiplayer and LAN mode with original engine limits.
- Extended single-player Melee unit capacity: 1,700 / 3,400 / 5,000 / 7,500 / 10,000.
- Configurable Melee supply: 200 or 400.
- Save, load and replay support, with separate extended-mode data.
- RSA-signed catalogs, SHA-256 payload verification and APK signing certificate checks.

## Dual Engine architecture

| Original Mode | Extended Single Player |
| --- | --- |
| Original `libopenbw.so` | Modified `libopenbw_sp.so` |
| Original unit and supply limits | Configurable extended capacity |
| Original multiplayer / LAN | Single-player only |

The two engines use separate Android processes and an exclusive session lock. The launcher shuts down the active engine before starting the other. Extended multiplayer is intentionally excluded.

## Compatibility and installation

- Supported upstream release for V2.2.8: StarDroid 1.9.81. See previous release notes for older versions.
- Patcher minimum Android version: 8.0 (API 26); actual game compatibility depends on the device.
- Tested on Sharp Aquos Sense 7 Plus, Android 14, Snapdragon 695 / Adreno 619.

The patcher (`org.stardroid.patcher`) is a separate application. The modified game retains the original package name (`org.openbw.androidtest`) but uses a different signing certificate. Android rejects an in-place installation over the official APK; the two game builds cannot currently coexist. Back up game data before considering any replacement. Do not uninstall the official game merely to try this patch without a verified backup.

After verifying a backup and resolving any signature mismatch, the intended workflow is to install the patcher, select **APPLY PATCH & INSTALL**, approve Android's installation prompt, then select **OPEN STARDROID**. A complete backup of private application data is not guaranteed.

## Download and installation guide

[Current stable release v2.2.8](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.8)

For V2.2.8, Android users download `StarDroid-Universal-Patcher-V2.2.8.apk` from the release above. Verify the APK against SHA256SUMS.txt before installing.

V2.2.8 Patcher APK SHA-256: 967AAF66CE35482E9D231CA67F5C89B2F2FE2CFB3128F7E3ECA0769A1E34FD14.

1. Install the patcher and open it.
2. Leave the catalog URL empty for the embedded offline payload.
3. Select **APPLY PATCH & INSTALL**.
4. If the official game is installed, follow the signature mismatch instructions. Export supported profile/save data and verify your backup before uninstalling the official game. Do not proceed if important data cannot be backed up.
5. After uninstalling the incompatible official APK, install the patched game using the patcher and approve Android's installation prompt.
6. Restore supported backed-up data if needed, select **OPEN STARDROID**, and choose Original Mode or Extended Single Player.

For a compatible existing patched installation, approve the same-signer update without uninstalling. On a device without StarDroid, install the payload directly. Official APK updates cannot overwrite the independently signed patched game.

## Update mechanism

V1 installed a fixed prebuilt payload. V2 introduced signed catalogs and compatible payload updates. V2.1 integrates engine switching into the build pipeline.

The patcher installs a verified, prebuilt signed APK; it does not patch arbitrary upstream APKs directly on the phone. A new upstream release must be processed and tested by the builder before a new catalog can be issued. The V2.2.8 build targets upstream v1.9.81; other releases require review. APK signing and gameplay validation remain mandatory. Future upstream compatibility is not guaranteed.

## Earlier validation

These results cover earlier builds.

| Test suite | Result |
| --- | --- |
| Integrated gameplay and engine switching | 9/9 PASS |
| Local HTTPS update (test CA build) | 6/6 PASS |
| Production patcher and offline installation | 6/6 PASS |
| Total | 21/21 PASS |

V2.2 additional maintainer-reported tests: update and clean installation 12/12, rebuild gameplay 8/8, catalog security 3/3, RSA signing 3/3, and rejection of a non-increasing versionCode. These are functional tests, not independent benchmarks. Full new-version catalog issuance remains untested.

The production patcher uses standard Android TLS trust. The HTTPS test used a private local server and a test-specific CA; a production update endpoint has not been validated.

## Known limitations

- No extended multiplayer support or extended-limit multiplayer synchronization benchmarks.
- The 10,000-unit setting is an engine capacity, not proof that 10,000 simultaneously active units run smoothly.
- Remastered graphics performance, FPS, memory consumption and sustained high-unit-count performance have not been systematically benchmarked.
- Extended capacity selection in Campaign and UMS remains unverified.
- Upstream releases newer than 1.9.81 and x86_64 gameplay have not been independently validated.

## Credits

- [StarDroid](https://github.com/kinopiowarrior/StarDroid) and its contributors.
- OpenBW contributors.
- Blizzard Entertainment, creator of StarCraft.

## Disclaimer and distribution

This is an independent, unofficial project, not endorsed by the original StarDroid developers or Blizzard Entertainment. Users must supply legally obtained game assets.

The upstream author has consented to a fork. Applicable third-party licensing and redistribution requirements remain the responsibility of the distributor. No blanket license is asserted for upstream code.

## Previous releases

## V2.2.7 Official - StarDroid 1.9.80

- Upstream v1.9.80 terrain-edge and scenery/fog rendering updates.
- Extended Single Player (10K): corrected Cheat Supply HUD and reversible Reveal Map, including save/load state and recovery of legacy orphaned full-map views.
- Older lost observation history or previously altered exploration flags cannot be reconstructed.
- Original Mode native engine and multiplayer remain unchanged; ARM64-v8a and x86_64; Patcher versionCode 17, game versionCode 265, signed catalog sequence 12.
- Maintainer-reported tests: CheatFix candidate 14/14 and Reveal Save Fix regression 6/6 (separate test runs).
- Dual GitHub manual update checker. Update Patcher first, then select Apply Patch & Install; do not uninstall a same-signer patched installation.

[Download V2.2.7 Official](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.7)

Patcher SHA-256: 697D23711D2A66D4D52D93CF3B84CC3CA00890E32BDA5D40F2E6B5100E8A5153
Game SHA-256: C2D816B941E143CA7B287AEB3DB243D1AC1D465F4D85B652042AF28CACD797D1

[Original StarDroid 1.9.80 source and release](https://github.com/kinopiowarrior/StarDroid/releases/tag/v1.9.80) · [Upstream Cheat Supply HUD report #33](https://github.com/kinopiowarrior/StarDroid/issues/33)

Original StarDroid by ToadWarrior, powered by OpenBW. This is an independent project. Applicable license terms remain in effect. Private Patcher and Builder source is not distributed.

## V2.2.6 Official - StarDroid 1.9.79

- Upstream scenery/fog-edge rendering fix, Original Mode and Extended Singleplayer (10K).
- ARM64-v8a and x86_64; Patcher versionCode 14, game versionCode 262, signed catalog sequence 9.
- Dual GitHub update checker with separate manual update buttons.
- Update Patcher, then select Apply Patch & Install to update the game.
- Maintainer reports candidate testing successful.

[Download V2.2.6 Official](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.6)

Patcher SHA-256: 367C0B44E84103090CC0DCA79DECD61B6D1C86FCA8027522DA996FCB848C74D4
Game SHA-256: BCE10907AB20DC4B4C03C78BB31801AFEE33A4D7644CDBB6DE7920491A0CFC78

[Original StarDroid 1.9.79 source and release](https://github.com/kinopiowarrior/StarDroid/releases/tag/v1.9.79)

Original StarDroid by ToadWarrior, powered by OpenBW. Applicable license terms remain in effect. Private Patcher and Builder source is not distributed.

## V2.2.5 Official - Manual Update Edition

- Dual GitHub update checker.
- Installed version, latest version and release date.
- Separate manual updates for Patcher and original StarDroid.
- No automatic downloads or installation.
- Patcher versionCode 13; game versionCode 261; signed catalog sequence 8.
- Bundled StarDroid 1.9.78 Extended 10K, synchronized to V2.2.5.
- APK signing and integrity checks.

[Download V2.2.5 Official](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.5)

Patcher SHA-256: F0EE3A45B7205BE393835D2A40E2676A2F1D77C3193E26295B540BF6E28186D3

[Original StarDroid source](https://github.com/kinopiowarrior/StarDroid/tree/v1.9.78)

Original StarDroid by ToadWarrior, powered by OpenBW.
Applicable license terms remain in effect.

## V2.2.4 Official — StarDroid 1.9.78

- Extended single-player engine capacity: 10,000 units; ARM64-v8a and x86_64 builds.
- Maintainer-reported gameplay 12/12 and Patcher 8/8 PASS. Original APK libraries and assets preserved in game build.
- Game versionCode 260; Patcher versionCode 9; embedded RSA-signed catalog sequence 7.
- Game SHA-256: 9642C0F5FC5FF20008298C1845CB00C9347E710B10350C247A0894EF659D62ED
- Patcher SHA-256: BDBC66DBE2A514A90E5B1EFCD0229BAA2DD3C63F42AB624BFA71D7D769017AD7
- [Official release](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.4). Upstream source: [StarDroid v1.9.78](https://github.com/kinopiowarrior/StarDroid/tree/v1.9.78). Patcher build and packaging source is not included in the current public distribution; applicable license obligations remain.
- Standalone catalog files are not intended for public distribution. Third-party licensing requirements apply.

Earlier release details below are historical.
## V2.2.3 Extended Selection Edition — Stable release

- Extended single-player selection, control groups and multi-Hatchery Larva selection: up to 24 units; updated HUD and extended replay support.
- Original Engine selection remains 12; original multiplayer and six visual modes preserved in maintainer tests.
- Maximum engine capacity: 10,000 units. ARM64 and x86_64 builds completed.
- Maintainer-reported tests: game 13/13 and patcher 8/8 PASS.
- Game versionCode 225 (tested internal RC1 suffix retained), patcher versionCode 8, embedded signed catalog sequence 6.
- Game SHA-256: `46143d40373e01dc75495d128257a87e1ce1336d7e771fddcf8ce3904e62cbfc`.
- Patcher SHA-256: `7420f19c6a1404d4a730ae25aba3d0c68552e8abb7cecf12e0d35ae4788d7128`.

[Previous Stable V2.2.3](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.3). Catalog sequence 6 is embedded in the patcher for offline installation; standalone catalog files are not intended for public distribution. Third-party redistribution rights review remains pending.

## V2.2.2 Visual Edition — Stable release

Developed by **khuongduyitvl** (patcher and modifications). Original StarDroid by ToadWarrior; powered by OpenBW.

- Six background modes: Auto, Terran, Protoss, Zerg, Universe, Classic. Static Canvas graphics without a dark overlay; preferences saved separately in game and patcher.
- Maintainer-reported tests: game 12/12, patcher 8/8 PASS.
- Game versionCode 224, patcher versionCode 7, signed catalog sequence 5. Native libraries and original payload assets verified unchanged during build.
- Supported upstream: 1.9.40. Extended capacity remains single-player only.
- Patcher SHA-256: `a1ae8f379d59ed03c8e3118b3b596d59bce023c839270aa2f97ba2056236b21b`.

[Previous Stable V2.2.2](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.2) — APK and Visual Builder published. Updated Java source snapshot remains pending upload. V2.2.1 is the previous release. Third-party redistribution rights remain under review.

## V2.2.1 Branding Edition — Stable release

Developed by **khuongduyitvl** (original patcher and modifications). Original StarDroid by ToadWarrior; powered by OpenBW.

- Maintainer-reported final functional tests: 10/10 PASS.
- Game versionCode 223; patcher versionCode 6; signed catalog sequence 4.
- Branding and credits added; native libraries and original payload assets verified unchanged during build.
- Supported upstream version remains 1.9.40. Same signing certificate retained.
- V2.2.1 APK SHA-256: `48870fb7321d98a614fcd47cc37e9cbfd4865281994bff4fea5d99dc49d0921c`.

[Download V2.2.1 Stable](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.1). APK and Branding Builder are published; the updated Java source snapshot is pending upload. V2.2.0 remains available as the previous release. Third-party redistribution rights remain under review.
