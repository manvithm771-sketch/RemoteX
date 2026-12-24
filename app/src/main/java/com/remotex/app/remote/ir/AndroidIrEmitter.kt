package com.remotex.app.remote.ir

import android.content.Context
import android.hardware.ConsumerIrManager

sealed class IrResult {
    data object HardwareUnavailable : IrResult()
    data object InvalidSignal : IrResult()
    data object Transmitted : IrResult()
    data class Failed(val reason: String) : IrResult()
}

/** Thin adapter over Android Consumer IR. Transmitted means Android accepted the API request, not that the receiver reacted. */
class AndroidIrEmitter(context: Context) {
    private val manager = context.getSystemService(Context.CONSUMER_IR_SERVICE) as? ConsumerIrManager

    fun hasEmitter(): Boolean = manager?.hasIrEmitter() == true

    fun supportedCarrierRanges(): List<Pair<Int, Int>> {
        val irManager = manager ?: return emptyList()
        if (!irManager.hasIrEmitter()) return emptyList()
        return try {
            irManager.carrierFrequencies?.map { it.minFrequency to it.maxFrequency }.orEmpty()
        } catch (_: RuntimeException) {
            emptyList()
        }
    }

    fun transmit(frequencyHz: Int, patternMicros: IntArray): IrResult {
        val irManager = manager ?: return IrResult.HardwareUnavailable
        if (!irManager.hasIrEmitter()) return IrResult.HardwareUnavailable
        if (frequencyHz !in 20_000..60_000 || patternMicros.isEmpty() ||
            patternMicros.size % 2 != 0 || patternMicros.any { it !in 1..100_000 }) {
            return IrResult.InvalidSignal
        }
        val supported = supportedCarrierRanges()
        if (supported.isNotEmpty() && supported.none { frequencyHz in it.first..it.second }) {
            return IrResult.Failed("Carrier frequency is outside this phone's supported range.")
        }
        return try {
            irManager.transmit(frequencyHz, patternMicros)
            IrResult.Transmitted
        } catch (error: RuntimeException) {
            IrResult.Failed(error.message ?: "Android IR transmission failed.")
        } catch (error: SecurityException) {
            IrResult.Failed(error.message ?: "IR permission was denied.")
        }
    }
}
