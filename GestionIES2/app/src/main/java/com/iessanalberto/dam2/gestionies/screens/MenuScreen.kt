package com.iessanalberto.dam2.gestionies.screens

import android.widget.ImageView
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.iessanalberto.dam2.gestionies.R
import com.iessanalberto.dam2.gestionies.components.BoxClickableConImage
import com.iessanalberto.dam2.gestionies.components.ButtonConImage
import com.iessanalberto.dam2.gestionies.navigation.AppScreens

@Composable
fun MenuScreen(navController: NavController ){
    Scaffold(modifier = Modifier.fillMaxSize()){
        innerPadding -> MenuBodyContent(navController = navController, modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun MenuBodyContent(navController: NavController, modifier: Modifier) {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        BoxClickableConImage(
            onClick = {navController.navigate(AppScreens.AulasScreen.route)},
            contentDescription = "Reserva aulas",
            image = R.drawable.btn_aulas
        )
        BoxClickableConImage(onClick = {navController.navigate(AppScreens.PortatilesScreen.route)},
            contentDescription = "Reserva portátiles",
            image = R.drawable.btn_portatiles
            )
        BoxClickableConImage(onClick = {},
            contentDescription = "Horarios",
            image = R.drawable.btn_horarios)
        BoxClickableConImage(onClick = {},
            contentDescription = "Guardias",
            image = R.drawable.btn_guardias)
    }
}