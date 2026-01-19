package com.iessanalberto.dam2.gestionies.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.CenterAlignedTopAppBar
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.iessanalberto.dam2.gestionies.viewmodels.AulasViewModel
import com.iessanalberto.dam2.gestionies.viewmodels.HorariosViewModel
import com.iessanalberto.dam2.gestionies.viewmodels.LoginViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HorariosScreen(navController: NavController, loginViewModel: LoginViewModel){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {Text(
                    text = "Horarios",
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
            innerpadding -> HorariosBodyContent(modifier = Modifier.padding(paddingValues = innerpadding),
        loginViewModel = loginViewModel
    )
    }
}

@Composable
fun HorariosBodyContent(modifier: Modifier, loginViewModel: LoginViewModel) {
    val horariosViewModel: HorariosViewModel = viewModel()
    val horariosState by horariosViewModel.horariosState.collectAsState()
    val loginState by loginViewModel.loginState.collectAsState()
    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        // Segmented Button para el filtrado por hora o por aulas
        SingleChoiceSegmentedButtonRow {
            listOf("Por grupos", "Por profesores").forEachIndexed { index, label ->
                SegmentedButton(
                    shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count = 2
                    ),
                    onClick = { horariosViewModel.onIsFilteredByGroupChanged(index) },
                    selected = (index == 0 && horariosState.isFilteredByGroups) || (index == 1 && !horariosState.isFilteredByGroups),
                    label = { Text(label) }
                )
            }
        }
    }
}