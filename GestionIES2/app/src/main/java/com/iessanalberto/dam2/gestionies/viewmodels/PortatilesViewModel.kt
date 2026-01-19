package com.iessanalberto.dam2.gestionies.viewmodels

import android.icu.text.SimpleDateFormat
import android.icu.util.Calendar
import android.icu.util.TimeZone
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.firestore.firestore

import com.iessanalberto.dam2.gestionies.data.listaHoras
import com.iessanalberto.dam2.gestionies.models.CarroPortatiles
import com.iessanalberto.dam2.gestionies.models.ReservaPortatiles
import com.iessanalberto.dam2.gestionies.states.PortatilesState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.util.Locale

class PortatilesViewModel: ViewModel() {
    private val _portatilesState = MutableStateFlow(PortatilesState())
    val portatilesState: StateFlow<PortatilesState> = _portatilesState.asStateFlow()

    val db = Firebase.firestore
    // Actualizamos la fecha del selector
    fun onDateChanged(date: String) {
        _portatilesState.update { currentState ->
            currentState.copy(date = date,
                isLoading = true
            )
        }
    }
    // Actualizamos la fecha del selector
    fun onHourChanged(index: Int){
        _portatilesState.update { currentState ->
            currentState.copy(hora = listaHoras.get(index),
                isLoading = true)
        }
    }
    // Cargamos el número de portátiles disponibles en cada carro
    fun cargarDisponibilidad(){
        val mapaCarrosAux = mutableMapOf<String, Int>()
        viewModelScope.launch {
            // Recuperamos el número inicial de portátiles disponibles
            val documents = db.collection("cargaInicialPortatiles")
                .get()
                .await()
            for (document in documents){
                val carro = document.toObject(CarroPortatiles::class.java)
                // Eliminamos los portátiles ya reservados para ese día a esa hora
                val documents2 = db.collection("reservaPortatiles")
                    .whereEqualTo("fecha",normalizarFecha())
                    .whereEqualTo("hora",portatilesState.value.hora)
                    .whereEqualTo("nombreCarro",carro.nombreCarro)
                    .get()
                    .await()
                mapaCarrosAux.put(carro.nombreCarro,carro.numPortatiles)
                for (document2 in documents2){
                    val reservaPortatiles = document2.toObject(ReservaPortatiles::class.java)
                    mapaCarrosAux[carro.nombreCarro]?.let { libres ->
                        mapaCarrosAux[carro.nombreCarro] = libres - reservaPortatiles.numPortatiles
                    }
                }

            }
            _portatilesState.update { currentState ->
                currentState.copy(
                    mapaCarros = mapaCarrosAux,
                    mapaSeleccionCarros = mapaCarrosAux.mapValues { 0 }, // Iniciamos mapa de reservas a 0
                    isLoading = false
                )
            }
        }
    }
    // Actualizamos la cantidad de portátiles seleccionados de cada carro
    fun onCarroSelectionChanged(carro: String, cantidad: Int) {
        _portatilesState.update { currentState ->
            currentState.copy(
                mapaSeleccionCarros = currentState.mapaSeleccionCarros.toMutableMap().apply {
                    this[carro] = cantidad
                }
            )
        }
    }
    fun reservar(profesor: String){
        viewModelScope.launch {
            _portatilesState.update { it.copy(isLoading = true) }
            try {
                for (carro in portatilesState.value.mapaSeleccionCarros){
                    if (carro.value > 0){
                        db.collection("reservaPortatiles")
                            .add(ReservaPortatiles(
                                fecha = normalizarFecha(),
                                hora = portatilesState.value.hora,
                                nombreCarro = carro.key,
                                numPortatiles = carro.value,
                                profesor = profesor))
                            .await()
                    }
                }

                // Actualizamos el estado para que no vuelvan a aparecer los portátiles reservados

                // Creamos un nuevo mapa con los portátiles libres
                val nuevoMapaCarros = portatilesState.value.mapaCarros.mapValues { (carro, cantidadLibre) ->
                    val reservados = portatilesState.value.mapaSeleccionCarros[carro] ?: 0
                    cantidadLibre - reservados
                }
                // Ponemos a cero el mapaSeleccionCarros, es decir los portátiles seleccionados
                val nuevoMapaSeleccion = portatilesState.value.mapaSeleccionCarros.mapValues { 0 }
                // Actualizamos el estado
                _portatilesState.update{ currentState ->
                    currentState.copy(
                        mapaCarros = nuevoMapaCarros,
                        mapaSeleccionCarros = nuevoMapaSeleccion,
                        isLoading = false
                    )
                }
            } catch (exception: Exception){
                Log.e("Firestore", "Error al reservar")
            }
        }

    }
    // Normalizamos la fecha dd/mm/yyyy al timestamp que usa Firebase
    private fun normalizarFecha(): Timestamp {
        // Formateamos la fecha a un timestamp con horas, minutos... a 0
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        val fechaNormalizada = Calendar.getInstance().apply {
            time = sdf.parse(portatilesState.value.date)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.time
        return Timestamp(fechaNormalizada)
    }
}