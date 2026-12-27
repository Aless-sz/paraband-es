package com.dylenq.eq.ui

import com.dylenq.eq.R

/** UI-SPEC copy for preset dialogs and snackbars, plus a pure pre-check mirroring the core name rules. */
internal object PresetNames {
    const val NAME_BLANK = "Enter a name"
    const val NAME_INVALID = "Names must be 1 to 40 characters"
    const val NAME_TAKEN = "A preset with that name already exists"
    const val TOO_MANY = "You can keep up to 100 presets. Delete one to save another."
    const val GONE = "That preset no longer exists."
    const val READ_ONLY = "Built-in presets can't be changed."
    const val NOTHING_TO_SAVE = "There are no changes to save."
    const val MAX_NAME_CHARS = 40

    fun nameBlank(): String = UiStrings.s(R.string.preset_name_blank, NAME_BLANK)
    fun nameInvalid(): String = UiStrings.s(R.string.preset_name_invalid, NAME_INVALID)
    fun nameTaken(): String = UiStrings.s(R.string.preset_name_taken, NAME_TAKEN)
    fun tooMany(): String = UiStrings.s(R.string.preset_too_many, TOO_MANY)
    fun gone(): String = UiStrings.s(R.string.preset_gone, GONE)
    fun readOnly(): String = UiStrings.s(R.string.preset_read_only, READ_ONLY)
    fun nothingToSave(): String = UiStrings.s(R.string.preset_nothing_to_save, NOTHING_TO_SAVE)

    /**
     * Returns the error copy for [name], or null when it is a valid free name. [existingNames] holds every
     * display name (built-ins included); [ownName] is excluded so a case-only rename of itself passes.
     * Length counts code points, matching the core's chars().count().
     */
    fun check(name: String, existingNames: List<String>, ownName: String? = null): String? {
        val t = name.trim()
        if (t.isEmpty()) return nameBlank()
        if (t.codePointCount(0, t.length) > MAX_NAME_CHARS || t.codePoints().anyMatch { Character.isISOControl(it) }) {
            return nameInvalid()
        }
        val own = ownName?.trim()?.lowercase()
        val key = t.lowercase()
        if (existingNames.any { n ->
                val l = n.trim().lowercase()
                l == key && l != own
            }) {
            return nameTaken()
        }
        return null
    }
}
