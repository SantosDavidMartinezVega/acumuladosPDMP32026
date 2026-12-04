package com.example.miprimeraapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MyMenu(modifier: Modifier = Modifier) {
    var optionSeleccionada by remember { mutableIntStateOf(0) }
    val titulos = listOf("Menu", "Imagenes", "Saludo", "Tarjetas")

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.LightGray)
    ) {
        // Barra de menú superior
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .background(Color(0xFFC3DFE0)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            titulos.forEachIndexed { index, titulo ->
                val esSeleccionada = (index == optionSeleccionada)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { optionSeleccionada = index }
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = titulo,
                        color = if (esSeleccionada) Color.Blue else Color.Black,
                        fontWeight = if (esSeleccionada) FontWeight.Bold else FontWeight.Normal,
                        fontSize = 14.sp
                    )
                }
            }
        }

        // Contenido según la opción seleccionada
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            when (optionSeleccionada) {
                0 -> Ejer1()
                1 -> MyImagen()
                2 -> MyBox()
                3 -> Tarjetas()
            }
        }
    }
}
