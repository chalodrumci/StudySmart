package com.example.studysmart.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studysmart.model.foodResponseItem
import com.example.studysmart.repository.FoodRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    data class Success(val foods: List<foodResponseItem>) : UiState()
    data class Error(val message: String) : UiState()

}


class FoodViewModel(
    private val repository: FoodRepository = FoodRepository()
) : ViewModel() {

    private val _foodUI = MutableStateFlow<UiState>(UiState.Loading)
    val foodUI: StateFlow<UiState> = _foodUI.asStateFlow()


    init {
        getFood()
    }

    fun getFood() {
        viewModelScope.launch {
            _foodUI.value = UiState.Loading
            try {
                val foods = repository.obtenerFoods()
                _foodUI.value = UiState.Success(
                    foods = foods
                )
            } catch (e: Exception) {
                _foodUI.value = UiState.Error(e.message ?: "Error Desconocido")
            }
        }
    }


}