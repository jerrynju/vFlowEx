package com.rflink.budget.calculation.pathloss

import org.junit.Assert.*
import org.junit.Test

class PathLossTest {

    @Test
    fun `free space loss increases with frequency`() {
        val lowFreqLoss = FreeSpaceLoss.calculate(2400.0, 1.0)
        val highFreqLoss = FreeSpaceLoss.calculate(5800.0, 1.0)

        assertTrue(highFreqLoss > lowFreqLoss)
    }

    @Test
    fun `free space loss increases with distance`() {
        val shortDistanceLoss = FreeSpaceLoss.calculate(5800.0, 1.0)
        val longDistanceLoss = FreeSpaceLoss.calculate(5800.0, 10.0)

        assertTrue(longDistanceLoss > shortDistanceLoss)
    }

    @Test
    fun `free space loss formula is correct for known values`() {
        val loss = FreeSpaceLoss.calculate(1000.0, 1.0)
        val expected = 20 * kotlin.math.log10(1.0) + 20 * kotlin.math.log10(1.0) + 32.44

        assertEquals(expected, loss, 0.01)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `free space loss throws for negative frequency`() {
        FreeSpaceLoss.calculate(-1000.0, 1.0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `free space loss throws for zero distance`() {
        FreeSpaceLoss.calculate(5800.0, 0.0)
    }
}
