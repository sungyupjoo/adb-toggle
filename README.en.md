# ADB Toggle

[한국어](README.md) · **English**

ADB Toggle is a 1×1 Android home screen widget that lets developers **turn USB debugging on or off with a single tap**.

![USB debugging off (left) and on (right). The green LED lights up when debugging is enabled.](docs/images/widget.svg)

**[Download the latest APK](https://github.com/sungyupjoo/adb-toggle/releases/latest/download/adb-toggle.apk)** · [Release notes and SHA-256 checksum](https://github.com/sungyupjoo/adb-toggle/releases/latest)

The widget shows the USB debugging state even when no cable is connected.

- **On** — The plug is inserted and the LED glows green.
- **Off** — The plug is disconnected and the LED is off.

Wireless debugging and the main Developer options switch remain unchanged.

## Getting started

- **Android 15 or later**
- **For initial setup** — A computer with [ADB installed](https://developer.android.com/tools/releases/platform-tools) and a USB data cable

### 1. Install the APK

Download [adb-toggle.apk](https://github.com/sungyupjoo/adb-toggle/releases/latest/download/adb-toggle.apk) to the Android device.

To verify the APK before installation, download `adb-toggle.apk.sha256` from the [same release](https://github.com/sungyupjoo/adb-toggle/releases/latest). Run the appropriate command in the directory containing both files.

- **macOS** — `shasum -a 256 -c adb-toggle.apk.sha256`
- **Linux** — `sha256sum -c adb-toggle.apk.sha256`

A matching checksum produces `adb-toggle.apk: OK`.

Open the APK to install it. If prompted, allow installations from the app that opened the APK. Revoke that permission after installation.

### 2. Grant the permission

Enable **Settings → Developer options → USB debugging** on the device, then connect it to the computer via USB.

ADB Toggle uses `WRITE_SECURE_SETTINGS` to [change the USB debugging setting](app/src/main/java/io/github/sungyupjoo/adbtoggle/UsbDebuggingController.kt). This permission also allows changes to other system settings, so grant it only to a build you trust.

Run the following command once on the computer.

```sh
adb shell pm grant io.github.sungyupjoo.adbtoggle android.permission.WRITE_SECURE_SETTINGS
```

Open **ADB Toggle** and tap **다시 확인** (Check again). With USB debugging enabled, the app displays **권한 설정 완료 · ON** (Permission granted · ON).

### 3. Add the widget

Long-press an empty area of the home screen. Select **Widgets → ADB Toggle → USB 디버깅** (USB debugging), then drag the widget into place.

Turning off USB debugging ends any active ADB session over USB. Tap the widget again to re-enable debugging.

## Revoke the permission

Removing the widget leaves the app’s permission intact. To revoke it, enable USB debugging, connect the device to the computer, and run the following command.

```sh
adb shell pm revoke io.github.sungyupjoo.adbtoggle android.permission.WRITE_SECURE_SETTINGS
```

## Build from source

Open the project in Android Studio, select the connected device, and click **Run**. Alternatively, run the following command from the project root to build and install the debug APK.

```sh
./gradlew :app:installDebug
```

On Windows, use `.\gradlew.bat` instead of `./gradlew`.
