package com.example.ejemplonavegacion

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ejemplonavegacion.ui.theme.EjemploNavegacionTheme
import com.example.ejemplonavegacion.ui.views.Pantalla1
import com.example.ejemplonavegacion.ui.views.Pantalla2
import com.example.ejemplonavegacion.ui.views.Pantalla3

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EjemploNavegacionTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "pantalla1",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("pantalla1") {
                            Pantalla1(navController = navController)
                        }
                        composable("pantalla2/{texto}") {backStackEntry ->
                            val texto = backStackEntry.arguments?.getString("texto")
                            if(texto == null){
                                Toast.makeText(this@MainActivity, "No se ha enviado texto", Toast.LENGTH_SHORT).show()
                            }else {
                                Pantalla2(navController = navController, textoEnviado = texto)
                            }
                        }
                        composable("pantalla3") {
                            Pantalla3(navController = navController)
                        }
                    }
                }
            }
        }
    }
}
