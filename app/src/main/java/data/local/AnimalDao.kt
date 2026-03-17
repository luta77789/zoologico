package com.example.billetera.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface AnimalDao {

    @Query("SELECT * FROM animals ORDER BY nombre ASC")
    suspend fun getAllAnimals(): List<AnimalEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnimals(animals: List<AnimalEntity>)

    @Query("SELECT * FROM animal_details WHERE id = :animalId")
    suspend fun getAnimalDetailById(animalId: Int): AnimalDetailEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnimalDetail(detail: AnimalDetailEntity)
}