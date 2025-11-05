package com.example.descrubemorelia.ui

// ===============================
// 🔹 IMPORTACIONES EXPLICADAS 🔹
// ===============================

// Importa funciones y componentes de Jetpack Compose.
import androidx.compose.foundation.layout.fillMaxSize  // Permite que un elemento ocupe todo el tamaño disponible.
import androidx.compose.material3.MaterialTheme        // Define el tema visual (colores, tipografía, formas).
import androidx.compose.material3.Surface              // Un contenedor con color y elevación para fondos de pantallas.
import androidx.compose.runtime.Composable             // Anotación para declarar funciones composables en Compose.
import androidx.compose.runtime.collectAsState         // Convierte un flujo (Flow/StateFlow) en un estado observable en Compose.
import androidx.compose.ui.Modifier                    // Permite aplicar modificaciones de diseño a los componentes (padding, tamaño, etc.).
import androidx.lifecycle.viewmodel.compose.viewModel  // Crea o recupera un ViewModel en el contexto de Compose.
import androidx.navigation.NavType                     // Permite definir el tipo de argumento en las rutas de navegación.
import androidx.navigation.compose.NavHost              // Contenedor principal de navegación que aloja las pantallas.
import androidx.navigation.compose.composable           // Define cada destino o "pantalla" del grafo de navegación.
import androidx.navigation.compose.rememberNavController // Crea y recuerda el controlador de navegación.
import androidx.navigation.navArgument                  // Permite declarar los argumentos que acepta una ruta de navegación.

// Importa el proveedor local de datos con las recomendaciones (datos estáticos).
import com.example.descrubemorelia.data.LocalRecommendationsDataProvider

// Importa las pantallas composables que se usarán en la navegación.
import com.example.descrubemorelia.ui.RecommendationDetailScreen


// ==========================================
// 🔸 FUNCIÓN PRINCIPAL DE LA APP (COMPOSABLE)
// ==========================================
@Composable
fun DescubreMoreliaApp() {
    // 🔹 Crea un controlador de navegación (NavController)
    // Se encarga de gestionar el historial de pantallas (backstack)
    val navController = rememberNavController()

    // 🔹 Obtiene una instancia del ViewModel que maneja la lógica y estado de la app
    val viewModel: RecommendationsViewModel = viewModel()

    // 🔹 Obtiene el estado actual (UIState) desde el ViewModel en forma observable
    // collectAsState() convierte el flujo en un estado de Compose que se actualiza automáticamente.
    val uiState = viewModel.uiState.collectAsState().value

    // 🔹 Surface crea un fondo visual (con color del tema) y define el área donde se mostrará el contenido.
    Surface(
        modifier = Modifier.fillMaxSize(),                 // Hace que la superficie ocupe toda la pantalla
        color = MaterialTheme.colorScheme.background        // Usa el color de fondo del tema Material3
    ) {
        // ================================
        // 🔹 NAVHOST — CONTROLADOR DE RUTAS
        // ================================
        NavHost(
            navController = navController,     // Controlador que administra la navegación
            startDestination = "recommendation_list" // Ruta inicial (pantalla principal)
        ) {

            // --------------------------------------------------------
            // 🟢 PANTALLA 1: Lista de recomendaciones ("recommendation_list")
            // --------------------------------------------------------
            composable("recommendation_list") {
                // Muestra la lista de recomendaciones usando el estado del ViewModel.
                RecommendationListScreen(
                    recommendations = uiState.recommendationsList, // Lista de recomendaciones (desde ViewModel)
                    onRecommendationClick = { recommendation ->     // Acción al hacer clic en una recomendación
                        // Actualiza el elemento actual seleccionado en el ViewModel
                        viewModel.updateCurrentRecommendation(recommendation)

                        // Navega a la pantalla de detalle, pasando el ID del elemento seleccionado
                        navController.navigate("recommendation_detail/${recommendation.id}")
                    }
                )
            }

            // --------------------------------------------------------
            // 🟣 PANTALLA 2: Detalle de recomendación ("recommendation_detail/{recommendationId}")
            // --------------------------------------------------------
            composable(
                route = "recommendation_detail/{recommendationId}",  // Ruta con argumento dinámico (ID)
                arguments = listOf(
                    navArgument("recommendationId") { type = NavType.IntType } // Se define que el argumento es un Int
                )
            ) { backStackEntry ->
                // Obtiene el ID del argumento pasado en la navegación
                val recommendationId = backStackEntry.arguments?.getInt("recommendationId") ?: 0

                // Busca la recomendación correspondiente en el proveedor local
                val recommendation = LocalRecommendationsDataProvider
                    .getRecommendations()
                    .find { it.id == recommendationId }
                // Si no se encuentra, usa una recomendación por defecto
                    ?: LocalRecommendationsDataProvider.defaultRecommendation

                // Muestra la pantalla de detalle con la recomendación seleccionada
                RecommendationDetailScreen(
                    recommendation = recommendation,
                    onBackPressed = { navController.popBackStack() } // Regresa a la pantalla anterior
                )
            }
        }
    }
}
