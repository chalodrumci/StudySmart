package com.example.studysmart.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
fun MainScreen(modifier: Modifier = Modifier) {

    Scaffold(
        topBar = { TopAppBarUI() }
    ) { paddingValues ->

        Column(modifier.padding(paddingValues).fillMaxSize()) {

            FoodsScreen()
        }

    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarUI() {
    TopAppBar(
        title = {
            Text("CAPUCHINO")
        }
    )
}