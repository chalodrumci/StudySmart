package com.example.studysmart.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studysmart.ui.viewModel.FoodViewModel
import com.example.studysmart.ui.viewModel.UiState


@Composable
fun FoodsScreen(
    viewModel: FoodViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val foodUI by viewModel.foodUI.collectAsStateWithLifecycle()

    when (val foodState = foodUI) {
        is UiState.Loading -> {
            Box(
                modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is UiState.Success ->{
            LazyColumn(modifier = Modifier.size(12.dp).fillMaxWidth()) {
                items(foodState.foods){ foods ->
                    Text(foods.name)
                    Text(foods.category)
                    Text(foods.price.toString())
                }
            }
        }
        is UiState.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = foodState.message)
                    Button(onClick = { viewModel.getFood() }) {
                        Text("Reintentar")
                    }
                }
            }
        }
    }


}