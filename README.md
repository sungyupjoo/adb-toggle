# ADB Toggle

**한국어** · [English](README.en.md)

개발하면서 USB 디버깅을 켜뒀다가 은행 앱을 쓸 때마다 끄고, 다시 은행 일이 종료되면 USB 디버깅을 켜고 하는 일이 번거로워서 만든 위젯 앱입니다.

개발자 옵션에 들어가는 대신, 홈 화면에서 위젯을 누르는 것으로 USB 디버깅을 ON/OFF 할 수 있습니다.

![왼쪽은 플러그가 빠지고 LED가 꺼진 상태, 오른쪽은 플러그가 꽂히고 초록색 LED가 켜진 상태](docs/images/widget.svg)

**[최신 APK 다운로드](https://github.com/sungyupjoo/adb-toggle/releases/latest/download/adb-toggle.apk)** / [릴리스 노트 및 SHA-256](https://github.com/sungyupjoo/adb-toggle/releases/latest)

위젯의 디스플레이대로, USB가 꽂혀 있으면 활성화/빠져있으면 꺼진 상태입니다. 누르면 바로 상태를 바꿉니다. 처음 한 번 권한을 부여하면 케이블을 뽑아도 사용할 수 있습니다.

다만, 이 위젯은 USB 디버깅 설정만 바꾸며 무선 디버깅과 개발자 옵션의 전체 스위치는 건드리지 않습니다.

## 시작하기

- 처음 설정할 때 [ADB가 설치된 컴퓨터](https://developer.android.com/tools/releases/platform-tools)와 데이터 전송이 가능한 USB 케이블이 필요합니다.

### 1. APK 설치

휴대폰에서 [adb-toggle.apk](https://github.com/sungyupjoo/adb-toggle/releases/latest/download/adb-toggle.apk)를 내려받아 설치합니다.
설치 권한은 파일을 연 앱에만 일시적으로 허용하고, 설치 후 다시 해제하세요.

다운로드한 파일을 확인하려면 같은 [릴리스](https://github.com/sungyupjoo/adb-toggle/releases/latest)의 `adb-toggle.apk.sha256`도 내려받으세요. 두 파일이 있는 폴더에서 macOS는 `shasum -a 256 -c adb-toggle.apk.sha256`, Linux는 `sha256sum -c adb-toggle.apk.sha256`을 실행하면 됩니다. 파일이 일치하면 `adb-toggle.apk: OK`가 표시됩니다.

### 2. 권한 부여

휴대폰에서 **설정 → 개발자 옵션 → USB 디버깅**을 켜고 컴퓨터에 연결합니다.

ADB Toggle은 [USB 디버깅 설정을 변경](app/src/main/java/io/github/sungyupjoo/adbtoggle/UsbDebuggingController.kt)하기 위해 `WRITE_SECURE_SETTINGS` 권한을 사용합니다. 다른 시스템 설정까지 변경할 수 있는 강한 권한이므로 신뢰할 수 있는 빌드에만 부여해야 합니다.

컴퓨터의 터미널에서 아래 명령을 한 번 실행합니다.

```sh
adb shell pm grant io.github.sungyupjoo.adbtoggle android.permission.WRITE_SECURE_SETTINGS
```

휴대폰에서 **ADB Toggle → 다시 확인**을 누릅니다. USB 디버깅을 켜 둔 상태이므로 **권한 설정 완료**가 표시되어야 합니다.

### 3. 위젯 추가

홈 화면의 빈 곳을 길게 누르고 **위젯 → ADB Toggle → USB 디버깅**을 선택해 원하는 자리에 놓습니다.

위젯을 사용합니다!

## 권한 회수

위젯을 홈 화면에서 지워도 앱에 부여한 권한은 남습니다. 앱을 설치해 둔 채 권한만 회수하려면 USB 디버깅을 켜고 컴퓨터에 연결한 뒤 다음 명령을 실행하세요.

```sh
adb shell pm revoke io.github.sungyupjoo.adbtoggle android.permission.WRITE_SECURE_SETTINGS
```

## 소스에서 직접 빌드하기

Android Studio에서 이 프로젝트를 열고 연결한 휴대폰을 선택해 실행합니다. 프로젝트 루트에서 다음 명령으로 빌드하고 설치할 수 있습니다.

```sh
./gradlew :app:installDebug
```

> Windows에서는 `./gradlew` 대신 `.\gradlew.bat`을 사용하세요.
