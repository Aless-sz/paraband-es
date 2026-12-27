package com.dylenq.eq.ui

import com.dylenq.eq.R
import com.dylenq.eq.core.Band
import java.util.Locale

/** The spoken text of a node's semantics child (UI-SPEC "Accessibility": Plot node). */
object NodeSpeech {
    /** "Band 3, Peak" ([index] is zero based). */
    fun contentDescription(index: Int, band: Band): String = UiStrings.s(R.string.node_band_speech, "Band %d, %s", index + 1, band.kind.label())

    /** "1.25 kilohertz, plus 3.5 decibels, Q 1.00, selected"; pass kinds omit the gain; ", disabled" when off. */
    fun stateDescription(band: Band, selected: Boolean): String = buildString {
        append(FreqSpeech.format(band.freq))
        if (band.kind.hasGain()) append(", ").append(GainSpeech.format(band.gainDb))
        append(UiStrings.s(R.string.node_state_q, ", Q %s", String.format(Locale.US, "%.2f", band.q)))
        if (!band.enabled) append(UiStrings.s(R.string.node_state_disabled, ", disabled"))
        if (selected) append(UiStrings.s(R.string.node_state_selected, ", selected"))
    }
}
