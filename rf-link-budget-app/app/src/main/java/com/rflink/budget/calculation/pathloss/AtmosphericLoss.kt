package com.rflink.budget.calculation.pathloss

object AtmosphericLoss {

    private const val OXYGEN_ATTENUATION_DB_KM = 0.00721
    private const val WATER_VAPOR_ATTENUATION_DB_KM_PER_GM3 = 0.0173

    fun calculate(
        frequencyGHz: Double,
        distanceKm: Double,
        waterVaporDensityGm3: Double = 7.5
    ): Double {
        require(frequencyGHz > 0) { "Frequency must be positive" }
        require(distanceKm > 0) { "Distance must be positive" }

        val oxygenLoss = OXYGEN_ATTENUATION_DB_KM * distanceKm
        val waterVaporLoss = WATER_VAPOR_ATTENUATION_DB_KM_PER_GM3 * waterVaporDensityGm3 * distanceKm

        val totalAtmosphericLoss = oxygenLoss + waterVaporLoss

        if (frequencyGHz > 60) {
            return calculateDetailedAtmosphericLoss(frequencyGHz, distanceKm, waterVaporDensityGm3)
        }

        return totalAtmosphericLoss
    }

    private fun calculateDetailedAtmosphericLoss(
        frequencyGHz: Double,
        distanceKm: Double,
        waterVaporDensityGm3: Double
    ): Double {
        val oxygenAttenCoeff = calculateOxygenAttenuationCoeff(frequencyGHz)
        val waterVaporAttenCoeff = calculateWaterVaporAttenuationCoeff(frequencyGHz)

        val oxygenLoss = oxygenAttenCoeff * distanceKm
        val waterVaporLoss = waterVaporAttenCoeff * waterVaporDensityGm3 * distanceKm

        return oxygenLoss + waterVaporLoss
    }

    private fun calculateOxygenAttenuationCoeff(frequencyGHz: Double): Double {
        val f = frequencyGHz
        val fP = 118.75
        val fP2 = 57.0

        val term1 = (f / fP) * (1 + (f / fP))
        val term2 = (f / fP2) * (1 + (f / fP2))

        val attenuation = 0.00721 * (term1 / (1 + term1) + term2 / (1 + term2))

        return attenuation.coerceAtLeast(0.001)
    }

    private fun calculateWaterVaporAttenuationCoeff(frequencyGHz: Double): Double {
        val f = frequencyGHz
        val fP = 22.235

        val term = (f / fP) * (1 + (f / fP))
        val attenuation = 0.0173 * (term / (1 + term))

        return attenuation.coerceAtLeast(0.001)
    }
}
