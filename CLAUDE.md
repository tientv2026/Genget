# GenGet

Fork of [deniscerri/ytdlnis](https://github.com/deniscerri/ytdlnis) (Android, Kotlin, yt-dlp, GPL-3.0).
Remotes: `origin` = tientv2026/Genget, `upstream` = deniscerri/ytdlnis. Bảo trì, gộp upstream, phát hành: `docs/genget/MAINTAINING.md`.

## Trạng thái
- 2026-12-25: Fork xong; đổi applicationId `com.tientv.genget`, tên/icon GenGet (giữ namespace Kotlin để gộp upstream), mặc định tiếng Việt (kiểm trên máy ảo API 35), font Be Vietnam Pro + theme GenGet (Codex làm, Claude nối Kotlin và sửa logo còn sót).
- Tự cập nhật: app đọc releases của tientv2026/Genget; workflow `genget-release.yml` chạy khi push tag `v*`; khoá ký ở `D:\GenGet\keys\` (ngoài repo), đã nạp GitHub Secrets.
- Chưa push lên GitHub, chưa phát hành bản nào (chờ anh duyệt).
- Bước tiếp: push + tag `v1.9.2.1` để thử phát hành; Codex rà câu chữ `values-vi/strings.xml` (có câu dịch máy như "Hướng dẫn mở"); kiểm màn kết quả/tải xuống khi có nội dung thật, chế độ tối, Android < 13.
