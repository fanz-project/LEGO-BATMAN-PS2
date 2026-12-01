# LEGO BATMAN PS2 — Android Launcher Starter

This is a starter Android launcher project, not a finished PS2 emulator or game port.

## Included now
- Android launcher UI branded for LEGO Batman.
- Android Storage Access Framework ISO/document picker.
- Persistable read permission attempt for the selected file URI.
- Selected ISO display and a PLAY placeholder.
- GitHub Actions workflow to build a debug APK.

## Not included yet
- PS2 emulation engine.
- BIOS files.
- LEGO Batman game files.
- Game-specific compatibility fixes or performance tuning.

The PLAY button intentionally reports that the engine is not integrated yet. Selecting an ISO does not emulate or run it.

## Build APK
The included GitHub Actions workflow builds a debug APK:
1. Create a GitHub repository and upload this project.
2. Open the repository's Actions tab.
3. Run `Build LEGO Batman Launcher APK`.
4. Download the `LEGO-BATMAN-PS2-Launcher-debug` artifact.

You can also build with a correctly installed Android SDK/Gradle environment:
`gradle assembleDebug`

## Next integration milestone
Integrate a legally usable Android PS2 engine as an in-process native library or as engine modules in this same application. This requires adapting its frontend/session APIs, JNI bridge, renderer, audio, controller input, BIOS selection, and file URI access. The current starter does not yet contain that integration.

## Legal notes
Use only game images/ISOs and PS2 BIOS dumps that you are legally entitled to use. Before redistributing a build containing a GPL-licensed emulator engine, comply with that engine's license, preserve notices, and provide corresponding source as required.
