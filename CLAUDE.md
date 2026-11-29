# 도트 공방 작업 규칙 (클로드용)

- 답은 한국어로 짧게. 끝에 최신 릴리스 링크 https://github.com/squatwolf1/DT/releases/latest
- 빌드는 사용자가 "빌드해줘" 할 때만 한다. GitHub Actions 의 `APK 빌드` 워크플로(workflow_dispatch, main)를 실행하면 릴리스(build-N, dotgongbang.apk)가 올라간다. push 만으로는 빌드되지 않는다.
- 계정이 자동 정지된 적이 있다. 불필요한 빌드·릴리스를 만들지 않는다.
- 화면은 전부 `app/src/main/assets/index.html` 한 파일(웹앱)이다. 안드로이드 쪽은 WebView 껍데기(`MainActivity.kt`)와 저장 브리지(`window.DotApp.saveImage`)뿐이다.
- 웹 버전(claude.ai 아티팩트)과 같은 코드다. AI 그리기·AI 평가는 웹 버전에서만 동작한다.

## PC 에서 직접 빌드

```
BUILD_NUMBER=2 ./gradlew assembleRelease
```
결과: `app/build/outputs/apk/release/app-release.apk` (signing.keystore 로 서명. 키를 바꾸면 덮어 설치가 안 된다).
