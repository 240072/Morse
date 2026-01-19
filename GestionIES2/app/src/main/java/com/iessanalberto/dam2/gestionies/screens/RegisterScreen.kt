package com.iessanalberto.dam2.gestionies.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.iessanalberto.dam2.gestionies.R
import com.iessanalberto.dam2.gestionies.navigation.AppScreens
import com.iessanalberto.dam2.gestionies.viewmodels.LoginViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(navController: NavController, loginViewModel: LoginViewModel) {
    Scaffold(
        // TopBar
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Text("Nuevo usuario")
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Localized description"
                        )
                    }
                }
            )
        })
    { innerPadding ->
        RegisterBodyContent(
            navController = navController,
            modifier = Modifier.padding(innerPadding),
            loginViewModel = loginViewModel
        )
    }
}

@Composable
fun RegisterBodyContent(modifier: Modifier, navController: NavController, loginViewModel: LoginViewModel) {
    var context = LocalContext.current
    val loginState by loginViewModel.loginState.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_ies),
            contentDescription = "Logo",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(200.dp)
        )
        Spacer(modifier = Modifier.height(15.dp))
        OutlinedTextField(
            value = loginState.correo,
            onValueChange = { loginViewModel.onCorreoChange(correo = it) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            label = { Text(text = "Correo electrónico") })
        OutlinedTextField(
            value = loginState.password,
            onValueChange = { loginViewModel.onPasswordChange(password = it) },
            visualTransformation = PasswordVisualTransformation(),
            label = { Text(text = "Contraseña") })
        OutlinedTextField(
            value = loginState.repeatPassword,
            onValueChange = { loginViewModel.onRepeatPasswordChange(repeatPassword = it) },
            visualTransformation = PasswordVisualTransformation(),
            label = { Text(text = "Repite la contraseña") })
        Spacer(modifier = Modifier.height(15.dp))

        if (!loginState.isLoading){
            Button(onClick = {
                loginViewModel.onRegister { isSuccessfull ->
                    if (isSuccessfull) {
                        Toast.makeText(context, "Usuario registrado con éxito", Toast.LENGTH_SHORT).show()
                        navController.navigate(route = AppScreens.LoginScreen.route)
                    } else
                        Toast.makeText(context, "Error en el registro", Toast.LENGTH_SHORT).show()
                }
            }) {
                Text(text = "Registrar")
            }
        } else {
            CircularProgressIndicator()
        }
    }

}
