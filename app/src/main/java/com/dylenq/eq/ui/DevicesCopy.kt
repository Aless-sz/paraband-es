package com.dylenq.eq.ui

import com.dylenq.eq.R
import com.dylenq.eq.service.DeviceEntry

/** Pure copy and ordering rules for the Settings "Output devices" section. */
object DevicesCopy {
    const val NO_PRESET = "None (keep current sound)"
    const val EMPTY_TITLE = "No devices yet"
    const val EMPTY_BODY = "The list fills as you switch between speakers and headphones."
    const val NOTE = "Devices with no preset keep the current sound. A preset is applied when you switch to that device."
    const val CURRENT = "In use now"

    fun noPreset(): String = UiStrings.s(R.string.devices_no_preset, NO_PRESET)
    fun emptyTitle(): String = UiStrings.s(R.string.devices_empty_title, EMPTY_TITLE)
    fun emptyBody(): String = UiStrings.s(R.string.devices_empty_body, EMPTY_BODY)
    fun note(): String = UiStrings.s(R.string.devices_note, NOTE)
    fun current(): String = UiStrings.s(R.string.devices_current, CURRENT)

    fun countText(n: Int): String =
        if (n == 1) UiStrings.s(R.string.devices_count_one, "1 device")
        else UiStrings.s(R.string.devices_count_other, "%d devices", n)

    /** The device in use first, then most recently seen first, ties by name. */
    fun sorted(devices: List<DeviceEntry>): List<DeviceEntry> =
        devices.sortedWith(
            compareByDescending<DeviceEntry> { it.current }
                .thenByDescending { it.lastSeen }
                .thenBy { it.name.lowercase() }
                .thenBy { it.key },
        )

    /** The picker text for a row. A missing key, or one that no longer resolves in [names], reads as no preset. */
    fun presetText(key: String?, names: Map<String, String>): String =
        if (key == null) noPreset() else names[key] ?: noPreset()
}
