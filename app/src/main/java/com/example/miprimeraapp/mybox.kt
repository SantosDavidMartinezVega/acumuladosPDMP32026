package com.example.miprimeraapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun MyBox(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .width(150.dp)
            .height(150.dp)
            .background(color = Color.Red)
    ) {
        Text(
            modifier = Modifier.fillMaxSize(),
            text = "Hola Mundo ",
            color = Color.White
        )
        Box(
            modifier = Modifier
                .align(alignment = Alignment.Center)
                .width(150.dp)
                .height(150.dp)
                .background(Color.Blue)
        ) {
            Text(
                text = "Segunda caja",
                color = Color.White
            )
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .align(Alignment.Center)
                    .background(Color.Gray)
            ) {
                Text(
                    modifier = Modifier.fillMaxSize(),
                    text = "Tercera Caja",
                    textAlign = TextAlign.Center,
                    color = Color.White
                )
            }
        }
    }
}
