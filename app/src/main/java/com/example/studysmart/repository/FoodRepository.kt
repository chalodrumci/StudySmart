package com.example.studysmart.repository

import com.example.studysmart.model.foodResponseItem
import com.example.studysmart.network.ApiServiceInstance
import com.example.studysmart.network.FoodApiService

class FoodRepository(private val api: FoodApiService = ApiServiceInstance.apiService) {
    suspend fun obtenerFoods(): List<foodResponseItem> {
        return api.getFoodData()
    }

}