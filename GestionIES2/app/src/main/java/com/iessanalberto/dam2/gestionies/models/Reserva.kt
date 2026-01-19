package com.iessanalberto.dam2.gestionies.models

import com.google.firebase.Timestamp
import com.iessanalberto.dam2.gestionies.data.formatter
import java.time.LocalDate


data class Reserva(
    val fecha: Timestamp = Timestamp.now(),
    val hora: String = "08:30",
    val aula: String = "Aula 001",
    val profesor: String = "Profesor default"
)
