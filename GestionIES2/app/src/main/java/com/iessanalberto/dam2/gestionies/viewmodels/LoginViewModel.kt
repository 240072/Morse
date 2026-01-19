package com.iessanalberto.dam2.gestionies.viewmodels

import android.content.ContentValues.TAG
import android.util.Log
import androidx.credentials.Credential
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.lifecycle.ViewModel
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import com.iessanalberto.dam2.gestionies.states.LoginState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update



class LoginViewModel: ViewModel() {
    private val _loginState = MutableStateFlow(LoginState())
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    // Firebase
    private var auth: FirebaseAuth = Firebase.auth
    val currentUser = auth.currentUser


    // Instantiate a Google sign-in request
    val googleIdOption = GetGoogleIdOption.Builder()
        // Your server's client ID, not your Android client ID.
        //.setServerClientId("177445505400-rarpc2mo5otpe5oaap39m0go4k18gcfk.apps.googleusercontent.com")
        .setServerClientId("firebase-adminsdk-fbsvc@gestionies-33707.iam.gserviceaccount.com")
        // Only show accounts previously used to sign in.
        .setFilterByAuthorizedAccounts(false)
        .build()

    // Create the Credential Manager request
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(googleIdOption)
        .build()

    // Funciones para modificar las variables de estado
    fun onCorreoChange(correo: String) {
        _loginState.update { currentState ->
            currentState.copy(correo = correo) }
    }

    fun onPasswordChange(password: String) {
        _loginState.update { it.copy(password = password) }
    }
    fun onRepeatPasswordChange(repeatPassword: String) {
        _loginState.update { it.copy(repeatPassword = repeatPassword) }
    }

    fun onUpdateUser(currentUser: FirebaseUser?){
        _loginState.update { it.copy(currentUser = currentUser) }
    }
    fun onLogin(callBack: (Boolean) -> Unit){
        if (loginState.value.correo.isBlank() || loginState.value.password.isBlank()) {
            callBack(false)
        } else {
            _loginState.update { it.copy(isLoading = true) }
            auth.signInWithEmailAndPassword(loginState.value.correo, loginState.value.password)
                .addOnCompleteListener {
                    _loginState.update { it.copy(isLoading = false, currentUser = auth.currentUser) }
                    callBack(it.isSuccessful)
                }
        }
    }
    fun onRegister(callBack: (Boolean) -> Unit){
        if (loginState.value.correo.isBlank()
            or loginState.value.password.isBlank()
            or loginState.value.repeatPassword.isBlank()
            or (loginState.value.password != loginState.value.repeatPassword)) {
            callBack(false)
        } else {
            _loginState.update { it.copy(isLoading = true) }
            auth.createUserWithEmailAndPassword(loginState.value.correo, loginState.value.password)
                .addOnCompleteListener {
                    _loginState.update { it.copy(isLoading = false) }
                    callBack(it.isSuccessful)
                }
        }

    }
    fun handleSignIn(credential: Credential) {
        // Check if credential is of type Google ID
        if (credential is CustomCredential && credential.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
            // Create Google ID Token
            val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)

            // Sign in to Firebase with using the token
            firebaseAuthWithGoogle(googleIdTokenCredential.idToken)
        } else {
            Log.w(TAG, "Credential is not of type Google ID!")
        }
    }
    private fun firebaseAuthWithGoogle(idToken: String) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credential)
            .addOnCompleteListener() { task ->
                if (task.isSuccessful) {
                    // Sign in success, update UI with the signed-in user's information
                    Log.d(TAG, "signInWithCredential:success")
                    val user = auth.currentUser
                    onUpdateUser(user)
                } else {
                    // If sign in fails, display a message to the user
                    Log.w(TAG, "signInWithCredential:failure", task.exception)
                    onUpdateUser(null)
                }
            }
    }
}