package com.example.descrubemorelia

// ===================================================
// 🔹 IMPORTACIONES Y SU FUNCIÓN
// ===================================================

import android.os.Bundle                                   // Para manejar el ciclo de vida del Activity
import androidx.activity.ComponentActivity                 // Clase base para actividades que usan Compose
import androidx.activity.compose.setContent                // Permite definir el contenido de la pantalla con Compose
import androidx.activity.enableEdgeToEdge                  // Extiende el contenido hasta los bordes del dispositivo (pantallas modernas)

import androidx.compose.foundation.layout.fillMaxSize       // Modificador: ocupa todo el espacio disponible
import androidx.compose.foundation.layout.padding           // Modificador: agrega márgenes o relleno

import androidx.compose.material3.MaterialTheme             // Acceso al esquema de colores y tipografía del tema
import androidx.compose.material3.Scaffold                 // Estructura visual base (barra superior, contenido, etc.)
import androidx.compose.material3.Surface                  // Contenedor visual que aplica colores de fondo
import androidx.compose.material3.Text                     // Componente de texto

import androidx.compose.runtime.Composable                 // Para crear funciones composables
import androidx.compose.runtime.collectAsState              // Convierte un StateFlow en un estado observable por Compose
import androidx.compose.ui.Modifier                        // Permite modificar el comportamiento visual de los composables
import androidx.compose.ui.tooling.preview.Preview          // Para previsualizar el contenido en el editor

import androidx.lifecycle.viewmodel.compose.viewModel       // Crea o recupera un ViewModel dentro de una función composable

import androidx.navigation.NavType                         // Define los tipos de argumentos en la navegación
import androidx.navigation.compose.NavHost                  // Contenedor principal de las rutas de navegación
import androidx.navigation.compose.composable               // Define cada pantalla como una “ruta” en la navegación
import androidx.navigation.compose.rememberNavController    // Crea un controlador de navegación para gestionar rutas
import androidx.navigation.navArgument                     // Declara argumentos que las pantallas pueden recibir

// Importaciones del proyecto
import com.example.descrubemorelia.ui.DescubreMoreliaApp   // (No se usa directamente, pero puede servir si centralizas la navegación)
import com.example.descrubemorelia.ui.RecommendationListScreen  // Pantalla con la lista de lugares
import com.example.descrubemorelia.ui.RecommendationsViewModel  // ViewModel que maneja el estado general
import com.example.descrubemorelia.ui.navigation.AppNavHost      // (Referencia a una posible navegación modular)
import com.example.descrubemorelia.ui.theme.DescrubeMoreliaTheme // Tema personalizado de la app
import com.example.descrubemorelia.ui.RecommendationDetailScreen // Pantalla con detalles de un lugar


// ===================================================
// 🏁 ACTIVIDAD PRINCIPAL
// ===================================================

class MainActivity : ComponentActivity() {

    // Método que se ejecuta al iniciar la actividad
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ---------------------------------------------------
        // 🧱 setContent: Aquí empieza la UI declarativa con Compose
        // ---------------------------------------------------
        setContent {

            // 🔹 Aplica el tema global de la app (colores, fuentes, etc.)
            DescrubeMoreliaTheme {

                // ---------------------------------------------------
                // 📍 Configuración de navegación y ViewModel
                // ---------------------------------------------------
                val navController = rememberNavController()  // Crea el controlador de navegación
                val viewModel: RecommendationsViewModel = viewModel()  // Obtiene una instancia del ViewModel
                val uiState = viewModel.uiState.collectAsState()        // Observa los datos del ViewModel

                // ---------------------------------------------------
                // 🎨 Surface: contenedor principal de la interfaz
                // ---------------------------------------------------
                Surface(color = MaterialTheme.colorScheme.background) {

                    // ===================================================
                    // 🚀 SISTEMA DE NAVEGACIÓN
                    // ===================================================
                    NavHost(
                        navController = navController,          // Controla las rutas
                        startDestination = "recommendation_list" // Pantalla inicial
                    ) {

                        // ---------------------------------------------------
                        // 📋 Pantalla de lista de recomendaciones
                        // ---------------------------------------------------
                        composable("recommendation_list") {
                            RecommendationListScreen(
                                recommendations = uiState.value.recommendationsList, // Muestra la lista desde el ViewModel
                                onRecommendationClick = { recommendation ->
                                    // Cuando el usuario selecciona un lugar:
                                    viewModel.updateCurrentRecommendation(recommendation)
                                    // Navega a la pantalla de detalle pasando el ID
                                    navController.navigate("recommendation_detail/${recommendation.id}")
                                }
                            )
                        }

                        // ---------------------------------------------------
                        // 🏞️ Pantalla de detalle de una recomendación
                        // ---------------------------------------------------
                        composable(
                            route = "recommendation_detail/{id}",         // Ruta con argumento dinámico {id}
                            arguments = listOf(navArgument("id") { type = NavType.IntType }) // Se espera un entero como argumento
                        ) { backStackEntry ->

                            // Extrae el ID desde la ruta
                            val id = backStackEntry.arguments?.getInt("id")

                            // Busca el objeto correspondiente en la lista
                            val recommendation = uiState.value.recommendationsList.firstOrNull { it.id == id }

                            // Si existe, muestra la pantalla de detalle
                            recommendation?.let {
                                RecommendationDetailScreen(
                                    recommendation = it,
                                    onBackPressed = { navController.popBackStack() } // Vuelve a la pantalla anterior
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DescrubeMoreliaTheme {
        Greeting("Android")
    }
}