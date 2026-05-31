package com.rflink.budget.calculation

import com.rflink.budget.calculation.pathloss.PathLossCalculator
import com.rflink.budget.domain.model.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LinkBudgetCalculator @Inject constructor() {

    private val BOLTZMANN_CONSTANT = 1.38e-23
    private val DEFAULT_BANDWIDTH_HZ = 1e6

    fun calculateLink(config: LinkConfig): CalculationResult {
        val tx = config.transmitter
        val rx = config.receiver

        val txPowerDbm = tx.power
        val txGain = tx.antennaGain
        val txLoss = tx.cableLoss + tx.connectorLoss + tx.waveguideLoss

        val pathLoss = PathLossCalculator.calculate(config)

        val rxGain = rx.antennaGain
        val rxLoss = rx.cableLoss + rx.connectorLoss

        val additionalLoss = config.additionalLosses.miscellaneousLoss +
                config.additionalLosses.vegetationLoss +
                config.additionalLosses.buildingLoss

        val receivedPowerDbm = txPowerDbm + txGain - txLoss - pathLoss.totalPathLossDb + rxGain - rxLoss - additionalLoss

        val linkMarginDb = receivedPowerDbm - rx.sensitivity

        val noisePowerDbm = calculateNoisePower(rx.systemNoiseTemp, DEFAULT_BANDWIDTH_HZ)
        val snrDb = receivedPowerDbm - noisePowerDbm

        val isLinkViable = linkMarginDb > 0 && snrDb > 10.0

        val budgetItems = buildBudgetItems(tx, rx, pathLoss, receivedPowerDbm, additionalLoss)

        return CalculationResult(
            receivedPowerDbm = receivedPowerDbm,
            linkMarginDb = linkMarginDb,
            snrDb = snrDb,
            isLinkViable = isLinkViable,
            budgetBreakdown = budgetItems,
            pathLossBreakdown = pathLoss
        )
    }

    fun calculateBothDirections(uplink: LinkConfig, downlink: LinkConfig): BudgetBreakdown {
        val uplinkResult = calculateLink(uplink)
        val downlinkResult = calculateLink(downlink)

        val worstMargin = minOf(uplinkResult.linkMarginDb, downlinkResult.linkMarginDb)
        val bestMargin = maxOf(uplinkResult.linkMarginDb, downlinkResult.linkMarginDb)
        val avgSnr = (uplinkResult.snrDb + downlinkResult.snrDb) / 2

        val summary = BudgetSummary(
            worstCaseMargin = worstMargin,
            bestCaseMargin = bestMargin,
            averageSnr = avgSnr,
            overallViable = uplinkResult.isLinkViable && downlinkResult.isLinkViable
        )

        return BudgetBreakdown(
            uplinkResult = uplinkResult,
            downlinkResult = downlinkResult,
            summary = summary
        )
    }

    private fun calculateNoisePower(noiseTempK: Double, bandwidthHz: Double): Double {
        val noisePowerWatts = BOLTZMANN_CONSTANT * noiseTempK * bandwidthHz
        val noisePowerDbm = 10 * kotlin.math.log10(noisePowerWatts * 1000)
        return noisePowerDbm
    }

    private fun buildBudgetItems(
        tx: TransmitterParams,
        rx: ReceiverParams,
        pathLoss: PathLossBreakdown,
        receivedPowerDbm: Double,
        additionalLoss: Double
    ): List<BudgetItem> {
        var order = 0
        val items = mutableListOf<BudgetItem>()

        items.add(BudgetItem("TX Power", tx.power, BudgetItemType.TRANSMIT_POWER, order++))
        items.add(BudgetItem("TX Antenna Gain", tx.antennaGain, BudgetItemType.TRANSMIT_GAIN, order++))
        items.add(BudgetItem("TX Cable Loss", -tx.cableLoss, BudgetItemType.TRANSMIT_LOSS, order++))
        items.add(BudgetItem("TX Connector Loss", -tx.connectorLoss, BudgetItemType.TRANSMIT_LOSS, order++))

        if (pathLoss.freeSpaceLossDb > 0) {
            items.add(BudgetItem("Free Space Loss", -pathLoss.freeSpaceLossDb, BudgetItemType.PATH_LOSS, order++))
        }
        if (pathLoss.atmosphericLossDb > 0) {
            items.add(BudgetItem("Atmospheric Loss", -pathLoss.atmosphericLossDb, BudgetItemType.PATH_LOSS, order++))
        }
        if (pathLoss.rainLossDb > 0) {
            items.add(BudgetItem("Rain Loss", -pathLoss.rainLossDb, BudgetItemType.PATH_LOSS, order++))
        }
        if (pathLoss.fogLossDb > 0) {
            items.add(BudgetItem("Fog Loss", -pathLoss.fogLossDb, BudgetItemType.PATH_LOSS, order++))
        }
        if (pathLoss.fresnelLossDb > 0) {
            items.add(BudgetItem("Fresnel Loss", -pathLoss.fresnelLossDb, BudgetItemType.PATH_LOSS, order++))
        }

        items.add(BudgetItem("RX Antenna Gain", rx.antennaGain, BudgetItemType.RECEIVE_GAIN, order++))
        items.add(BudgetItem("RX Cable Loss", -rx.cableLoss, BudgetItemType.RECEIVE_LOSS, order++))
        items.add(BudgetItem("RX Connector Loss", -rx.connectorLoss, BudgetItemType.RECEIVE_LOSS, order++))

        if (additionalLoss > 0) {
            items.add(BudgetItem("Additional Loss", -additionalLoss, BudgetItemType.PATH_LOSS, order++))
        }

        items.add(BudgetItem("RX Power", receivedPowerDbm, BudgetItemType.RESULT, order))

        return items
    }
}
