package com.deniscerri.ytdl

import android.app.LocaleManager
import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import android.os.LocaleList
import androidx.core.content.edit
import com.deniscerri.ytdl.util.LocaleUtil
import java.util.Locale

// GenGet: kept in its own file so upstream merges of App.kt stay small.
private const val GENGET_LOCALE_APPLIED = "genget_default_locale_applied"
private const val GENGET_DEFAULT_LANGUAGE = "vi"

/**
 * On the very first launch, use Vietnamese unless the user (or a restored
 * backup) already picked a language. Runs once; afterwards the in-app
 * language picker is the only source of truth.
 *
 * On Android 13+ AppCompatDelegate.setApplicationLocales() is a silent no-op
 * when no activity exists yet (we run from Application.onCreate), so talk to
 * the platform LocaleManager directly there.
 */
fun applyGenGetDefaultLocale(context: Context, prefs: SharedPreferences) {
    if (prefs.getBoolean(GENGET_LOCALE_APPLIED, false)) return

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        val localeManager = context.getSystemService(LocaleManager::class.java)
        if (localeManager.applicationLocales.isEmpty) {
            localeManager.applicationLocales = LocaleList.forLanguageTags(GENGET_DEFAULT_LANGUAGE)
        }
    } else if (!LocaleUtil.isOverridden()) {
        LocaleUtil.setAppLocale(Locale.forLanguageTag(GENGET_DEFAULT_LANGUAGE))
    }
    prefs.edit { putBoolean(GENGET_LOCALE_APPLIED, true) }
}
