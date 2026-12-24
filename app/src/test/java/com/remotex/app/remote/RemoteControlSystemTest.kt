package com.remotex.app.remote

import com.remotex.app.remote.ir.Gsh7851IrProfile
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class RemoteControlSystemTest {
    @Test
    fun commandSetContainsAllFortyRemoteKeys() {
        assertEquals(40, RemoteCommand.values().size)
    }

    @Test
    fun unconfiguredTransportNeverClaimsCommandWasSent() {
        val system = RemoteControlSystem(UnconfiguredRemoteTransport())
        val result = system.execute(RemoteCommand.POWER)
        assertFalse(result.success)
        assertFalse(result.transportAccepted)
    }

    @Test
    fun gsh7851ProfileDoesNotContainGuessedCodes() {
        assertEquals("Padget GSH7851", Gsh7851IrProfile.DEVICE_MODEL)
        assertEquals(0, Gsh7851IrProfile.commands.size)
    }
}
