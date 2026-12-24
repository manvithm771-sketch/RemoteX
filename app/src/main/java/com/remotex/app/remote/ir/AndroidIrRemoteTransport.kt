package com.remotex.app.remote.ir

import com.remotex.app.remote.RemoteCommand
import com.remotex.app.remote.RemoteCommandResult
import com.remotex.app.remote.RemoteTransport
import com.remotex.app.remote.TransportAvailability

/** A measured IR waveform: carrier frequency in Hz and alternating mark/space durations in microseconds. */
data class IrSignal(
    val carrierFrequencyHz: Int,
    val durationsMicros: IntArray
) {
    fun isValid(): Boolean =
        carrierFrequencyHz in 20_000..60_000 &&
            durationsMicros.isNotEmpty() &&
            durationsMicros.size % 2 == 0 &&
            durationsMicros.all { it in 1..100_000 }
}

/**
 * Intentionally empty until waveforms are captured from the user's exact GSH7851 remote.
 * Do not fill this with codes for a different Sun Direct receiver.
 */
object Gsh7851IrProfile {
    const val DEVICE_MODEL = "Padget GSH7851"
    val commands: Map<RemoteCommand, IrSignal> = emptyMap()
}

class AndroidIrRemoteTransport(
    private val emitter: AndroidIrEmitter,
    private val commands: Map<RemoteCommand, IrSignal> = Gsh7851IrProfile.commands
) : RemoteTransport {

    override val availability: TransportAvailability
        get() = when {
            !emitter.hasEmitter() -> TransportAvailability.UNAVAILABLE
            commands.isEmpty() -> TransportAvailability.NOT_CONFIGURED
            else -> TransportAvailability.READY
        }

    override fun send(command: RemoteCommand): RemoteCommandResult {
        if (!emitter.hasEmitter()) {
            return RemoteCommandResult(false, "No built-in IR transmitter is available on this phone.")
        }
        val signal = commands[command]
            ?: return RemoteCommandResult(false, "${command.name}: GSH7851 IR code has not been measured yet.")
        if (!signal.isValid()) {
            return RemoteCommandResult(false, "${command.name}: stored IR waveform failed validation.")
        }

        return when (emitter.transmit(signal.carrierFrequencyHz, signal.durationsMicros)) {
            IrResult.HardwareUnavailable ->
                RemoteCommandResult(false, "IR transmitter became unavailable.")
            IrResult.InvalidSignal ->
                RemoteCommandResult(false, "IR waveform rejected as invalid.")
            IrResult.Transmitted ->
                RemoteCommandResult(
                    success = true,
                    message = "${command.name}: IR transmit request accepted by Android. Receiver response is not yet confirmed.",
                    transportAccepted = true
                )
        }
    }
}
