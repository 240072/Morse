package com.iessanalberto.dam2.gestionies.models

import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

data class DateForCard(
    val dayOfWeek: String,
    val numberDay: String,
    val monthName: String,
    val monthNumber: String,
    val year: String,
    val date: String
) { // Creamos un constructor secundario
    constructor(daysAdd: Int) : this (
        dayOfWeek = LocalDate.now().plusDays(daysAdd.toLong()).dayOfWeek.getDisplayName(TextStyle.FULL, Locale.getDefault()),
        monthName = LocalDate.now().plusDays(daysAdd.toLong()).month.getDisplayName(TextStyle.FULL, Locale.getDefault()),
        numberDay = String.format("%02d", LocalDate.now().plusDays(daysAdd.toLong()).dayOfMonth),
        monthNumber = String.format("%02d",LocalDate.now().plusDays(daysAdd.toLong()).monthValue),
        year = LocalDate.now().plusDays(daysAdd.toLong()).year.toString(),
        date = "${String.format("%02d", LocalDate.now().plusDays(daysAdd.toLong()).dayOfMonth)}" +
                "/${String.format("%02d",LocalDate.now().plusDays(daysAdd.toLong()).monthValue)}" +
                "/${LocalDate.now().plusDays(daysAdd.toLong()).year}"
    )
}
