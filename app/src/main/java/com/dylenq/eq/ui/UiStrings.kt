package com.dylenq.eq.ui

import android.content.res.Resources
import androidx.annotation.StringRes
import java.util.Locale

/**
 * Resource access for the pure copy objects (AppsCopy, DevicesCopy, SessionCopy, TrackingCopy,
 * ImportExportCopy, PresetNames, NumericField, Formats, CurveStats, NodeSpeech, BandMenu).
 *
 * Those objects are plain Kotlin with no Android types so they can be unit tested on the JVM. When
 * the app runs, [res] is the application's Resources and every string comes from res/values(-es).
 * In a JVM unit test [res] is null and the English default passed by the caller is used, so the
 * existing assertions keep passing.
 */
object UiStrings {
    @Volatile var res: Resources? = null

    fun s(@StringRes id: Int, en: String, vararg args: Any): String {
        val r = res
        return if (r != null) r.getString(id, *args) else formatEn(en, args)
    }

    private fun formatEn(en: String, args: Array<out Any>): String =
        if (args.isEmpty()) en else String.format(Locale.US, en, *args)
}
