package com.iessanalberto.dam2.gestionies.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun CarroSlider(
    carro: String,
    libres: Int,
    seleccionados: Int,
    onValueChange: (Int) -> Unit
) {
    Column(
        modifier = Modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Reservados: – $seleccionados / $libres",
            fontWeight = FontWeight.Medium
        )

        Slider(
            value = seleccionados.toFloat(),
            onValueChange = { onValueChange(it.toInt()) },
            valueRange = 0f..libres.toFloat(),
            steps = if (libres > 1) libres - 1 else 0
        )
    }
}
