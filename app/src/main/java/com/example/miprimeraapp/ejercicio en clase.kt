package com.example.miprimeraapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Ejer1(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Gray),
        contentAlignment = Alignment.Center
    ) {
        // Cuatro cajas en 2 filas y 2 columnas
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Primer fila (Rojo y Amarillo)
            Row(
                modifier = Modifier
                    .weight(1f) // ocupa la mitad vertical
                    .fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f) // mitad horizontal
                        .fillMaxHeight()
                        .background(Color.Red)
                ){
                    Text(
                        text = "1",
                        fontSize = 100.sp,
                        color = Color.White
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color.Yellow)
                ){
                    Text(
                        text = "2",
                        fontSize = 100.sp,
                        color = Color.White
                    )
                }
            }

            // Segunda fila (Verde y Azul)
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color.Green)
                ){
                    Text(
                        text = "3",
                        fontSize = 100.sp,
                        color = Color.White
                    )
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color.Blue)
                ){
                    Text(
                        text = "4",
                        fontSize = 100.sp,
                        color = Color.White
                    )
                }
            }
        }

        // Quinta caja (en el centro, sobre los 4 colores)
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color.Magenta)
        ){
            Box(modifier = Modifier
                .align(Alignment.Center)

            )
            Text(
                text = "5",
                fontSize = 100.sp,
                color = Color.White
            )
        }
    }
}

