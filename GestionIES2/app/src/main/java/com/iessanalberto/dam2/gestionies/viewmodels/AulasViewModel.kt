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
import com.iessanalberto.dam2.gestionies.data.formatter
import com.iessanalberto.dam2.gestionies.models.Reserva
import com.iessanalberto.dam2.gestionies.models.ReservaInicial
import com.iessanalberto.dam2.gestionies.states.AulasState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.time.LocalDate

import java.util.Locale

class AulasViewModel: ViewModel() {
    private val _aulasState = MutableStateFlow(AulasState())
    val aulasState: StateFlow<AulasState> = _aulasState.asStateFlow()

    val db = Firebase.firestore

    fun onIsFilteredByHourChanged(index: Int){
        _aulasState.update { currentState ->
            currentState.copy(isFilteredByHour = (index == 0),
                isLoading = true)
        }
    }
    fun onDateChanged(date: String) {
        _aulasState.update { currentState ->
            currentState.copy(date = date,
                isLoading = true
                )
        }
    }
    fun onInitialFilter(){
        val mapaAulasLibresPorHorasAux = mutableMapOf<String, List<String>>() // clave: hora valor: lista aulas libres
        val listaAulasOcupadas = mutableListOf<String>()
        viewModelScope.launch {
        // Recuperamos la lista inicial de aulas libres por hora y día de la semana
        val documents = db.collection("cargaInicial2025")
            .whereEqualTo("diaSemana",
                LocalDate.parse(aulasState.value.date, formatter)
                    .dayOfWeek.value)
            .get()
            .await()

            for (document in documents){
                //Mapeamos la reserva inicial recuperada a su clase ReservaInicial
                var reservaInicial = document.toObject(ReservaInicial::class.java)
                // Filtramos con las reservas puntuales

                for (aula in reservaInicial.listaAulasLibres){
                    val documents2 = db.collection("reservas2025")
                        .whereEqualTo("fecha", normalizarFecha())  // Normaliza la fecha de AulasState a timestamp con 00:00:00.000
                        .whereEqualTo("hora", reservaInicial.hora)
                        .whereEqualTo("aula", aula)
                        .get()
                        .await()

                    if (documents2.size() != 0){
                        listaAulasOcupadas.add(aula)
                    }
                }
                // Eliminamos las reservas puntuales de las iniciales
                for (aula in listaAulasOcupadas){
                    reservaInicial.listaAulasLibres.remove(aula)
                }
                mapaAulasLibresPorHorasAux.put(reservaInicial.hora,reservaInicial.listaAulasLibres)
            }

            _aulasState.update { currentState ->
                currentState.copy(mapaAulasLibresPorHoras = mapaAulasLibresPorHorasAux,
                    isLoading = false
                    )
            }
            transformarMapa()
        }

    }

    fun reservar(aula: String,
                 hora: String,
                 profesor: String){
        viewModelScope.launch {
            try {
                db.collection("reservas2025")
                    .add(Reserva(fecha = normalizarFecha(),hora = hora, aula = aula, profesor = profesor))
                    .await()
                // Actualizamos el estado para que no vuelva a aparecer el aula reservada
                _aulasState.update { currentState ->
                    val mapaActualizado =
                        currentState.mapaAulasLibresPorHoras.toMutableMap()

                    val aulasHora = mapaActualizado[hora]?.toMutableList()
                    aulasHora?.remove(aula)

                    if (aulasHora.isNullOrEmpty()) {
                        mapaActualizado.remove(hora)
                    } else {
                        mapaActualizado[hora] = aulasHora
                    }

                    currentState.copy(
                        mapaAulasLibresPorHoras = mapaActualizado
                    )
                }
            } catch (exception: Exception){
                Log.e("Firestore", "Error al reservar")
            }
        }

    }
    // Transforma el mapa hora - lista de aulas libres en un mapa aula - lista de horas libres
    fun transformarMapa(){
        val mapaHorasLibresPorAulaAux = mutableMapOf<String, MutableList<String>>()
        for ((hora, aulas) in aulasState.value.mapaAulasLibresPorHoras) {
            for (aula in aulas) {
                mapaHorasLibresPorAulaAux
                    .getOrPut(aula) { mutableListOf() }
                    .add(hora)
            }
        }
        _aulasState.update { currentState ->
            currentState.copy(mapaHorasLibresPorAula = mapaHorasLibresPorAulaAux)
        }

    }
    private fun normalizarFecha(): Timestamp {
        // Formateamos la fecha a un timestamp con horas, minutos... a 0
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        val fechaNormalizada = Calendar.getInstance().apply {
            time = sdf.parse(aulasState.value.date)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.time
        return Timestamp(fechaNormalizada)
    }
}