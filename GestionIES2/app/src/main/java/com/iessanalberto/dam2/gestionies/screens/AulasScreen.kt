package com.iessanalberto.dam2.gestionies.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.iessanalberto.dam2.gestionies.components.CardClassByHour
import com.iessanalberto.dam2.gestionies.components.CardHourByClass
import com.iessanalberto.dam2.gestionies.components.DayCard
import com.iessanalberto.dam2.gestionies.data.listaAulas
import com.iessanalberto.dam2.gestionies.data.listaHoras
import com.iessanalberto.dam2.gestionies.models.DateForCard
import com.iessanalberto.dam2.gestionies.viewmodels.AulasViewModel
import com.iessanalberto.dam2.gestionies.viewmodels.LoginViewModel
import kotlin.math.log

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AulasScreen(navController: NavController, loginViewModel: LoginViewModel){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {Text(
                    text = "Aulas",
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
        innerpadding -> AulasBodyContent(modifier = Modifier.padding(paddingValues = innerpadding),
            loginViewModel = loginViewModel
    )
    }
}

@Composable
fun AulasBodyContent(modifier: Modifier, loginViewModel: LoginViewModel) {
    val aulasViewModel: AulasViewModel = viewModel()
    val aulasState by aulasViewModel.aulasState.collectAsState()
    val loginState by loginViewModel.loginState.collectAsState()

    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {

        // Segmented Button para el filtrado por hora o por aulas
        SingleChoiceSegmentedButtonRow {
            listOf("Por horas", "Por aulas").forEachIndexed { index, label ->
                SegmentedButton(
                    shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count = 2
                    ),
                    onClick = { aulasViewModel.onIsFilteredByHourChanged(index) },
                    selected = (index == 0 && aulasState.isFilteredByHour) || (index == 1 && !aulasState.isFilteredByHour),
                    label = { Text(label) }
                )
            }
        }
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
                        onClick = { aulasViewModel.onDateChanged(it) },
                        isSelected = dateForCard.date == aulasState.date
                    )
                }
            }
        }
        LaunchedEffect(aulasState.isLoading) { aulasViewModel.onInitialFilter() } // Cargamos las aulas libres disponibles por horas
        if (aulasState.isLoading) {
            CircularProgressIndicator()
        } else {

            if (aulasState.isFilteredByHour) {

                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(listaHoras) { hora ->
                        CardClassByHour(
                            hour = hora,
                            aulasLibres = aulasState.mapaAulasLibresPorHoras.get(hora),
                            reservar = { aula, horaSeleccionada ->
                                aulasViewModel.reservar(
                                    aula,
                                    horaSeleccionada,
                                    loginState.correo
                                )
                            }
                        )
                    }
                }
            }
            else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(listaAulas) { aula ->
                        if (!aulasState.mapaHorasLibresPorAula.get(aula).isNullOrEmpty()){
                            CardHourByClass(
                                aula = aula,
                                horasLibres = aulasState.mapaHorasLibresPorAula.get(aula),
                                reservar = { aula, horaSeleccionada ->
                                    aulasViewModel.reservar(
                                        aula,
                                        horaSeleccionada,
                                        loginState.correo
                                    )
                                }
                            )
                        }
                    }
                }
    }
    }

    }
}