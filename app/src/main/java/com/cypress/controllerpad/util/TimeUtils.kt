package com.cypress.controllerpad.util

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

fun currentTimeLabel(use24HourTime: Boolean): String {
    val formatter = if (use24HourTime) {
        DateTimeFormatter.ofPattern("HH:mm", Locale.getDefault())
    } else {
        DateTimeFormatter.ofPattern("hh:mm a", Locale.getDefault())
    }
    return LocalDateTime.now().format(formatter)
}

fun currentDateLabel(): String =
    LocalDateTime.now().format(DateTimeFormatter.ofPattern("EEE, dd MMM yyyy", Locale.getDefault()))
