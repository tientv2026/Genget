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
1. Tăng `versionBuild`, commit, push `main`.
2. `git tag v1.9.2.1 && git push origin v1.9.2.1`
3. Workflow "GenGet release" build, ký APK bằng khoá trong GitHub Secrets (`BASE_64_SIGNING_KEY`, `LOCAL_PROPERTIES`), tạo Release.
4. App đã cài đọc `https://api.github.com/repos/tientv2026/Genget/releases` và báo có bản mới. Tag có `beta` → bản thử nghiệm (chỉ ai bật kênh beta mới nhận).

## Khoá ký
Khoá ở `D:\GenGet\keys\` (ngoài repo). **Mất khoá = người dùng không cập nhật được nữa, phải gỡ cài lại.** Sao lưu cả thư mục này vào nơi an toàn (USB/ổ mã hoá), không đưa lên git.

## Phân phối
- Google Play: không nhận app tải video YouTube (vi phạm chính sách Device and Network Abuse / điều khoản YouTube).
- Kênh dùng: GitHub Releases (có tự cập nhật). Có thể nộp thêm IzzyOnDroid (flavor `izzy`) sau.
