package com.iessanalberto.dam2.gestionies.models

import com.google.firebase.Timestamp

data class ReservaPortatiles(
    val fecha: Timestamp = Timestamp.now(),
    val hora: String = "08:30",
    val nombreCarro: String = "Carro 1",
    val numPortatiles: Int = 0,
    val profesor: String = "Profesor default"
)
