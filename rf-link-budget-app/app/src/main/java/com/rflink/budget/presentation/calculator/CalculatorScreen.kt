package com.rflink.budget.presentation.calculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.rflink.budget.presentation.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Link Budget Calculator") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ParameterInputCard(title = "Transmitter Parameters") {
                ParameterInputField(
                    label = "Transmit Power",
                    value = uiState.transmitterParams.power.toString(),
                    onValueChange = { viewModel.updateTxPower(it.toDoubleOrNull() ?: 0.0) },
                    suffix = "dBm"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterInputField(
                    label = "TX Antenna Gain",
                    value = uiState.transmitterParams.antennaGain.toString(),
                    onValueChange = { viewModel.updateTxGain(it.toDoubleOrNull() ?: 0.0) },
                    suffix = "dBi"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterInputField(
                    label = "TX Cable Loss",
                    value = uiState.transmitterParams.cableLoss.toString(),
                    onValueChange = { viewModel.updateTxCableLoss(it.toDoubleOrNull() ?: 0.0) },
                    suffix = "dB"
                )
            }

            ParameterInputCard(title = "Path Parameters") {
                ParameterInputField(
                    label = "Distance",
                    value = uiState.pathParams.distanceKm.toString(),
                    onValueChange = { viewModel.updateDistance(it.toDoubleOrNull() ?: 1.0) },
                    suffix = "km"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterInputField(
                    label = "Frequency",
                    value = uiState.transmitterParams.frequencyMHz.toString(),
                    onValueChange = { viewModel.updateFrequency(it.toDoubleOrNull() ?: 5800.0) },
                    suffix = "MHz"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterSwitch(
                    label = "Include Free Space Loss",
                    checked = uiState.pathParams.includeFreeSpaceLoss,
                    onCheckedChange = { viewModel.updateIncludeFSPL(it) }
                )
                ParameterSwitch(
                    label = "Include Rain Loss",
                    checked = uiState.pathParams.includeRainLoss,
                    onCheckedChange = { viewModel.updateIncludeRain(it) }
                )
            }

            ParameterInputCard(title = "Receiver Parameters") {
                ParameterInputField(
                    label = "RX Sensitivity",
                    value = uiState.receiverParams.sensitivity.toString(),
                    onValueChange = { viewModel.updateRxSensitivity(it.toDoubleOrNull() ?: -80.0) },
                    suffix = "dBm"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterInputField(
                    label = "RX Antenna Gain",
                    value = uiState.receiverParams.antennaGain.toString(),
                    onValueChange = { viewModel.updateRxGain(it.toDoubleOrNull() ?: 0.0) },
                    suffix = "dBi"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ParameterInputField(
                    label = "RX Cable Loss",
                    value = uiState.receiverParams.cableLoss.toString(),
                    onValueChange = { viewModel.updateRxCableLoss(it.toDoubleOrNull() ?: 0.0) },
                    suffix = "dB"
                )
            }

            Button(
                onClick = { viewModel.calculate() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate Link Budget")
            }

            uiState.calculationResult?.let { result ->
                ResultCard(result = result)

                BudgetWaterfallChart(result = result)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
