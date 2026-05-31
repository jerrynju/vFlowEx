package com.rflink.budget.presentation.calculator

import androidx.lifecycle.ViewModel
import com.rflink.budget.calculation.LinkBudgetCalculator
import com.rflink.budget.domain.model.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class CalculatorUiState(
    val transmitterParams: TransmitterParams = TransmitterParams(),
    val receiverParams: ReceiverParams = ReceiverParams(),
    val pathParams: PathParams = PathParams(),
    val calculationResult: CalculationResult? = null
)

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val calculator: LinkBudgetCalculator
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    fun updateTxPower(value: Double) {
        _uiState.update {
            it.copy(transmitterParams = it.transmitterParams.copy(power = value))
        }
    }

    fun updateTxGain(value: Double) {
        _uiState.update {
            it.copy(transmitterParams = it.transmitterParams.copy(antennaGain = value))
        }
    }

    fun updateTxCableLoss(value: Double) {
        _uiState.update {
            it.copy(transmitterParams = it.transmitterParams.copy(cableLoss = value))
        }
    }

    fun updateRxSensitivity(value: Double) {
        _uiState.update {
            it.copy(receiverParams = it.receiverParams.copy(sensitivity = value))
        }
    }

    fun updateRxGain(value: Double) {
        _uiState.update {
            it.copy(receiverParams = it.receiverParams.copy(antennaGain = value))
        }
    }

    fun updateRxCableLoss(value: Double) {
        _uiState.update {
            it.copy(receiverParams = it.receiverParams.copy(cableLoss = value))
        }
    }

    fun updateDistance(value: Double) {
        _uiState.update {
            it.copy(pathParams = it.pathParams.copy(distanceKm = value))
        }
    }

    fun updateFrequency(value: Double) {
        _uiState.update {
            it.copy(
                transmitterParams = it.transmitterParams.copy(frequencyMHz = value),
                receiverParams = it.receiverParams.copy(frequencyMHz = value)
            )
        }
    }

    fun updateIncludeFSPL(include: Boolean) {
        _uiState.update {
            it.copy(pathParams = it.pathParams.copy(includeFreeSpaceLoss = include))
        }
    }

    fun updateIncludeRain(include: Boolean) {
        _uiState.update {
            it.copy(pathParams = it.pathParams.copy(includeRainLoss = include))
        }
    }

    fun calculate() {
        val state = _uiState.value
        val config = LinkConfig(
            transmitter = state.transmitterParams,
            receiver = state.receiverParams,
            pathParams = state.pathParams
        )
        val result = calculator.calculateLink(config)
        _uiState.update { it.copy(calculationResult = result) }
    }
}
