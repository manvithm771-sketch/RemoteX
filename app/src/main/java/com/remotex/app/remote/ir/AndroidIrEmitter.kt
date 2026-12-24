package com.remotex.app.remote.ir

import android.content.Context
import android.hardware.ConsumerIrManager

sealed class IrResult {
    data object HardwareUnavailable : IrResult()
    data object InvalidSignal : IrResult()
    data object Transmitted : IrResult()
}

/**
 * Android's built-in consumer-IR API.
 *
 * This class can emit a waveform only on phones containing an IR transmitter.
 * It deliberately does not invent GSH7851 command codes. A verified carrier
 * frequency and pulse pattern must be supplied after the original remote's
 * signal has been measured with suitable IR test equipment.
 */
class AndroidIrEmitter(context: Context) {
    private val manager =
        context.getSystemService(Context.CONSUMER_IR_SERVICE) as? ConsumerIrManager

    fun hasEmitter(): Boolean = manager?.hasIrEmitter() == true

    fun transmit(frequencyHz: Int, patternMicros: IntArray): IrResult {
        val irManager = manager ?: return IrResult.HardwareUnavailable
        if (!irManager.hasIrEmitter()) return IrResult.HardwareUnavailable
        if (frequencyHz <= 0 || patternMicros.isEmpty() ||
            patternMicros.size % 2 != 0 ||
            patternMicros.any { it <= 0 }
        ) {
            return IrResult.InvalidSignal
        }

        irManager.transmit(frequencyHz, patternMicros)
        return IrResult.Transmitted
    }
}
