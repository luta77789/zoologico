package com.example.billetera.ui.list

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.billetera.ZooApp
import com.example.billetera.data.local.AnimalEntity
import com.example.billetera.data.repository.AnimalRepository
import com.example.billetera.util.Resource
import kotlinx.coroutines.launch

class AnimalListViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AnimalRepository
    val animalsState = MutableLiveData<Resource<List<AnimalEntity>>>()

    init {
        val dao = (application as ZooApp).database.animalDao()
        repository = AnimalRepository(dao)
        loadAnimals()
    }

    fun loadAnimals() {
        animalsState.value = Resource.Loading
        viewModelScope.launch {
            try {
                val animals = repository.getAnimals()
                animalsState.value = Resource.Success(animals)
            } catch (e: Exception) {
                animalsState.value = Resource.Error("Error al cargar animales")
            }
        }
    }
}