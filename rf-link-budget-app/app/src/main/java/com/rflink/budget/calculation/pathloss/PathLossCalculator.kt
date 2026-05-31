package com.rflink.budget.calculation.pathloss

import com.rflink.budget.domain.model.*

object PathLossCalculator {

    fun calculate(config: LinkConfig): PathLossBreakdown {
        val frequencyGHz = config.transmitter.frequencyMHz / 1000.0
        val distanceKm = config.pathParams.distanceKm

        var totalLoss = 0.0

        val freeSpaceLoss = if (config.pathParams.includeFreeSpaceLoss) {
            FreeSpaceLoss.calculate(config.transmitter.frequencyMHz, distanceKm)
        } else {
            0.0
        }
        totalLoss += freeSpaceLoss

        val atmosphericLoss = if (config.pathParams.includeAtmosphericLoss) {
            AtmosphericLoss.calculate(
                frequencyGHz,
                distanceKm,
                config.pathParams.fogDensityGm3
            )
        } else {
            0.0
        }
        totalLoss += atmosphericLoss

        val rainLoss = if (config.pathParams.includeRainLoss) {
            RainAttenuation.calculateWithClimateZone(
                frequencyGHz,
                distanceKm,
                config.pathParams.climateZone.name.lowercase(),
                config.pathParams.polarization.name.lowercase()
            )
        } else {
            0.0
        }
        totalLoss += rainLoss

        val fogLoss = if (config.pathParams.includeFogLoss) {
            calculateFogLoss(frequencyGHz, distanceKm, config.pathParams.fogDensityGm3)
        } else {
            0.0
        }
        totalLoss += fogLoss

        val fresnelLoss = config.additionalLosses.fresnelLoss

        return PathLossBreakdown(
            freeSpaceLossDb = freeSpaceLoss,
            atmosphericLossDb = atmosphericLoss,
            rainLossDb = rainLoss,
            fogLossDb = fogLoss,
            fresnelLossDb = fresnelLoss,
            totalPathLossDb = totalLoss + fresnelLoss
        )
    }

    private fun calculateFogLoss(frequencyGHz: Double, distanceKm: Double, fogDensityGm3: Double): Double {
        if (fogDensityGm3 <= 0) return 0.0

        val specificAttenuation = when {
            frequencyGHz < 10 -> 0.001
            frequencyGHz < 30 -> 0.003 * (frequencyGHz / 10)
            frequencyGHz < 60 -> 0.05
            frequencyGHz < 100 -> 0.1 * ((frequencyGHz - 60) / 40 + 1)
            else -> 0.5 * (frequencyGHz / 100)
        }

        return specificAttenuation * fogDensityGm3 * distanceKm
    }
}
