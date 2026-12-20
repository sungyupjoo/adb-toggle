# ADB Toggle

USB 디버깅 여부 토글을 늘 메뉴에서 찾아서 하는 수고를 덜고자 만든, 바탕화면에서 바로 토글할 수 있는 USB 디버깅 토글 위젯입니다.

![왼쪽은 플러그가 빠지고 LED가 꺼진 상태, 오른쪽은 플러그가 꽂히고 초록색 LED가 켜진 상태](docs/images/widget.svg)

**[최신 APK 다운로드](https://github.com/sungyupjoo/adb-toggle/releases/latest/download/adb-toggle.apk)** · [릴리스 노트 및 SHA-256](https://github.com/sungyupjoo/adb-toggle/releases/latest)

위젯의 디스플레이는 직관적으로 현재 안드로이드 디바이스의 USB 디버깅 여부를 보여줍니다. 최초 한 번 권한을 부여한 후에는 USB를 뽑아도 위젯을 사용할 수 있습니다.

단, 이 위젯은 USB 디버깅만 다루기에, 무선 디버깅과 개발자 옵션의 전체 스위치에는 영향을 주지 않습니다.

## 시작하기

- Android 15 이상에서 설치할 수 있습니다.
- 처음 설정할 때 [ADB가 설치된 컴퓨터](https://developer.android.com/tools/releases/platform-tools)와 데이터 전송이 가능한 USB 케이블이 필요합니다.

### 1. APK 설치

휴대폰에서 [adb-toggle.apk](https://github.com/sungyupjoo/adb-toggle/releases/latest/download/adb-toggle.apk)를 내려받아 엽니다. 설치 권한을 묻는 경우 파일을 연 앱에만 일시적으로 허용하고, 설치 후 다시 해제하세요.

> Android Studio에서 설치한 디버그 버전은 배포 버전과 서명이 다릅니다. 배포 버전으로 전환하려면 기존 앱을 삭제한 뒤 APK를 설치하고 권한과 위젯을 다시 설정하세요.

### 2. 권한 부여

휴대폰에서 **설정 → 개발자 옵션 → USB 디버깅**을 켜고 컴퓨터에 연결합니다. 휴대폰에 연결 허용 창이 뜨면 본인이 신뢰하는 컴퓨터인지 확인한 뒤 허용합니다.

ADB Toggle은 [USB 디버깅 설정을 변경](app/src/main/java/io/github/sungyupjoo/adbtoggle/UsbDebuggingController.kt)하기 위해 `WRITE_SECURE_SETTINGS` 권한을 사용합니다. 다른 시스템 설정까지 변경할 수 있는 강한 권한이므로 신뢰할 수 있는 빌드에만 부여하세요.

컴퓨터의 터미널에서 아래 명령을 한 번 실행합니다.

```sh
adb shell pm grant io.github.sungyupjoo.adbtoggle android.permission.WRITE_SECURE_SETTINGS
```

휴대폰에서 **ADB Toggle → 다시 확인**을 누릅니다. USB 디버깅을 켜 둔 상태이므로 **권한 설정 완료 · ON**이 표시되어야 합니다.

### 3. 위젯 추가

홈 화면의 빈 곳을 길게 누르고 **위젯 → ADB Toggle → USB 디버깅**을 선택해 원하는 자리에 놓습니다.

위젯을 눌러 USB 디버깅을 끄면 진행 중인 USB ADB 연결도 끊깁니다. 다시 개발할 때는 휴대폰에서 위젯을 한 번 더 누르세요.

## 문제가 생겼을 때

| 증상                                     | 확인할 내용                                                                                                                                   |
| ---------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| 컴퓨터에서 기기를 찾지 못해요            | [`adb devices`](https://developer.android.com/tools/adb)로 연결 상태를 확인하세요. `unauthorized`가 보이면 휴대폰에서 연결 요청을 확인하세요. |
| 위젯에 자물쇠가 보여요                   | 위젯을 눌러 권한 안내를 열고 2단계를 다시 진행하세요.                                                                                         |
| 위젯에 `?`가 보여요                      | 설정을 읽거나 변경하지 못했습니다. 개발자 옵션에서 USB 디버깅 상태를 직접 확인하세요.                                                         |
| 설정에서 직접 바꿨는데 그림이 그대로예요 | ADB Toggle 앱을 열어 위젯을 새로 고치세요. 위젯을 누르면 실제 설정을 다시 읽고 반대로 전환합니다.                                             |

기기에 따라 앱이 [USB 디버깅 상태](https://developer.android.com/reference/android/provider/Settings.Global#ADB_ENABLED)를 정확히 읽지 못할 수 있습니다. USB 디버깅이 켜져 있는데도 앱에서 계속 OFF로 표시된다면 개발자 옵션에서 직접 전환하세요.

## 권한 회수

위젯을 홈 화면에서 지워도 앱에 부여한 권한은 남습니다. 앱을 설치해 둔 채 권한만 회수하려면 USB 디버깅을 켜고 컴퓨터에 연결한 뒤 다음 명령을 실행하세요.

```sh
adb shell pm revoke io.github.sungyupjoo.adbtoggle android.permission.WRITE_SECURE_SETTINGS
```

## 소스에서 직접 빌드하기

Android Studio에서 이 프로젝트를 열고 연결한 휴대폰을 선택해 실행합니다. 터미널을 사용한다면 프로젝트 루트에서 다음 명령으로 빌드하고 설치할 수 있습니다.

```sh
./gradlew :app:installDebug
```

Windows에서는 `./gradlew` 대신 `.\gradlew.bat`을 사용하세요.
