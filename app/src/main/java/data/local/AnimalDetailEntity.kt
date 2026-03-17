package com.example.billetera.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "animal_details")
data class AnimalDetailEntity(
    @PrimaryKey val id: Int,
    val nombre: String,
    val especie: String,
    val habitat: String,
    val dieta: String,
    val imagen: String,
    val descripcion: String,
    val estadoDeConservacion: String,
    val esperanzaDeVida: String,
    val pesoPromedio: String,
    val alturaPromedio: String,
    val datosCuriosos: List<String>,
    val comidasFavoritas: List<String>,
    val predadoresNaturales: List<String>
)