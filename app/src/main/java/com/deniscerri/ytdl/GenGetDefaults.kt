package com.deniscerri.ytdl

import android.app.Activity
import android.app.Application
import android.content.SharedPreferences
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.edit
import androidx.core.os.LocaleListCompat

// GenGet: kept in its own file so upstream merges of App.kt stay small.
private const val GENGET_LOCALE_APPLIED = "genget_default_locale_applied"
private const val GENGET_DEFAULT_LANGUAGE = "vi"

/**
 * On the very first launch, use Vietnamese unless the user (or a restored
 * backup) already picked a language. Runs once; afterwards the in-app
 * language picker is the only source of truth.
 *
 * Android 13+: AppCompat (autoStoreLocales) copies its own stored locales
 * (empty on a fresh install) into the framework the first time an
 * AppCompatActivity is created, wiping anything set from Application.onCreate.
 * So we wait until the first activity has finished onCreate, then set it.
 */
fun applyGenGetDefaultLocale(app: Application, prefs: SharedPreferences) {
    if (prefs.getBoolean(GENGET_LOCALE_APPLIED, false)) return

    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
        // Below 13 AppCompat applies and persists this when the first activity starts.
        setVietnameseIfUnset(prefs)
        return
    }

    app.registerActivityLifecycleCallbacks(object : Application.ActivityLifecycleCallbacks {
        override fun onActivityPostCreated(activity: Activity, savedInstanceState: Bundle?) {
            app.unregisterActivityLifecycleCallbacks(this)
            setVietnameseIfUnset(prefs)
        }
        override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}
        override fun onActivityStarted(activity: Activity) {}
        override fun onActivityResumed(activity: Activity) {}
        override fun onActivityPaused(activity: Activity) {}
        override fun onActivityStopped(activity: Activity) {}
        override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}
        override fun onActivityDestroyed(activity: Activity) {}
    })
}

private fun setVietnameseIfUnset(prefs: SharedPreferences) {
    if (prefs.getBoolean(GENGET_LOCALE_APPLIED, false)) return
    if (AppCompatDelegate.getApplicationLocales().isEmpty) {
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(GENGET_DEFAULT_LANGUAGE))
    }
    prefs.edit { putBoolean(GENGET_LOCALE_APPLIED, true) }
}
