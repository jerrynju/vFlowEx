package com.rflink.budget.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class LinkConfig(
    val transmitter: TransmitterParams,
    val receiver: ReceiverParams,
    val pathParams: PathParams,
    val additionalLosses: AdditionalLosses = AdditionalLosses()
)

@Serializable
data class TransmitterParams(
    val power: Double = 30.0,
    val antennaGain: Double = 0.0,
    val cableLoss: Double = 0.5,
    val connectorLoss: Double = 0.2,
    val waveguideLoss: Double = 0.0,
    val frequencyMHz: Double = 5800.0
)

@Serializable
data class ReceiverParams(
    val sensitivity: Double = -80.0,
    val antennaGain: Double = 0.0,
    val cableLoss: Double = 0.5,
    val connectorLoss: Double = 0.2,
    val systemNoiseTemp: Double = 290.0,
    val frequencyMHz: Double = 5800.0
)

@Serializable
data class PathParams(
    val distanceKm: Double = 1.0,
    val includeFreeSpaceLoss: Boolean = true,
    val includeAtmosphericLoss: Boolean = false,
    val includeRainLoss: Boolean = false,
    val rainRateMmH: Double = 0.0,
    val includeFogLoss: Boolean = false,
    val fogDensityGm3: Double = 0.0,
    val polarization: Polarization = Polarization.HORIZONTAL,
    val climateZone: ClimateZone = ClimateZone.TEMPERATE
)

@Serializable
data class AdditionalLosses(
    val miscellaneousLoss: Double = 0.0,
    val vegetationLoss: Double = 0.0,
    val buildingLoss: Double = 0.0,
    val fresnelLoss: Double = 0.0
)
