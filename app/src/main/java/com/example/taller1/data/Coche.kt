package com.example.taller1.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "coche")
data class Coche(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val matricula: String,
    val modelo: String,
    val color: String,
    val fechaEntrada: String
)