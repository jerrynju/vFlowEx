package com.rflink.budget.calculation.pathloss

import kotlin.math.log10

object FreeSpaceLoss {

    fun calculate(frequencyMHz: Double, distanceKm: Double): Double {
        require(frequencyMHz > 0) { "Frequency must be positive" }
        require(distanceKm > 0) { "Distance must be positive" }

        val frequencyGHz = frequencyMHz / 1000.0
        val fspl = 20 * log10(distanceKm) + 20 * log10(frequencyGHz) + 32.44
        return fspl
    }

    fun calculateFromFieldStrength(fieldStrengthVpm: Double, impedance: Double = 377.0): Double {
        val powerDensity = (fieldStrengthVpm * fieldStrengthVpm) / impedance
        val powerMw = powerDensity * 10000.0
        return 10 * log10(powerMw)
    }
}
