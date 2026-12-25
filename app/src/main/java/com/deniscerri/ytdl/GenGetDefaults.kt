package com.deniscerri.ytdl

import android.content.SharedPreferences
import androidx.core.content.edit
import com.deniscerri.ytdl.util.LocaleUtil
import java.util.Locale

// GenGet: kept in its own file so upstream merges of App.kt stay small.
private const val GENGET_LOCALE_APPLIED = "genget_default_locale_applied"

/**
 * On the very first launch, use Vietnamese unless the user (or a restored
 * backup) already picked a language. Runs once; afterwards the in-app
 * language picker is the only source of truth.
 */
fun applyGenGetDefaultLocale(prefs: SharedPreferences) {
    if (prefs.getBoolean(GENGET_LOCALE_APPLIED, false)) return
    if (!LocaleUtil.isOverridden()) {
        LocaleUtil.setAppLocale(Locale.forLanguageTag("vi"))
    }
    prefs.edit { putBoolean(GENGET_LOCALE_APPLIED, true) }
}
