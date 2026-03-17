package com.example.billetera.data.repository

import com.example.billetera.data.local.AnimalDao
import com.example.billetera.data.local.AnimalDetailEntity
import com.example.billetera.data.local.AnimalEntity
import com.example.billetera.data.remote.RetrofitClient

class AnimalRepository(private val dao: AnimalDao) {

    suspend fun getAnimals(): List<AnimalEntity> {
        return try {
            val remoteAnimals = RetrofitClient.api.getAnimals().map {
                AnimalEntity(
                    id = it.id,
                    nombre = it.nombre,
                    especie = it.especie,
                    habitat = it.habitat,
                    dieta = it.dieta,
                    imagen = it.imagen
                )
            }
            dao.insertAnimals(remoteAnimals)
            remoteAnimals
        } catch (e: Exception) {
            dao.getAllAnimals()
        }
    }

    suspend fun getAnimalDetail(id: Int): AnimalDetailEntity? {
        return try {
            val remote = RetrofitClient.api.getAnimalDetail(id)
            val entity = AnimalDetailEntity(
                id = remote.id,
                nombre = remote.nombre,
                especie = remote.especie,
                habitat = remote.habitat,
                dieta = remote.dieta,
                imagen = remote.imagen,
                descripcion = remote.descripcion,
                estadoDeConservacion = remote.estadoDeConservacion,
                esperanzaDeVida = remote.esperanzaDeVida,
                pesoPromedio = remote.pesoPromedio,
                alturaPromedio = remote.alturaPromedio,
                datosCuriosos = remote.datosCuriosos,
                comidasFavoritas = remote.comidasFavoritas,
                predadoresNaturales = remote.predadoresNaturales
            )
            dao.insertAnimalDetail(entity)
            entity
        } catch (e: Exception) {
            dao.getAnimalDetailById(id)
        }
    }
}