package com.rflink.budget.calculation

import com.rflink.budget.domain.model.*
import org.junit.Assert.*
import org.junit.Test

class LinkBudgetCalculatorTest {

    private val calculator = LinkBudgetCalculator()

    @Test
    fun `calculateLink returns positive link margin for strong signal`() {
        val config = LinkConfig(
            transmitter = TransmitterParams(
                power = 30.0,
                antennaGain = 20.0,
                cableLoss = 1.0,
                frequencyMHz = 5800.0
            ),
            receiver = ReceiverParams(
                sensitivity = -80.0,
                antennaGain = 20.0,
                cableLoss = 1.0,
                frequencyMHz = 5800.0
            ),
            pathParams = PathParams(
                distanceKm = 1.0,
                includeFreeSpaceLoss = true
            )
        )

        val result = calculator.calculateLink(config)

        assertTrue(result.linkMarginDb > 0)
        assertTrue(result.isLinkViable)
    }

    @Test
    fun `calculateLink returns negative link margin for weak signal`() {
        val config = LinkConfig(
            transmitter = TransmitterParams(
                power = 0.0,
                antennaGain = 0.0,
                cableLoss = 5.0,
                frequencyMHz = 5800.0
            ),
            receiver = ReceiverParams(
                sensitivity = -80.0,
                antennaGain = 0.0,
                cableLoss = 5.0,
                frequencyMHz = 5800.0
            ),
            pathParams = PathParams(
                distanceKm = 10.0,
                includeFreeSpaceLoss = true
            )
        )

        val result = calculator.calculateLink(config)

        assertTrue(result.linkMarginDb < 0)
        assertFalse(result.isLinkViable)
    }
}
