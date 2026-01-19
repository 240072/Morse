package com.iessanalberto.dam2.gestionies.states

import android.text.format.Formatter
import com.iessanalberto.dam2.gestionies.data.formatter
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class AulasState(
    val isFilteredByHour: Boolean = true,
    val date: String = LocalDate.now().format(formatter),
    val mapaAulasLibresPorHoras: MutableMap<String, List<String>> = mutableMapOf(),
    val mapaHorasLibresPorAula: MutableMap<String, MutableList<String>> = mutableMapOf(),
    val isLoading: Boolean = true
)
