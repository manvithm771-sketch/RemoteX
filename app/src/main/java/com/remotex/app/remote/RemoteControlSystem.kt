package com.remotex.app.remote

/**
 * Logical commands exposed by the Sun Direct remote UI.
 * These are protocol-independent; a transport must map them to the
 * correct device-specific signal before any real command can be sent.
 */
enum class RemoteCommand {
    MUTE, POWER, MEDIA, RECALL, GUIDE,
    DIGIT_0, DIGIT_1, DIGIT_2, DIGIT_3, DIGIT_4,
    DIGIT_5, DIGIT_6, DIGIT_7, DIGIT_8, DIGIT_9,
    TV_RADIO, REMINDER, FAVOURITE, INFO,
    UP, DOWN, LEFT, RIGHT, OK,
    MENU, EXIT, VOLUME_UP, VOLUME_DOWN,
    LANGUAGE, AUDIO, CHANNEL_UP, CHANNEL_DOWN,
    RECORD, TMS_PLAY_PAUSE, STOP, REWIND, FAST_FORWARD,
    RED, YELLOW, BLUE, GREEN
}

enum class TransportAvailability {
    NOT_CONFIGURED,
    READY,
    UNAVAILABLE
}

data class RemoteCommandResult(
    val success: Boolean,
    val message: String
)

/**
 * Hardware-specific implementations belong behind this interface.
 * For example, a verified Bluetooth or external-bridge implementation.
 */
interface RemoteTransport {
    val availability: TransportAvailability
    suspend fun send(command: RemoteCommand): RemoteCommandResult
}

/**
 * Safe default: never pretends a button was transmitted.
 * Replace only after a real transport has been identified and tested.
 */
class UnconfiguredRemoteTransport : RemoteTransport {
    override val availability = TransportAvailability.NOT_CONFIGURED

    override suspend fun send(command: RemoteCommand) =
        RemoteCommandResult(
            success = false,
            message = "${command.name}: no compatible transport has been configured"
        )
}

/**
 * Single entry point for UI actions. Keeps UI button definitions separate
 * from device protocol and physical-layer implementation.
 */
class RemoteControlSystem(
    private val transport: RemoteTransport = UnconfiguredRemoteTransport()
) {
    suspend fun execute(command: RemoteCommand): RemoteCommandResult =
        transport.send(command)

    fun availability(): TransportAvailability = transport.availability
}
