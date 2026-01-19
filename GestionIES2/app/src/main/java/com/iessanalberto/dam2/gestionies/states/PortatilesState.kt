package com.iessanalberto.dam2.gestionies.states

import com.iessanalberto.dam2.gestionies.data.formatter
import com.iessanalberto.dam2.gestionies.data.listaHoras
import java.time.LocalDate

data class PortatilesState(
    val date: String = LocalDate.now().format(formatter),
    val hora: String = listaHoras.get(0),
    val mapaCarros: Map<String, Int> = mapOf(), // mapa de carros libres
    val mapaSeleccionCarros: Map<String, Int> = mapOf(), // mapa de carros a reservar
    val isLoading: Boolean = true
)