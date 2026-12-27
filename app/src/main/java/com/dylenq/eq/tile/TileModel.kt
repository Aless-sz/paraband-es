package com.dylenq.eq.tile

import com.dylenq.eq.R
import com.dylenq.eq.service.ServiceStatus
import com.dylenq.eq.ui.UiStrings

/** What the Quick Settings tile shows. Pure, so the JVM can test it. */
data class TileModel(val state: State, val label: String, val subtitle: String) {
    enum class State { ACTIVE, INACTIVE, UNAVAILABLE }

    /** A tap does nothing while the tile is unavailable. */
    val canToggle: Boolean get() = state != State.UNAVAILABLE

    companion object {
        const val LABEL = "Paraband"
        const val ON = "On"
        const val BYPASSED = "Bypassed"
        const val UNAVAILABLE = "Unavailable"

        /** Shown when the core could not be loaded and there is no status to read. */
        private fun appLabel() = UiStrings.s(R.string.eq_app_label, LABEL)

        val Unavailable: TileModel
            get() = TileModel(State.UNAVAILABLE, appLabel(), UiStrings.s(R.string.tile_unavailable, UNAVAILABLE))

        fun from(status: ServiceStatus): TileModel = when {
            status.unavailable -> Unavailable
            status.bypass -> TileModel(State.INACTIVE, appLabel(), UiStrings.s(R.string.tile_bypassed, BYPASSED))
            else -> TileModel(State.ACTIVE, appLabel(), UiStrings.s(R.string.tile_on, ON))
        }
    }
}
