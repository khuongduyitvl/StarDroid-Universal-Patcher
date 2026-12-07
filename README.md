# StarDroid Universal Patcher V2.1

An unofficial Android patcher for StarDroid 1.9.40, providing optional extended single-player capacity while preserving the original multiplayer engine.

**Status: Private review build — public distribution pending upstream approval and licensing review.**

## What's new in V2.1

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

The two engines use separate Android processes and an exclusive session lock. V2.1 shuts down the active engine before launching the other. Extended multiplayer is intentionally excluded.

## Compatibility and installation

- Supported upstream release: StarDroid 1.9.40.
- Patcher minimum Android version: 8.0 (API 26); actual game compatibility depends on the device.
- Tested on Sharp Aquos Sense 7 Plus, Android 14, Snapdragon 695 / Adreno 619.

The patcher (`org.stardroid.patcher`) is a separate application. The modified game retains the original package name (`org.openbw.androidtest`) but uses a different signing certificate. Android rejects an in-place installation over the official APK; the two game builds cannot currently coexist. Back up game data before considering any replacement. Do not uninstall the official game merely to try this patch without a verified backup.

Once distribution is authorized, the intended workflow is to install the patcher, select **APPLY PATCH & INSTALL**, approve Android's installation prompt, then select **OPEN STARDROID**. No public download is offered at this stage.

## Update mechanism

V1 installed a fixed prebuilt payload. V2 introduced signed catalogs and compatible payload updates. V2.1 integrates engine switching into the build pipeline.

The patcher installs a verified, prebuilt signed APK; it does not patch arbitrary upstream APKs directly on the phone. A new upstream release must be processed and tested by the builder before a new catalog can be issued. Future upstream compatibility is not guaranteed.

## Validation

User-reported functional results on the test device:

| Test suite | Result |
| --- | --- |
| Integrated gameplay and engine switching | 9/9 PASS |
| Local HTTPS update (test CA build) | 6/6 PASS |
| Production patcher and offline installation | 6/6 PASS |
| Total | 21/21 PASS |

The production patcher uses standard Android TLS trust. The HTTPS test used a private local server and a test-specific CA; a production update endpoint has not been validated.

## Known limitations

- No extended multiplayer support or extended-limit multiplayer synchronization benchmarks.
- The 10,000-unit setting is an engine capacity, not proof that 10,000 simultaneously active units run smoothly.
- Remastered graphics performance, FPS, memory consumption and sustained high-unit-count performance have not been systematically benchmarked.
- Extended capacity selection in Campaign and UMS remains unverified.
- Newer official StarDroid releases and x86_64 gameplay have not been validated.

## Credits

- [StarDroid](https://github.com/kinopiowarrior/StarDroid) and its contributors.
- OpenBW contributors.
- Blizzard Entertainment, creator of StarCraft.

## Disclaimer and distribution

This is an independent, unofficial project, not endorsed by the original StarDroid developers or Blizzard Entertainment. Users must supply legally obtained game assets.

Upstream approval and applicable third-party licensing requirements are under review. Public APK and source distribution remain on hold. No blanket license is asserted for upstream code.
