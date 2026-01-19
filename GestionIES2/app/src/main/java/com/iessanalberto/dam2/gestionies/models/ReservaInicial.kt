package com.iessanalberto.dam2.gestionies.models

data class ReservaInicial(
    val diaSemana: Long = 0L,
    val hora: String = "08:30",
    val listaAulasLibres: MutableList<String> = mutableListOf(),
    val profesor: String = "Carga inicial"
) {
    override fun toString(): String {
        return "ReservaInicial(diaSemana=$diaSemana, hora='$hora', listaAulasLibres=$listaAulasLibres, profesor='$profesor')"
    }
}
