package com.dylenq.eq.ui

import com.dylenq.eq.R
import com.dylenq.eq.service.TrackingState
import com.dylenq.eq.shizuku.GrantResult

/** Text for the "Advanced player tracking" section of Settings. Plain language, pure, no Android types. */
object TrackingCopy {
    const val TITLE = "Track apps that don't announce themselves"
    const val SUPPORTING =
        "Finds players that never tell Paraband they are playing, so the equalizer can reach them too. " +
            "It needs one permission that Android only lets you grant from a computer or with Shizuku."
    const val WHY = "Android keeps this permission out of the normal prompts. Paraband only uses it to read which apps are playing sound."
    const val NEEDS_COMPUTER = "Setup needs a computer once. Connect the phone with USB debugging on, then run the command."
    const val COPY_LABEL = "Copy"
    const val COPIED = "Copied"
    const val SHIZUKU_LABEL = "Use Shizuku"
    const val REBOOT = "Reboot the phone once."

    fun title(): String = UiStrings.s(R.string.tracking_title, TITLE)
    fun supporting(): String = UiStrings.s(R.string.tracking_supporting, SUPPORTING)
    fun why(): String = UiStrings.s(R.string.tracking_why, WHY)
    fun needsComputer(): String = UiStrings.s(R.string.tracking_needs_computer, NEEDS_COMPUTER)
    fun copyLabel(): String = UiStrings.s(R.string.copy, COPY_LABEL)
    fun copied(): String = UiStrings.s(R.string.copied, COPIED)
    fun shizukuLabel(): String = UiStrings.s(R.string.tracking_use_shizuku, SHIZUKU_LABEL)
    fun reboot(): String = UiStrings.s(R.string.tracking_reboot, REBOOT)

    fun statusLine(state: TrackingState): String = when (state) {
        TrackingState.Off -> UiStrings.s(R.string.tracking_status_off, "Off")
        TrackingState.NeedsPermission -> UiStrings.s(R.string.tracking_status_needs_permission, "Needs a permission before it can work.")
        is TrackingState.Working ->
            if (state.count == 1) UiStrings.s(R.string.tracking_status_working_one, "Working. Watching 1 app that is playing.")
            else UiStrings.s(R.string.tracking_status_working_other, "Working. Watching %d apps that are playing.", state.count)
        TrackingState.NeedsReboot -> reboot()
        is TrackingState.Unsupported -> UiStrings.s(R.string.tracking_status_unsupported, "Not supported on this phone: %s", state.reason)
    }

    fun adbCommand(packageName: String): String = "adb shell pm grant $packageName android.permission.DUMP"

    fun shizukuMessage(result: GrantResult): String = when (result) {
        GrantResult.Granted -> UiStrings.s(R.string.tracking_granted, "Done. Tracking will start in a moment.")
        is GrantResult.Failed -> if (result.output.isBlank()) UiStrings.s(R.string.tracking_shizuku_failed, "Shizuku could not grant the permission.")
        else UiStrings.s(R.string.tracking_shizuku_failed_detail, "Shizuku could not grant the permission: %s", result.output)
        GrantResult.NotInstalled -> UiStrings.s(R.string.tracking_shizuku_not_installed, "Shizuku is not installed. Install the Shizuku app, or use the command above.")
        GrantResult.NotRunning -> UiStrings.s(R.string.tracking_shizuku_not_running, "Shizuku is not running. Open the Shizuku app and start it, then try again.")
        GrantResult.Refused -> UiStrings.s(R.string.tracking_shizuku_refused, "Shizuku refused. Allow Paraband in the Shizuku app and try again.")
    }
}
