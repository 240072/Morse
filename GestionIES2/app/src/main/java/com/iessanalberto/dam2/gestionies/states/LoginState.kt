package com.iessanalberto.dam2.gestionies.states

import com.google.firebase.auth.FirebaseUser

data class LoginState(
    val correo: String = "",
    val password: String = "",
    val repeatPassword: String = "",
    val isLoading: Boolean = false,
    val currentUser: FirebaseUser? = null
)
