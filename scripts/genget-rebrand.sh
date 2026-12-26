#!/usr/bin/env bash
# GenGet: re-apply branding after merging from upstream (deniscerri/ytdlnis).
# Safe to run many times. Only touches user-visible names; internal keys,
# DB names and the Kotlin namespace stay as upstream so merges stay easy.
set -euo pipefail
cd "$(dirname "$0")/.."

# 1. Visible app name in every translation
find app/src/main/res -name 'strings.xml' -path '*values*' -print0 |
  xargs -0 sed -i 's/YTDLnis/GenGet/g'

# 2. Launcher label
sed -i 's/android:label="YTDLnis"/android:label="GenGet"/' app/src/main/AndroidManifest.xml

# 3. Static shortcuts must point at our applicationId
sed -i 's/android:targetPackage="com.deniscerri.ytdl"/android:targetPackage="com.tientv.genget"/' \
  app/src/main/res/xml-v25/shortcuts.xml

# 4. Notification titles
sed -i 's/"YTDLnis Terminal"/"GenGet Terminal"/' \
  app/src/main/java/com/deniscerri/ytdl/services/TerminalSessionService.kt
sed -i 's/"YTDLnis BgUtils POT Provider/"GenGet BgUtils POT Provider/' \
  app/src/main/java/com/deniscerri/ytdl/services/BgUtilsPoTokenGeneratorService.kt

# 5. applicationId, APK names, update source
sed -i 's/applicationId "com.deniscerri.ytdl"/applicationId "com.tientv.genget"/' app/build.gradle
sed -i 's/"YTDLnis-/"GenGet-/g' app/build.gradle
sed -i 's#repos/deniscerri/ytdlnis/releases#repos/tientv2026/Genget/releases#' \
  app/src/main/java/com/deniscerri/ytdl/util/UpdateUtil.kt


# 6. Two-tone title on the home screen
sed -i "s#>YTDL</span>nis\"#>Gen</span>Get\"#" app/src/main/java/com/deniscerri/ytdl/util/ThemeUtil.kt
# 7. About / changelog links: GenGet's own repo (source, licence, policy, releases)
sed -i -e 's#https://github.com/deniscerri/ytdlnis/blob/main/#https://github.com/tientv2026/Genget/blob/main/#g' \
  -e 's#"https://github.com/deniscerri/ytdlnis"#"https://github.com/tientv2026/Genget"#g' \
  -e 's#YTDLnis - Privacy Policy#GenGet - Privacy Policy#' app/src/main/res/xml/root_preferences.xml
sed -i 's#https://github.com/deniscerri/ytdlnis/releases#https://github.com/tientv2026/Genget/releases#' \
  app/src/main/res/xml/app_update_preferences.xml

# 8. Default download folder: Download/GenGet instead of Download/YTDLnis
sed -i 's#File.separator + "YTDLnis"#File.separator + "GenGet"#' app/src/main/java/com/deniscerri/ytdl/util/FileUtil.kt

echo "GenGet branding applied. Review with: git diff --stat"
