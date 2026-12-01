package com.example.ejemplonavegacion.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun Pantalla1(navController: NavController, modifier: Modifier = Modifier) {
    var texto by remember { mutableStateOf("") }
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Pantalla 1", fontSize = 24.sp)
        OutlinedTextField(
            modifier = Modifier,
            value = texto,
            onValueChange = { texto = it },
            label = { Text(text = "Escribe algo") }
        )
        Button(onClick = { navController.navigate("pantalla2/${texto}") }) {
            Text(text = "Ir a Pantalla 2")
        }
    }
}
