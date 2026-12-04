package com.example.miprimeraapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Tarjetas(modifier: Modifier = Modifier){
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xffA9A9A9))
            .padding(16.dp)
        , contentAlignment = Alignment.Center
    ){
        Column(
            modifier = Modifier
            ,verticalArrangement = Arrangement.spacedBy(16.dp)
            , horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .width(350.dp)
                    .height(280.dp)
                    .shadow(elevation = 8.dp, shape = RoundedCornerShape(20.dp))
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
            ){
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ){
                        Image(
                            painter = painterResource(R.drawable.trompo)
                            , contentDescription = "Imagen de un trompo"
                            , modifier = Modifier
                                .fillMaxSize()
                            , contentScale = ContentScale.Crop
                        )
                    }
                    Column(modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                        .padding(16.dp)
                        , verticalArrangement = Arrangement.Center

                    ){
                        Text(
                            text = "Juego Tradicional: TROMPO"
                            , fontSize = 20.sp
                            , fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Materiales: Madera y Acero"
                            , fontSize = 16.sp
                            , color = Color.DarkGray
                        )
                    }
                }
            }
            Box(
                modifier = Modifier
                    .width(350.dp)
                    .height(280.dp)
                    .shadow(elevation = 8.dp, shape = RoundedCornerShape(20.dp))
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
            ){
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ){
                        Image(
                            painter = painterResource(R.drawable.baleadas)
                            , contentDescription = "Imagen de un trompo"
                            , modifier = Modifier
                                .fillMaxSize()
                            , contentScale = ContentScale.Crop
                        )
                    }
                    Column(modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                        .padding(16.dp)
                        , verticalArrangement = Arrangement.Center

                    ){
                        Text(
                            text = "Comida Tradicional: Baleadas"
                            , fontSize = 20.sp
                            , fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Ingredientes: Harina, Frijoles, Huevo, Mantequilla"
                            , fontSize = 16.sp
                            , color = Color.DarkGray
                        )
                    }
                }
            }
            Box(
                modifier = Modifier
                    .width(350.dp)
                    .height(280.dp)
                    .shadow(elevation = 8.dp, shape = RoundedCornerShape(20.dp))
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
            ){
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ){
                        Image(
                            painter = painterResource(R.drawable.copan)
                            , contentDescription = "Imagen de un trompo"
                            , modifier = Modifier
                                .fillMaxSize()
                            , contentScale = ContentScale.Crop
                        )
                    }
                    Column(modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                        .padding(16.dp)
                        , verticalArrangement = Arrangement.Center

                    ){
                        Text(
                            text = "Sitio Arqueológico: Copán"
                            , fontSize = 20.sp
                            , fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Ubicación: Dpto Copán"
                            , fontSize = 16.sp
                            , color = Color.DarkGray
                        )
                    }
                }
            }
        }
    }
}