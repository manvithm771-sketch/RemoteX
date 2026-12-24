package com.remotex.app.remote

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

enum class TransportAvailability { NOT_CONFIGURED, READY, UNAVAILABLE }

data class RemoteCommandResult(
    val success: Boolean,
    val message: String,
    val transportAccepted: Boolean = false
)

/** Synchronous because Android ConsumerIrManager.transmit is a synchronous API. */
interface RemoteTransport {
    val availability: TransportAvailability
    fun send(command: RemoteCommand): RemoteCommandResult
}

class UnconfiguredRemoteTransport : RemoteTransport {
    override val availability = TransportAvailability.NOT_CONFIGURED
    override fun send(command: RemoteCommand) = RemoteCommandResult(
        success = false,
        message = "${command.name}: no compatible transport is configured"
    )
}

/** The UI calls this single entry point; device protocols stay outside Compose. */
class RemoteControlSystem(
    private val transport: RemoteTransport = UnconfiguredRemoteTransport()
) {
    fun execute(command: RemoteCommand): RemoteCommandResult = transport.send(command)
    fun availability(): TransportAvailability = transport.availability
}
