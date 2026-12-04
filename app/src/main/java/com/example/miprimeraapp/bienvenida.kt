package com.example.miprimeraapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Splash(modifier: Modifier = Modifier) {
    var enSplash by remember { mutableStateOf(true) }

    if (enSplash) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFF000000)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Imagen de Software
                Image(
                    painter = painterResource(id = R.drawable.software_image),
                    contentDescription = "Imagen de un Software",
                    modifier = Modifier
                        .size(250.dp)
                        .padding(bottom = 20.dp),
                    contentScale = ContentScale.Crop
                )
                // Botón para pasar a la pantalla principal
                Button(
                    onClick = { enSplash = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC4D7F2))
                ) {
                    Text(
                        text = "Continuar",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    } else {
        MyMenu()
    }

}