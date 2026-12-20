package io.github.sungyupjoo.adbtoggle

import io.github.sungyupjoo.adbtoggle.UsbDebuggingController.State
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class UsbDebuggingStateTest {
    @Test
    fun toggleTargetsTheOppositeSetting() {
        assertEquals(0, State.ON.toggleTarget)
        assertEquals(1, State.OFF.toggleTarget)
    }

    @Test
    fun missingPermissionOrUnknownStateHasNoWriteTarget() {
        assertNull(State.NO_PERMISSION.toggleTarget)
        assertNull(State.UNKNOWN.toggleTarget)
    }
}
