package com.dylenq.eq.ui

import com.dylenq.eq.R
import com.dylenq.eq.service.SessionInfo
import com.dylenq.eq.service.SessionState

/** Pure copy and ordering for the Settings sessions list (UI-SPEC "Detected sessions"). */
object SessionCopy {
    fun stateText(state: SessionState): String = when (state) {
        SessionState.OK -> UiStrings.s(R.string.session_equalizing, "Equalizing")
        SessionState.NO_CONTROL -> UiStrings.s(R.string.session_no_control, "Android didn't give Paraband control of this session")
        SessionState.FAILED -> UiStrings.s(R.string.session_failed, "The effect couldn't be attached")
        SessionState.SUPPRESSED -> UiStrings.s(R.string.session_suppressed, "Covered by global mode")
        SessionState.DISABLED -> UiStrings.s(R.string.session_disabled, "Turned off for this app")
    }

    fun rowTitle(pkg: String): String = if (pkg.isBlank()) UiStrings.s(R.string.unknown_app, "Unknown app") else pkg

    /** [presetName] is the app's own preset, or null when it follows the live EQ. */
    fun supporting(info: SessionInfo, presetName: String? = null): String =
        if (presetName != null) UiStrings.s(R.string.session_row_preset, "Session %d · %s · %s", info.id, stateText(info.state), presetName)
        else UiStrings.s(R.string.session_row, "Session %d · %s", info.id, stateText(info.state))

    fun countText(n: Int): String =
        if (n == 1) UiStrings.s(R.string.sessions_count_one, "1 session")
        else UiStrings.s(R.string.sessions_count_other, "%d sessions", n)

    private fun rank(s: SessionState): Int = when (s) {
        SessionState.NO_CONTROL, SessionState.FAILED -> 0
        SessionState.SUPPRESSED, SessionState.DISABLED -> 1
        SessionState.OK -> 2
    }

    fun sorted(list: List<SessionInfo>): List<SessionInfo> =
        list.sortedWith(compareBy<SessionInfo>({ rank(it.state) }, { it.pkg }, { it.id }))
}
