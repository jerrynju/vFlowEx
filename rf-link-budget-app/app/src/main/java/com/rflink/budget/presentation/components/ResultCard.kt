package com.rflink.budget.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.rflink.budget.domain.model.CalculationResult

@Composable
fun ResultCard(
    result: CalculationResult,
    modifier: Modifier = Modifier,
    title: String = "Link Budget Result"
) {
    val linkViableColor = if (result.isLinkViable) Color(0xFF388E3C) else Color(0xFFD32F2F)
    val linkViableText = if (result.isLinkViable) "Link Viable" else "Link Not Viable"
    val linkViableIcon = if (result.isLinkViable) Icons.Filled.Check else Icons.Filled.Close

    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                AssistChip(
                    onClick = { },
                    label = { Text(linkViableText) },
                    leadingIcon = {
                        Icon(
                            imageVector = linkViableIcon,
                            contentDescription = null,
                            tint = linkViableColor
                        )
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = linkViableColor.copy(alpha = 0.1f)
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            ResultRow(label = "Received Power", value = "%.2f dBm".format(result.receivedPowerDbm))
            ResultRow(
                label = "Link Margin",
                value = "%.2f dB".format(result.linkMarginDb),
                valueColor = if (result.linkMarginDb > 0) Color(0xFF388E3C) else Color(0xFFD32F2F)
            )
            ResultRow(label = "SNR", value = "%.2f dB".format(result.snrDb))

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Budget Breakdown",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            result.budgetBreakdown.forEach { item ->
                ResultRow(
                    label = item.name,
                    value = "%+.2f dB".format(item.valueDb),
                    labelStyle = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun ResultRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    valueColor: Color = MaterialTheme.colorScheme.onSurface,
    labelStyle: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.bodyMedium
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = labelStyle,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = labelStyle,
            color = valueColor
        )
    }
}
