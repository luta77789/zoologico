package com.example.billetera.ui.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.billetera.ZooApp
import com.example.billetera.data.local.AnimalDetailEntity
import com.example.billetera.data.repository.AnimalRepository
import com.example.billetera.util.Resource
import kotlinx.coroutines.launch

class AnimalDetailViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AnimalRepository
    val detailState = MutableLiveData<Resource<AnimalDetailEntity>>()

    init {
        val dao = (application as ZooApp).database.animalDao()
        repository = AnimalRepository(dao)
    }

    fun loadAnimalDetail(id: Int) {
        detailState.value = Resource.Loading
        viewModelScope.launch {
            try {
                val detail = repository.getAnimalDetail(id)
                if (detail != null) {
                    detailState.value = Resource.Success(detail)
                } else {
                    detailState.value = Resource.Error("No se encontró detalle")
                }
            } catch (e: Exception) {
                detailState.value = Resource.Error("Error al cargar detalle")
            }
        }
    }
}