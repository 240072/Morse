package com.iessanalberto.dam2.gestionies.navigation

sealed class AppScreens (val route: String){
    object LoginScreen: AppScreens (route = "login_screen")
    object RegisterScreen: AppScreens (route = "register_screen")
    object AulasScreen: AppScreens (route = "aulas_screen")
    object MenuScreen: AppScreens (route = "menu_screen")
    object PortatilesScreen: AppScreens (route = "portatiles_screen")
    object HorariosScreen: AppScreens (route = "horarios_screen")
}
