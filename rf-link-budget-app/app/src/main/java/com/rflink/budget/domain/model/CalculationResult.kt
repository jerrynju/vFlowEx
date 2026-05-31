package com.rflink.budget.domain.model

data class CalculationResult(
    val receivedPowerDbm: Double,
    val linkMarginDb: Double,
    val snrDb: Double,
    val isLinkViable: Boolean,
    val requiredSnrDb: Double = 10.0,
    val budgetBreakdown: List<BudgetItem>,
    val pathLossBreakdown: PathLossBreakdown
) {
    companion object {
        val EMPTY = CalculationResult(
            receivedPowerDbm = 0.0,
            linkMarginDb = 0.0,
            snrDb = 0.0,
            isLinkViable = false,
            budgetBreakdown = emptyList(),
            pathLossBreakdown = PathLossBreakdown()
        )
    }
}

data class BudgetItem(
    val name: String,
    val valueDb: Double,
    val type: BudgetItemType,
    val order: Int
)

enum class BudgetItemType {
    TRANSMIT_POWER,
    TRANSMIT_GAIN,
    TRANSMIT_LOSS,
    PATH_LOSS,
    RECEIVE_GAIN,
    RECEIVE_LOSS,
    RESULT
}

data class PathLossBreakdown(
    val freeSpaceLossDb: Double = 0.0,
    val atmosphericLossDb: Double = 0.0,
    val rainLossDb: Double = 0.0,
    val fogLossDb: Double = 0.0,
    val fresnelLossDb: Double = 0.0,
    val totalPathLossDb: Double = 0.0
)

data class BudgetBreakdown(
    val uplinkResult: CalculationResult = CalculationResult.EMPTY,
    val downlinkResult: CalculationResult = CalculationResult.EMPTY,
    val summary: BudgetSummary = BudgetSummary()
)

data class BudgetSummary(
    val worstCaseMargin: Double = 0.0,
    val bestCaseMargin: Double = 0.0,
    val averageSnr: Double = 0.0,
    val overallViable: Boolean = false
)
