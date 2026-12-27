package com.dylenq.eq.ui

import android.content.Intent
import com.dylenq.eq.R
import com.dylenq.eq.core.EqException
import com.dylenq.eq.core.ImportKind
import com.dylenq.eq.core.ImportReport

/** Copy for importing and exporting EQ files. Plain language; provider and path text is never shown. */
internal object ImportExportCopy {
    const val NOT_AN_EQ_FILE = "That doesn't look like an EQ file."
    const val TOO_LARGE = "That file is too large to be an EQ file."
    const val UNREADABLE = "Couldn't read that file."
    const val EXPORT_NOTE = "Tone and balance are not saved in this file."
    const val EXPORT_DISABLED = "Export needs the parametric EQ: the file holds parametric filters."
    const val EXPORT_FAILED = "Couldn't save the file."
    const val NO_PICKER = "No file picker is available on this device."

    fun notAnEqFile(): String = UiStrings.s(R.string.import_not_eq, NOT_AN_EQ_FILE)
    fun tooLarge(): String = UiStrings.s(R.string.import_too_large, TOO_LARGE)
    fun unreadable(): String = UiStrings.s(R.string.import_unreadable, UNREADABLE)
    fun exportNote(): String = UiStrings.s(R.string.export_note, EXPORT_NOTE)
    fun exportDisabled(): String = UiStrings.s(R.string.export_disabled, EXPORT_DISABLED)
    fun exportFailed(): String = UiStrings.s(R.string.export_failed, EXPORT_FAILED)
    fun noPicker(): String = UiStrings.s(R.string.no_picker, NO_PICKER)

    /** The system document picker for an EQ file. Documents the user picks need no storage permission. */
    fun openDocumentIntent(): Intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
        addCategory(Intent.CATEGORY_OPENABLE)
        // The extra replaces the type when the picker filters, so text has to be listed in it too. Some
        // providers label plain text files as octet-stream.
        type = "*/*"
        putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("text/*", "application/octet-stream"))
    }

    /** The system "save as" picker, proposing "<preset or EQ> ParametricEQ.txt". */
    fun createDocumentIntent(presetName: String?): Intent = Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
        addCategory(Intent.CATEGORY_OPENABLE)
        type = "text/plain"
        putExtra(Intent.EXTRA_TITLE, "${presetName ?: UiStrings.s(R.string.eq_default_name, "EQ")} ParametricEQ.txt")
    }

    /** "Imported HD650, 5 filters, 2 skipped, 1 clamped": skipped and clamped appear only when not zero. */
    fun importedMessage(name: String, filters: Int, skipped: Int, clamped: Int, noun: String = "filter"): String {
        val nounText = when {
            noun == "band" && filters == 1 -> UiStrings.s(R.string.noun_band, "band")
            noun == "band" -> UiStrings.s(R.string.noun_bands, "bands")
            filters == 1 -> UiStrings.s(R.string.noun_filter, "filter")
            else -> UiStrings.s(R.string.noun_filters, "filters")
        }
        val base = UiStrings.s(R.string.imported_msg, "Imported %s, %d %s", name, filters, nounText)
        val sb = StringBuilder(base)
        if (skipped > 0) sb.append(UiStrings.s(R.string.imported_skipped, ", %d skipped", skipped))
        if (clamped > 0) sb.append(UiStrings.s(R.string.imported_clamped, ", %d clamped", clamped))
        return sb.toString()
    }

    fun importedMessage(report: ImportReport): String = importedMessage(
        report.name,
        report.filters.toInt(),
        report.skipped.toInt(),
        report.clamped.toInt(),
        noun = if (report.kind == ImportKind.GRAPHIC) "band" else "filter",
    )

    fun importErrorText(e: Throwable): String = when (e) {
        is EqException.NotAnEqFile -> notAnEqFile()
        is EqException.FileTooLarge -> tooLarge()
        is EqException.TooManyPresets -> PresetNames.tooMany()
        else -> unreadable()
    }
}
