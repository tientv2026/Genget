# GenGet: bảo trì

GenGet là fork của [deniscerri/ytdlnis](https://github.com/deniscerri/ytdlnis) (GPL-3.0). Giữ GPL-3.0, giữ ghi công tác giả gốc.

## Nguyên tắc
- Chỉ đổi `applicationId` thành `com.tientv.genget`; `namespace` và package Kotlin vẫn là `com.deniscerri.ytdl` để gộp bản sửa lỗi từ upstream dễ.
- Đổi thương hiệu bằng `scripts/genget-rebrand.sh` (chạy lại được nhiều lần).
- Code riêng của GenGet để ở file riêng (`GenGetDefaults.kt`, `values*/genget_strings.xml`, `docs/genget/`, `.github/workflows/genget-release.yml`).
- Thương hiệu: logo ô mực `#111318`, hình trắng, chấm đỏ `#E03A2C` (cùng họ TienTV/GenKey); SVG gốc `docs/genget/icon.svg`, `icon-light.svg`. Theme mặc định `Theme.GenGet` (đen + đỏ).
- Bản dịch tiếng Việt đã rà toàn bộ (Codex, 2026-12-25). Khi gộp upstream có thể xung đột ở `values-vi/strings.xml`: giữ bản GenGet, thêm chuỗi mới của upstream.

## Gộp bản mới từ upstream
```bash
git fetch upstream
git merge upstream/main        # sửa xung đột nếu có
bash scripts/genget-rebrand.sh # áp lại tên GenGet cho chuỗi mới
./gradlew assembleGithubDebug  # build thử
git commit -am "Merge upstream + rebrand"
```

## Số phiên bản
`versionMajor.versionMinor.versionPatch` theo upstream; `versionBuild` (trong `app/build.gradle`) là số bản riêng của GenGet.
Ví dụ upstream 1.9.2 → GenGet `1.9.2.1`, `1.9.2.2`... Khi gộp upstream lên 1.9.3 thì đặt lại `versionBuild = 1`.
Không dùng lại tag của upstream (`v1.9.2` đã có sẵn trong fork).

## Phát hành (tự cập nhật trong app)
1. Tăng `versionBuild`. Viết ghi chú `docs/genget/release-notes/v<bản>.md` (tiếng Việt, 2–4 dòng: người dùng thấy gì; không nêu commit, thư viện). Ghi chú này hiện trong hộp thoại cập nhật của app. Thiếu file thì workflow ghi "Sửa lỗi và cải thiện độ ổn định". Commit, push `main`.
2. `git tag v1.9.2.5 && git push origin v1.9.2.5`
3. Workflow "GenGet release" build, ký APK bằng khoá trong GitHub Secrets (`BASE_64_SIGNING_KEY`, `LOCAL_PROPERTIES`), tạo Release.
4. App đã cài đọc `https://api.github.com/repos/tientv2026/Genget/releases` và báo có bản mới. Tag có `beta` → bản thử nghiệm (chỉ ai bật kênh beta mới nhận).

## Kiểm thử trên máy ảo
- Máy ảo riêng của GenGet: `genget35` (Android 15) và `genget30` (Android 11) trong `D:\Android\avd` (`ANDROID_AVD_HOME`). Các máy `gentube*` là của dự án GenTube, đừng dùng. Máy GenTube có thể đang chiếm cổng 5600: chạy GenGet ở `-port 5610` và kiểm `adb -s emulator-5610 emu avd name` trước khi bấm.
- Ngôn ngữ lần đầu: cài mới phải thấy "Chào mừng đến với GenGet" ngay lần mở đầu, không phải sau khi mở lại. Kiểm chữ trên màn hình, đừng chỉ kiểm `cmd locale get-app-locales`.
- Dán link vào ô tìm kiếm rồi bấm Enter bằng bàn phím: bản gốc YTDLnis 1.9.2 crash ở bảng tải xuống; GenGet sửa bằng `GenGetSafeNestedScrollView` (giữ khi gộp upstream).
- Giới thiệu: Ủng hộ (`tientv.com/ung-ho`) và Trang web TienTV thay cho Discord/Telegram của YTDLnis (không đưa Zalo); nút "Mở hướng dẫn" ở màn chào trỏ `https://tientv.com/phan-mem/genget`. Khi gộp upstream mà `root_preferences.xml` hay `WelcomeGuideFragment.kt` xung đột, giữ bản GenGet.
- README, ảnh `docs/screenshots/`, `fastlane/metadata/android/en-US/` (ảnh, mô tả, icon), `.github/ISSUE_TEMPLATE/`, `.github/FUNDING.yml` là của GenGet: gộp upstream mà xung đột thì giữ bản GenGet. Ảnh chụp lại bằng máy ảo genget35 (chế độ tối, thanh trạng thái demo 9:00).

## Khoá ký
Khoá ở `D:\GenGet\keys\` (ngoài repo). **Mất khoá = người dùng không cập nhật được nữa, phải gỡ cài lại.** Sao lưu cả thư mục này vào nơi an toàn (USB/ổ mã hoá), không đưa lên git.

## Phân phối
- Google Play: không nhận app tải video YouTube (vi phạm chính sách Device and Network Abuse / điều khoản YouTube).
- Kênh dùng: GitHub Releases (có tự cập nhật). Có thể nộp thêm IzzyOnDroid (flavor `izzy`) sau.
