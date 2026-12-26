# StarDroid Universal Patcher

## V2.3.0 Official - StarDroid 1.9.82

[Download V2.3.0 Official](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.3.0) | [Upstream release and source](https://github.com/kinopiowarrior/StarDroid/releases/tag/v1.9.82)

- Camera fixes from 1.9.82: anchored pinch and mouse zoom, finger re-entry and map edge behavior.
- Optimized idle-worker counting and race classification, with a fresh idle-state check on selection. Separate SCV, Probe and Drone menus; no mixed-race selection.
- Idle-worker camera cycling: one owned worker race uses the main worker button; multiple races use only the corresponding SCV, Probe or Drone sub-button. The main button opens/closes the menu. Repeated presses cycle through live idle workers of that race and wrap around. Group selection is retained.
- Vertically aligned Attack, Move and Worker buttons; green Move and red Attack/Attack Move targeting.
- Map-wide same-type production building selection and group production/rally; separate Hatchery, Lair and Hive groups. Normal resources, supply and queue limits still apply.
- Extended Single Player up to 10,000 units, reversible Reveal Map across saves, Original Mode for multiplayer/LAN, Supply HUD and Radio Free Zerg import support.

Extended additions are single-player only. Enable **Double tap selects same type** in Controls for production groups. Update the Patcher and choose **Apply Patch & Install** without uninstalling a compatible same-signer installation.

Patcher versionCode 20, game versionCode 268, catalog sequence 15. ARM64-v8a and x86_64. Maintainer-approved device test prior to publication. Existing V2.3.0 users should manually download and install both replacement APKs in place; the version number is unchanged.

| APK | SHA-256 |
| --- | --- |
| [StarDroid-Universal-Patcher-V2.3.0.apk](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/download/v2.3.0/StarDroid-Universal-Patcher-V2.3.0.apk) | 3808c7d3eb1d363394d47a6aeb24a11a96a81599f0c393629b6b24b44d6d6b19 |
| [StarDroid-1.9.82-V2.3.0-Signed.apk](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/download/v2.3.0/StarDroid-1.9.82-V2.3.0-Signed.apk) | 86a0c942b64873a1153c6e3d2c8cc59a35c0af2b5816012a92bdbe6a7c2a8b6c |

Release assets are limited to the two APKs, checksums and release information. Private Patcher source, signing keys and build scripts are not attached. Applicable license obligations remain in effect.

An unofficial Android patcher for StarDroid, providing optional extended single-player capacity while preserving the original multiplayer engine.

**Status: V2.3.0 Stable for StarDroid 1.9.82. Upstream fork permission was reported by the maintainer; third-party license terms apply.**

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

- Supported upstream release for V2.3.0: StarDroid 1.9.82. See previous release notes for older versions.
- Patcher minimum Android version: 8.0 (API 26); actual game compatibility depends on the device.
- Tested on Sharp Aquos Sense 7 Plus, Android 14, Snapdragon 695 / Adreno 619.

The patcher (`org.stardroid.patcher`) is a separate application. The modified game retains the original package name (`org.openbw.androidtest`) but uses a different signing certificate. Android rejects an in-place installation over the official APK; the two game builds cannot currently coexist. Back up game data before considering any replacement. Do not uninstall the official game merely to try this patch without a verified backup.

After verifying a backup and resolving any signature mismatch, the intended workflow is to install the patcher, select **APPLY PATCH & INSTALL**, approve Android's installation prompt, then select **OPEN STARDROID**. A complete backup of private application data is not guaranteed.

## Download and installation guide

[Current stable release v2.3.0](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.3.0)

For V2.3.0, Android users download `StarDroid-Universal-Patcher-V2.3.0.apk` from the release above. Verify the APK against SHA256SUMS.txt before installing.

V2.3.0 Patcher APK SHA-256: 3808c7d3eb1d363394d47a6aeb24a11a96a81599f0c393629b6b24b44d6d6b19.

1. Install the patcher and open it.
2. Leave the catalog URL empty for the embedded offline payload.
3. Select **APPLY PATCH & INSTALL**.
4. If the official game is installed, follow the signature mismatch instructions. Export supported profile/save data and verify your backup before uninstalling the official game. Do not proceed if important data cannot be backed up.
5. After uninstalling the incompatible official APK, install the patched game using the patcher and approve Android's installation prompt.
6. Restore supported backed-up data if needed, select **OPEN STARDROID**, and choose Original Mode or Extended Single Player.

For a compatible existing patched installation, approve the same-signer update without uninstalling. On a device without StarDroid, install the payload directly. Official APK updates cannot overwrite the independently signed patched game.

## Update mechanism

V1 installed a fixed prebuilt payload. V2 introduced signed catalogs and compatible payload updates. V2.1 integrates engine switching into the build pipeline.

The patcher installs a verified, prebuilt signed APK; it does not patch arbitrary upstream APKs directly on the phone. A new upstream release must be processed and tested by the builder before a new catalog can be issued. The V2.3.0 build targets upstream v1.9.82; other releases require review. APK signing and gameplay validation remain mandatory. Future upstream compatibility is not guaranteed.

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
- Upstream releases newer than 1.9.82 and x86_64 gameplay have not been independently validated.

## Credits

- [StarDroid](https://github.com/kinopiowarrior/StarDroid) and its contributors.
- OpenBW contributors.
- Blizzard Entertainment, creator of StarCraft.

## Disclaimer and distribution

This is an independent, unofficial project, not endorsed by the original StarDroid developers or Blizzard Entertainment. Users must supply legally obtained game assets.

The upstream author has consented to a fork. Applicable third-party licensing and redistribution requirements remain the responsibility of the distributor. No blanket license is asserted for upstream code.

## Previous releases

## V2.2.9 Official - StarDroid 1.9.81

[Download V2.2.9 Official](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.9) · [Upstream release and source](https://github.com/kinopiowarrior/StarDroid/releases/tag/v1.9.81)

- A new left-side idle-worker button selects idle SCVs, Probes or Drones across the map. If you own multiple worker types, the button opens separate race buttons with their own idle counts. Workers from different races are never combined in one selection.
- The three side controls share equal spacing in a vertically centered column, with HUD and minimap clearance.
- Double-tap a completed production building to select every owned building of that same type across the map, including buildings outside the screen. This production group has no separate 12- or 24-building selection cap.
- Issue production and rally commands to the group. Normal prerequisites, power, resources, supply and queue limits still apply. Non-production buildings are excluded.
- Hatchery, Lair and Hive form separate groups. Select Larva collects the larvae linked to the selected buildings. Double-tap again to include newly built structures.
- Move uses a green targeting cursor. Attack and Attack Move use red, including empty ground. Order confirmation feedback follows the same colors. Touch, mouse and gamepad input are supported.
- Extended Single Player retains configurable capacity up to 10,000 units and the reversible Reveal Map setting across saves. Original Mode retains the upstream engine for multiplayer and LAN.
- Retains the upstream Supply HUD fix and Radio Free Zerg support with music imported from your own game installation.

These additions apply to Extended Single Player. Enable **Double tap selects same type** in Controls. A group command requests one unit per eligible building. The xN label reports group size. Select one building to use its individual upgrade, cancellation or lift commands.

| Order | Cursor color |
| --- | --- |
| Move | Green |
| Attack / Attack Move | Red |

Maintainer-reported Android testing passed. Patcher versionCode 19, game versionCode 267, catalog sequence 14. Release date 2026-12-21 (Vietnam).

Install the Patcher update and choose **Apply Patch & Install**. Keep an existing same-signer patched installation. If replacing the V2.2.9 test build, install the Official signed game APK in place.

| APK | SHA-256 |
| --- | --- |
| [StarDroid-Universal-Patcher-V2.2.9.apk](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/download/v2.2.9/StarDroid-Universal-Patcher-V2.2.9.apk) | `a1a63dbcd097b801db8da959f4745ed474d0328ca11d96e9d3d733d7cf5f1943` |
| [StarDroid-1.9.81-V2.2.9-Signed.apk](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/download/v2.2.9/StarDroid-1.9.81-V2.2.9-Signed.apk) | `5b78fcde14eebc9113695441290318c54e095cca211331e9ae59b2369726e80e` |

Release assets include only APKs, checksums and release information. Private Patcher and build sources remain private.

## V2.2.8 Official - StarDroid 1.9.81

Upstream Supply HUD fix, Radio Free Zerg import support and the Extended Reveal Map save fix. Patcher versionCode 18, game versionCode 266, signed catalog sequence 13.

[Download V2.2.8 Official](https://github.com/khuongduyitvl/StarDroid-Universal-Patcher/releases/tag/v2.2.8)

Patcher SHA-256 `967AAF66CE35482E9D231CA67F5C89B2F2FE2CFB3128F7E3ECA0769A1E34FD14`.
Game SHA-256 `CF12C7CBA5861D0C273A47F0F28A95704191B49D13948E2129743EE3DD6A7BF7`.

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
