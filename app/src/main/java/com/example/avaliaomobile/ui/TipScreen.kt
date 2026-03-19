package com.example.avaliaomobile.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.avaliaomobile.viewmodel.TipViewModel
import java.util.Locale

@Composable
fun TipScreen(
    viewModel: TipViewModel,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {

        Text(
            text = "Tip Calculator",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de valor
        OutlinedTextField(
            value = viewModel.billAmount,
            onValueChange = { viewModel.onBillChange(it) },
            label = { Text("Amount") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Slider + porcentagem
        Text(text = "Custom %")

        Slider(
            value = viewModel.customPercentage,
            onValueChange = { viewModel.onSliderChange(it) },
            valueRange = 0f..30f
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("15%")
            Text("${viewModel.customPercentage.toInt()}%")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // RESULTADOS (duas colunas)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            // Coluna 15%
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Tip")

                Text(
                    text = String.format(
                        Locale.getDefault(),
                        "$ %.2f",
                        viewModel.tip15
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Total")

                Text(
                    text = String.format(
                        Locale.getDefault(),
                        "$ %.2f",
                        viewModel.total15
                    )
                )
            }

            // Coluna Custom
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Tip")

                Text(
                    text = String.format(
                        Locale.getDefault(),
                        "$ %.2f",
                        viewModel.tipCustom
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Total")

                Text(
                    text = String.format(
                        Locale.getDefault(),
                        "$ %.2f",
                        viewModel.totalCustom
                    )
                )
            }
        }
    }
}