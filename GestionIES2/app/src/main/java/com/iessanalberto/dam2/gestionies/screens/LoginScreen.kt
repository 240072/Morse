package com.iessanalberto.dam2.gestionies.screens


import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.withStyle

import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.iessanalberto.dam2.gestionies.R
import com.iessanalberto.dam2.gestionies.navigation.AppScreens
import com.iessanalberto.dam2.gestionies.viewmodels.LoginViewModel
import kotlinx.coroutines.launch
import kotlin.getValue


@Composable
fun LoginScreen(navController: NavController, loginViewModel: LoginViewModel){
    var context = LocalContext.current
    val loginState by loginViewModel.loginState.collectAsState()
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context = context) }

    LaunchedEffect(loginState.currentUser) {
        if (loginState.currentUser != null) {
            navController.navigate(route = AppScreens.MenuScreen.route)
        }
    }


    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Image(painter = painterResource(id = R.drawable.logo_ies),
            contentDescription = "Logo",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(200.dp))
        Spacer(modifier = Modifier.height(15.dp))
        OutlinedTextField(value = loginState.correo,
            onValueChange = {loginViewModel.onCorreoChange(correo = it)},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            label = { Text(text = "Correo electrónico") })
        OutlinedTextField(value = loginState.password,
            onValueChange = {loginViewModel.onPasswordChange(password = it)},
            visualTransformation = PasswordVisualTransformation(),
            label = { Text(text = "Contraseña") })
        Spacer(modifier = Modifier.height(15.dp))

        if (!loginState.isLoading){
            Button(onClick = {
                loginViewModel.onLogin { isSuccessfull ->
                    if (isSuccessfull) {
                        navController.navigate(route = AppScreens.MenuScreen.route)
                    } else
                        Toast.makeText(context, "Error en login", Toast.LENGTH_SHORT).show()
                }
            }) {
                Text(text = "Conectar")
            }
        } else {
            CircularProgressIndicator()
        }

        Spacer(modifier = Modifier.height(25.dp))
        Text(text = buildAnnotatedString { append("No tienes cuenta, ")
            withStyle(style = SpanStyle(color = Color.Blue)){
                append("regístrate")
            }
        },
            modifier = Modifier.clickable{

                navController.navigate(AppScreens.RegisterScreen.route)
            }
        )
        ElevatedButton (
            onClick = {
                scope.launch {
                    try {
                        val result = credentialManager.getCredential(
                            request = loginViewModel.request,
                            context = context
                        )
                        loginViewModel.handleSignIn(result.credential)
                    } catch (e: GetCredentialException) {
                        Log.e("LoginScreen", "Error al obtener credencial Google: ${e.message}")
                    }
                }
            }
        ) {
            Text("Iniciar sesión con Google")
        }

    }
}