package com.dylenq.eq.ui

import com.dylenq.eq.R
import kotlin.math.abs

/** A value on the curve and the frequency where it occurs. */
data class Extremum(val db: Float, val hz: Float)

/**
 * Statistics and strings derived from one sampled curve (UI-SPEC "Curve View": Target vs Actual,
 * Headroom chip; "Accessibility": curve semantics). The caption sentence lives only here.
 */
object CurveStats {
    /** Target is drawn from this difference. */
    const val TARGET_THRESHOLD_DB = 0.5f

    /** The caption is shown from this difference. */
    const val CAPTION_THRESHOLD_DB = 1.0f

    /** Headroom below this is "over". */
    const val OVER_THRESHOLD_DB = -0.05f

    fun peak(freqs: FloatArray, achieved: FloatArray): Extremum {
        var best = 0
        for (i in achieved.indices) if (achieved[i] > achieved[best]) best = i
        return Extremum(achieved[best], freqs[best])
    }

    fun trough(freqs: FloatArray, achieved: FloatArray): Extremum {
        var best = 0
        for (i in achieved.indices) if (achieved[i] < achieved[best]) best = i
        return Extremum(achieved[best], freqs[best])
    }

    /** Largest abs(ideal - achieved) and where it is. */
    fun maxDiff(freqs: FloatArray, ideal: FloatArray, achieved: FloatArray): Extremum {
        var best = 0
        var bestD = -1f
        for (i in achieved.indices) {
            val d = abs(ideal[i] - achieved[i])
            if (d > bestD) { bestD = d; best = i }
        }
        return Extremum(bestD.coerceAtLeast(0f), freqs[best])
    }

    fun targetVisible(maxDiffDb: Float) = maxDiffDb >= TARGET_THRESHOLD_DB

    fun captionVisible(maxDiffDb: Float) = maxDiffDb >= CAPTION_THRESHOLD_DB

    /** "Actual differs from target by up to 2.3 dB near 100 Hz." or null below 1.0 dB. */
    fun caption(freqs: FloatArray, ideal: FloatArray, achieved: FloatArray): String? {
        val d = maxDiff(freqs, ideal, achieved)
        if (!captionVisible(d.db)) return null
        return UiStrings.s(R.string.caption_diff, "Actual differs from target by up to %s dB near %s.", DbFormat.magnitude(d.db), FreqFormat.withUnit(d.hz))
    }

    fun isOver(headroomDb: Float) = headroomDb < OVER_THRESHOLD_DB

    /** "Headroom 3.5 dB", or "Over by 2.5 dB" below -0.05 dB. */
    fun headroomText(headroomDb: Float): String =
        if (isOver(headroomDb)) {
            UiStrings.s(R.string.over_by, "Over by %s", DbFormat.magnitude(-headroomDb) + " dB")
        } else {
            UiStrings.s(R.string.headroom_db, "Headroom %s dB", DbFormat.magnitude(headroomDb.coerceAtLeast(0f)))
        }

    /** Index runs where achieved exceeds the clip level at -preamp. */
    fun clipSegments(achieved: FloatArray, preampDb: Float): List<IntRange> {
        val limit = -preampDb
        val out = ArrayList<IntRange>()
        var start = -1
        for (i in achieved.indices) {
            if (achieved[i] > limit) {
                if (start < 0) start = i
            } else if (start >= 0) {
                out.add(start until i)
                start = -1
            }
        }
        if (start >= 0) out.add(start until achieved.size)
        return out
    }

    /** Semantics state text for the plot node. */
    fun stateDescription(freqs: FloatArray, ideal: FloatArray, achieved: FloatArray, bypass: Boolean): String {
        if (bypass) return UiStrings.s(R.string.eq_off_curve, "Equalizer is off. Curve not applied.")
        val p = peak(freqs, achieved)
        val t = trough(freqs, achieved)
        val sb = StringBuilder()
        sb.append(UiStrings.s(R.string.peak_at, "Peak %s at %s.", GainSpeech.format(p.db), FreqSpeech.format(p.hz))).append(" ")
        sb.append(UiStrings.s(R.string.lowest_at, "Lowest %s at %s.", GainSpeech.format(t.db), FreqSpeech.format(t.hz)))
        val d = maxDiff(freqs, ideal, achieved)
        if (captionVisible(d.db)) {
            sb.append(" ").append(UiStrings.s(R.string.caption_diff_speech, "Actual differs from target by up to %s near %s.", GainSpeech.magnitude(d.db), FreqSpeech.format(d.hz)))
        }
        return sb.toString()
    }
}
