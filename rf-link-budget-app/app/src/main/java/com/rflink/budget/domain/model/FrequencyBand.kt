package com.rflink.budget.domain.model

enum class FrequencyBand(val displayName: String, val minFreqMHz: Double, val maxFreqMHz: Double) {
    VHF("VHF (30-300 MHz)", 30.0, 300.0),
    UHF("UHF (300-1000 MHz)", 300.0, 1000.0),
    L_BAND("L-Band (1-2 GHz)", 1000.0, 2000.0),
    S_BAND("S-Band (2-4 GHz)", 2000.0, 4000.0),
    C_BAND("C-Band (4-8 GHz)", 4000.0, 8000.0),
    X_BAND("X-Band (8-12 GHz)", 8000.0, 12000.0),
    KU_BAND("Ku-Band (12-18 GHz)", 12000.0, 18000.0),
    K_BAND("K-Band (18-27 GHz)", 18000.0, 27000.0),
    KA_BAND("Ka-Band (27-40 GHz)", 27000.0, 40000.0),
    V_BAND("V-Band (40-75 GHz)", 40000.0, 75000.0),
    W_BAND("W-Band (75-110 GHz)", 75000.0, 110000.0),
    CUSTOM("Custom", 0.0, Double.MAX_VALUE);

    companion object {
        fun fromFrequency(frequencyMHz: Double): FrequencyBand {
            return entries.firstOrNull {
                frequencyMHz >= it.minFreqMHz && frequencyMHz < it.maxFreqMHz
            } ?: CUSTOM
        }
    }
}

enum class Polarization(val displayName: String) {
    HORIZONTAL("Horizontal"),
    VERTICAL("Vertical"),
    CIRCULAR_LH("Circular LH"),
    CIRCULAR_RH("Circular RH")
}

enum class ClimateZone(val displayName: String) {
    EQUATORIAL("Equatorial"),
    TROPICAL("Tropical"),
    DRY_TROPICAL("Dry Tropical"),
    MEDITERRANEAN("Mediterranean"),
    TEMPERATE("Temperate"),
    CONTINENTAL("Continental"),
    DRY_SAVANNA("Dry Savanna"),
    POLAR("Polar")
}
