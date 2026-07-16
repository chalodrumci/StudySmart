package com.example.studysmart.network

import com.example.studysmart.model.foodResponseItem
import retrofit2.http.GET

interface FoodApiService {

    @GET("https://devsapihub.com/")
    suspend fun getFoodData() : List<foodResponseItem>

}