package com.rflink.budget.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rflink.budget.domain.model.CalculationResult

@Composable
fun BudgetWaterfallChart(
    result: CalculationResult,
    modifier: Modifier = Modifier
) {
    val positiveColor = Color(0xFF4CAF50)
    val negativeColor = Color(0xFFF44336)
    val neutralColor = Color(0xFF2196F3)
    val backgroundColor = MaterialTheme.colorScheme.surfaceVariant
    val textColor = MaterialTheme.colorScheme.onSurfaceVariant

    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Budget Waterfall",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {
                drawWaterfallChart(
                    items = result.budgetBreakdown,
                    positiveColor = positiveColor,
                    negativeColor = negativeColor,
                    neutralColor = neutralColor,
                    backgroundColor = backgroundColor,
                    textColor = textColor
                )
            }
        }
    }
}

private fun DrawScope.drawWaterfallChart(
    items: List<com.rflink.budget.domain.model.BudgetItem>,
    positiveColor: Color,
    negativeColor: Color,
    neutralColor: Color,
    backgroundColor: Color,
    textColor: Color
) {
    val labelWidth = 120.dp.toPx()
    val valueWidth = 80.dp.toPx()
    val padding = 8.dp.toPx()
    val chartWidth = size.width - labelWidth - valueWidth - padding * 2

    val allValues = items.map { it.valueDb }
    val maxValue = allValues.maxOrNull() ?: 100.0
    val minValue = allValues.minOrNull() ?: -100.0
    val valueRange = maxValue - minValue
    val scaledRange = valueRange.takeIf { it > 0 } ?: 200.0

    val itemHeight = 30.dp.toPx()
    val itemSpacing = 8.dp.toPx()

    var currentY = 16.dp.toPx()

    items.forEach { item ->
        val color = when {
            item.valueDb > 0 -> positiveColor
            item.valueDb < 0 -> negativeColor
            else -> neutralColor
        }

        val relativeValue = item.valueDb - minValue
        val barWidth = (relativeValue / scaledRange * chartWidth).toFloat()
        val startX = labelWidth + padding

        drawRect(
            color = color,
            topLeft = Offset(startX, currentY),
            size = androidx.compose.ui.geometry.Size(barWidth.coerceAtLeast(4f), itemHeight)
        )

        drawContext.canvas.nativeCanvas.drawText(
            item.name,
            padding,
            currentY + itemHeight / 2 + 4.dp.toPx(),
            android.graphics.Paint().apply {
                this.color = textColor.toArgb()
                this.textSize = 12.sp.toPx()
                this.isAntiAlias = true
            }
        )

        drawContext.canvas.nativeCanvas.drawText(
            "%+.1f dB".format(item.valueDb),
            labelWidth + chartWidth + padding * 2,
            currentY + itemHeight / 2 + 4.dp.toPx(),
            android.graphics.Paint().apply {
                this.color = textColor.toArgb()
                this.textSize = 12.sp.toPx()
                this.isAntiAlias = true
            }
        )

        currentY += itemHeight + itemSpacing
    }
}
