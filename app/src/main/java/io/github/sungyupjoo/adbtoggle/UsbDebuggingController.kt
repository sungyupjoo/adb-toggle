package io.github.sungyupjoo.adbtoggle

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.provider.Settings

class UsbDebuggingController(private val context: Context) {
    enum class State(val toggleTarget: Int?) {
        ON(0), OFF(1), NO_PERMISSION(null), UNKNOWN(null)
    }

    fun read(): State {
        if (context.checkSelfPermission(Manifest.permission.WRITE_SECURE_SETTINGS) !=
            PackageManager.PERMISSION_GRANTED
        ) return State.NO_PERMISSION

        return try {
            when (Settings.Global.getInt(context.contentResolver, Settings.Global.ADB_ENABLED, -1)) {
                1 -> State.ON
                0 -> State.OFF
                else -> State.UNKNOWN
            }
        } catch (_: SecurityException) {
            State.UNKNOWN
        }
    }

    fun toggle(current: State): State {
        val target = current.toggleTarget ?: return current
        return try {
            if (Settings.Global.putInt(context.contentResolver, Settings.Global.ADB_ENABLED, target)) {
                read()
            } else State.UNKNOWN
        } catch (_: SecurityException) {
            State.UNKNOWN
        }
    }
}
