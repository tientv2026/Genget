# GenGet

Fork of [deniscerri/ytdlnis](https://github.com/deniscerri/ytdlnis) (Android, Kotlin, yt-dlp, GPL-3.0).
Remotes: `origin` = tientv2026/Genget, `upstream` = deniscerri/ytdlnis. Bảo trì, gộp upstream, phát hành: `docs/genget/MAINTAINING.md`.

## Trạng thái
- 2026-12-25: Đã phát hành v1.9.2.1 và v1.9.2.2 trên GitHub Releases (workflow `genget-release.yml`, tag `v*`, ký bằng khoá ở `D:\GenGet\keys\`, chữ ký đã đối chiếu).
- v1.9.2.3: logo mẫu C "tải video" (play trắng + mũi tên đỏ, `docs/genget/icon.svg`); màn chào nói tải được gì từ đâu, không nhắc yt-dlp (`genget_strings.xml`). Chưa chụp trên máy ảo (máy ảo đang chạy GenTube của phiên khác), đã kiểm trong APK.
- v1.9.2.2: logo + theme đen–đỏ TienTV, rà toàn bộ tiếng Việt (Codex), gợi ý màn chính trống; sửa lỗi cài mới trên Android 13+ bị tiếng Anh (AppCompat đồng bộ locale lần đầu đè mất) — kiểm 3 lần cài mới ra [vi].
- Tự cập nhật: đã kiểm API thấy v1.9.2.2 mới hơn, chọn đúng APK theo ABI, cài đè 1.9.2.1 → 1.9.2.2 được. CHƯA bấm thử luồng "có bản mới" trong app (máy ảo đang có người dùng app khác).
- Bước tiếp: bấm thử luồng cập nhật trong app trên điện thoại thật; kiểm Android < 13; xem các màn sâu (cài đặt, bottom sheet định dạng) ở chế độ tối.
