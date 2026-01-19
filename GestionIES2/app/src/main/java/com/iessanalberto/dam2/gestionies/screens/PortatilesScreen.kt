package com.iessanalberto.dam2.gestionies.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.iessanalberto.dam2.gestionies.components.CarroSlider
import com.iessanalberto.dam2.gestionies.components.DayCard
import com.iessanalberto.dam2.gestionies.data.listaCarros
import com.iessanalberto.dam2.gestionies.data.listaHoras
import com.iessanalberto.dam2.gestionies.models.DateForCard
import com.iessanalberto.dam2.gestionies.viewmodels.LoginViewModel
import com.iessanalberto.dam2.gestionies.viewmodels.PortatilesViewModel
import kotlin.math.log

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortatilesScreen(navController: NavController, loginViewModel: LoginViewModel){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {Text(
                    text = "Portátiles",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )},
                navigationIcon = {
                    IconButton(onClick = {navController.popBackStack()}) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {/*Por hacer menú*/}) {
                        Icon(imageVector = Icons.Filled.AccountCircle, contentDescription = "Menú usuario")
                    }
                }
            )
        }
    ) {
            innerpadding -> PortatilesBodyContent(modifier = Modifier.padding(paddingValues = innerpadding),
        loginViewModel = loginViewModel
    )
    }
}

@Composable
fun PortatilesBodyContent(modifier: Modifier, loginViewModel: LoginViewModel) {
    val portatilesViewModel: PortatilesViewModel = viewModel()
    val portatilesState by portatilesViewModel.portatilesState.collectAsState()
    val loginState by loginViewModel.loginState.collectAsState()
    var showAlertDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Column(modifier = modifier.fillMaxSize().padding(15.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        // Selector de fecha
        LazyRow(
            modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            // Limitamos la reserva a 21 días de antelación
            items(21) { daysAdd ->
                val dateForCard = DateForCard(daysAdd = daysAdd)
                if (dateForCard.dayOfWeek != "Sunday" && dateForCard.dayOfWeek != "Saturday") {
                    DayCard(
                        dateForCard = dateForCard,
                        onClick = { portatilesViewModel.onDateChanged(it) },
                        isSelected = (dateForCard.date == portatilesState.date)
                    )
                }
            }
        }
        // Selector de hora
        SingleChoiceSegmentedButtonRow {
            listaHoras.forEachIndexed { index, label ->
                SegmentedButton(
                    shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count = listaHoras.size
                    ),
                    onClick = { portatilesViewModel.onHourChanged(index) },
                    selected = (listaHoras.get(index) == portatilesState.hora),
                    label = { Text(label) }
                )
            }
        }
        Spacer(modifier = Modifier.width(15.dp))
        LaunchedEffect(portatilesState.date, portatilesState.hora) { portatilesViewModel.cargarDisponibilidad() }
        // Selectores para cada carro
        for (carro in listaCarros){
            Text(text = carro, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(10.dp))
            if (portatilesState.isLoading){
                CircularProgressIndicator()
            } else {
                val libres = portatilesState.mapaCarros[carro] ?: 0
                val seleccionados = portatilesState.mapaSeleccionCarros[carro] ?: 0

                CarroSlider(
                    carro = carro,
                    libres = libres,
                    seleccionados = seleccionados,
                    onValueChange = {
                        portatilesViewModel.onCarroSelectionChanged(carro, it)
                    }
                )
            }
        }
        Button(onClick = {
            showAlertDialog = true
        }) {
            Text(text = "Reservar")
        }
    }
    // Solicitamos confirmación de la reserva con un AlertDialog
    if (showAlertDialog){
        // Preparamos el mensaje a mostrar
        val textMessage = buildString {
            append("¿Deseas confirmar la siguiente reserva:\n")
            portatilesState.mapaSeleccionCarros
                .filter { it.value > 0 }
                .forEach { (carro, cantidad) ->
                    append(" - $carro: $cantidad portátiles\n")
                }
            append("Para el día ${portatilesState.date} a las ${portatilesState.hora}")
        }
        AlertDialog(
            onDismissRequest = { showAlertDialog = false },
            title = { Text("Confirmar reserva") },
            text = {Text(text = textMessage)},
            confirmButton = {
                Button(
                    onClick = {
                        portatilesViewModel.reservar(profesor = loginState.correo)
                        showAlertDialog = false
                        Toast.makeText(context,"Reserva realizada",
                            Toast.LENGTH_SHORT).show()
                    }
                ) {
                    Text("Confirmar")
                }
            },
            dismissButton = {
                Button(
                    onClick = {
                        showAlertDialog = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}