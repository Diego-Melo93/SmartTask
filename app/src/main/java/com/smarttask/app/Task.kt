package com.smarttask.app

data class Task(
    val id: Int,
    val nome: String,
    val concluida: Boolean = false
)