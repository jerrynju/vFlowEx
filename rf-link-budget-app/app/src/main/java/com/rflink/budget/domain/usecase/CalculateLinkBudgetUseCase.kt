package com.rflink.budget.domain.usecase

import com.rflink.budget.calculation.LinkBudgetCalculator
import com.rflink.budget.domain.model.*
import javax.inject.Inject

class CalculateLinkBudgetUseCase @Inject constructor(
    private val calculator: LinkBudgetCalculator
) {

    fun calculateSingleLink(config: LinkConfig): CalculationResult {
        return calculator.calculateLink(config)
    }

    fun calculateBothDirections(project: Project): BudgetBreakdown {
        return calculator.calculateBothDirections(project.uplink, project.downlink)
    }

    fun calculateUplink(project: Project): CalculationResult {
        return calculator.calculateLink(project.uplink)
    }

    fun calculateDownlink(project: Project): CalculationResult {
        return calculator.calculateLink(project.downlink)
    }

    fun compareLinks(project: Project): LinkComparisonResult {
        val uplinkResult = calculator.calculateLink(project.uplink)
        val downlinkResult = calculator.calculateLink(project.downlink)

        return LinkComparisonResult(
            uplink = uplinkResult,
            downlink = downlinkResult,
            difference = uplinkResult.linkMarginDb - downlinkResult.linkMarginDb,
            recommendedDirection = if (uplinkResult.linkMarginDb > downlinkResult.linkMarginDb) "Uplink" else "Downlink"
        )
    }
}

data class LinkComparisonResult(
    val uplink: CalculationResult,
    val downlink: CalculationResult,
    val difference: Double,
    val recommendedDirection: String
)
