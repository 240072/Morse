package com.iessanalberto.dam2.gestionies.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.iessanalberto.dam2.gestionies.screens.AulasScreen
import com.iessanalberto.dam2.gestionies.screens.HorariosScreen
import com.iessanalberto.dam2.gestionies.screens.LoginScreen
import com.iessanalberto.dam2.gestionies.screens.MenuScreen
import com.iessanalberto.dam2.gestionies.screens.PortatilesScreen
import com.iessanalberto.dam2.gestionies.screens.RegisterScreen
import com.iessanalberto.dam2.gestionies.viewmodels.LoginViewModel

@Composable
fun AppNavigation(){
    // Viewmodel común para todas las pantallas (contiene datos del usuario loggeado)
    val loginViewModel: LoginViewModel = viewModel()
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.LoginScreen.route){
        composable(route = AppScreens.LoginScreen.route) { LoginScreen(navController = navController,
            loginViewModel = loginViewModel) }
        composable(route = AppScreens.RegisterScreen.route){ RegisterScreen(navController = navController,
            loginViewModel = loginViewModel) }
        composable(route = AppScreens.MenuScreen.route){ MenuScreen(navController = navController) }
        composable(route = AppScreens.AulasScreen.route){ AulasScreen(navController = navController,
            loginViewModel = loginViewModel) }
        composable(route = AppScreens.PortatilesScreen.route){
            PortatilesScreen(navController = navController,
                loginViewModel = loginViewModel)
        }
        composable(route = AppScreens.HorariosScreen.route){
            HorariosScreen(navController = navController,
                loginViewModel = loginViewModel)
        }
    }
}

