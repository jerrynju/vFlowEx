package com.rflink.budget.calculation.pathloss

import kotlin.math.exp
import kotlin.math.pow

object RainAttenuation {

    private val ITU_RAIN_RATE_MAP = mapOf(
        "equatorial" to 42.0,
        "tropical" to 30.0,
        "dry_tropical" to 5.0,
        "mediterranean" to 18.0,
        "temperate" to 15.0,
        "continental" to 25.0,
        "dry_savanna" to 10.0,
        "polar" to 2.0
    )

    fun calculate(
        frequencyGHz: Double,
        distanceKm: Double,
        rainRateMmH: Double,
        polarization: String = "horizontal"
    ): Double {
        if (rainRateMmH <= 0 || frequencyGHz < 4.0) {
            return 0.0
        }

        val specificAttenuation = calculateSpecificAttenuation(frequencyGHz, rainRateMmH, polarization)
        val pathReductionFactor = calculatePathReductionFactor(frequencyGHz, distanceKm, rainRateMmH)

        return specificAttenuation * distanceKm * pathReductionFactor
    }

    fun calculateWithClimateZone(
        frequencyGHz: Double,
        distanceKm: Double,
        climateZone: String,
        polarization: String = "horizontal"
    ): Double {
        val rainRate = ITU_RAIN_RATE_MAP[climateZone.lowercase()] ?: 15.0
        return calculate(frequencyGHz, distanceKm, rainRate, polarization)
    }

    private fun calculateSpecificAttenuation(
        frequencyGHz: Double,
        rainRateMmH: Double,
        polarization: String
    ): Double {
        val kH = 0.000038 * frequencyGHz.pow(0.903)
        val alphaH = 1.276 - 0.00239 * frequencyGHz + 0.0000634 * frequencyGHz.pow(2)

        val kV = 0.000033 * frequencyGHz.pow(0.899)
        val alphaV = 0.893 - 0.000598 * frequencyGHz + 0.000138 * frequencyGHz.pow(2)

        val k = if (polarization.lowercase() == "horizontal") kH else kV
        val alpha = if (polarization.lowercase() == "horizontal") alphaH else alphaV

        return k * rainRateMmH.pow(alpha)
    }

    private fun calculatePathReductionFactor(
        frequencyGHz: Double,
        distanceKm: Double,
        rainRateMmH: Double
    ): Double {
        val referenceRainRate = 0.01
        val r0 = referenceRainRate * distanceKm

        if (r0 < 0) return 1.0

        val d0 = 35.0 * exp(-0.015 * rainRateMmH)
        val r = rainRateMmH * distanceKm

        return if (r <= r0) {
            1.0
        } else {
            (d0 / distanceKm).coerceIn(0.0, 1.0)
        }
    }
}
