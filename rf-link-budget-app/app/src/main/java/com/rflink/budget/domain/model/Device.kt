package com.rflink.budget.domain.model

import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Device(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val manufacturer: String = "",
    val model: String = "",
    val category: DeviceCategory,
    val frequencyRangeMin: Double = 0.0,
    val frequencyRangeMax: Double = Double.MAX_VALUE,
    val parameters: Map<String, Double> = emptyMap(),
    val isBuiltIn: Boolean = false
)

enum class DeviceCategory(val displayName: String) {
    ANTENNA("Antenna"),
    AMPLIFIER("Amplifier"),
    TRANSMITTER("Transmitter"),
    RECEIVER("Receiver"),
    FILTER("Filter"),
    CABLE("Cable"),
    CONNECTOR("Connector"),
    WAVEGUIDE("Waveguide"),
    OTHER("Other")
}

object BuiltInDevices {
    val ANTENNAS = listOf(
        Device(
            id = "omni_2_4GHz",
            name = "Omni Antenna 2.4GHz",
            manufacturer = "Generic",
            model = "OMNI-2.4",
            category = DeviceCategory.ANTENNA,
            frequencyRangeMin = 2400.0,
            frequencyRangeMax = 2500.0,
            parameters = mapOf("gain" to 2.0, "beamwidth_h" to 360.0, "beamwidth_v" to 90.0),
            isBuiltIn = true
        ),
        Device(
            id = "patch_5GHz",
            name = "Patch Antenna 5GHz",
            manufacturer = "Generic",
            model = "PATCH-5",
            category = DeviceCategory.ANTENNA,
            frequencyRangeMin = 5150.0,
            frequencyRangeMax = 5850.0,
            parameters = mapOf("gain" to 8.0, "beamwidth_h" to 90.0, "beamwidth_v" to 45.0),
            isBuiltIn = true
        ),
        Device(
            id = "parabolic_24GHz",
            name = "Parabolic Dish 24GHz",
            manufacturer = "Generic",
            model = "PARA-24",
            category = DeviceCategory.ANTENNA,
            frequencyRangeMin = 24000.0,
            frequencyRangeMax = 24500.0,
            parameters = mapOf("gain" to 38.0, "diameter_cm" to 60.0, "efficiency" to 0.55),
            isBuiltIn = true
        )
    )

    fun getAll() = ANTENNAS
}
