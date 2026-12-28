# GenGet

Fork of [deniscerri/ytdlnis](https://github.com/deniscerri/ytdlnis) (Android, Kotlin, yt-dlp, GPL-3.0).
Remotes: `origin` = tientv2026/Genget, `upstream` = deniscerri/ytdlnis. Bảo trì, gộp upstream, phát hành: `docs/genget/MAINTAINING.md`.

## Trạng thái
- 2026-12-28: GitHub: README tiếng Việt (Codex viết, Claude đối chiếu app), 9 ảnh thật ở `docs/screenshots/` (lưu ý `.gitignore` chặn `*.png`, phải `git add -f`), fastlane đổi sang GenGet (tên, mô tả, 8 ảnh, icon mới), mẫu báo lỗi tiếng Việt, FUNDING → tientv.com/ung-ho; repo: mô tả tiếng Việt, homepage tientv.com/phan-mem/genget, 10 topic, đã bật Issues.
- v1.9.2.5: Giới thiệu có Ủng hộ + Trang web TienTV (không Zalo); nút "Mở hướng dẫn" → tientv.com/phan-mem/genget. Anh đã thử app, tạm ổn.
- Trang hướng dẫn GenGet trên TienTV (việc #6) chờ anh duyệt và điền link tải/phiên bản/dung lượng; chưa đăng thì link chuyển sang /phan-mem-hay.
- Thấy khi chụp ảnh (2026-12-28, Android 15 máy ảo): tải YouTube 1080p60 dừng ở 7,5% vì lỗi HTTP; 480p và chỉ âm thanh tải trọn. Chưa điều tra.
- Máy ảo GenTube có thể chiếm cổng 5600: GenGet dùng cổng 5610 trở lên, kiểm `adb emu avd name` trước khi bấm. Bước tiếp: sao lưu khoá `D:\GenGet\keys\`.
