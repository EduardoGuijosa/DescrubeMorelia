package com.example.descrubemorelia.ui.navigation

// Importa anotaciones/composables necesarias para la navegación y composición
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.descrubemorelia.data.LocalRecommendationsDataProvider
import com.example.descrubemorelia.ui.HomeScreen
import com.example.descrubemorelia.ui.RecommendationDetailScreen
import com.example.descrubemorelia.ui.RecommendationListScreen

/**
 * Controla la navegación entre pantallas en la app Descubre Morelia.
 *
 * A continuación el código está documentado linea por linea / bloque por bloque.
 */
@Composable
fun AppNavHost(
    navController: NavHostController,      // controlador de navegación que administra la pila de pantallas
    modifier: Modifier = Modifier          // modifier opcional para aplicar padding/estilo al NavHost
) {
    // NavHost es el contenedor donde se declaran las rutas (destinos) de navegación.
    // startDestination define la ruta inicial que se mostrará al arrancar la app.
    NavHost(
        navController = navController,    // conecta el NavHost con el NavController pasado desde MainActivity
        startDestination = "home",        // ruta inicial (pantalla principal de categorías)
        modifier = modifier               // aplica cualquier Modifier que venga desde el llamador
    ) {
        // -----------------------------
        // Ruta: "home" (pantalla principal)
        // -----------------------------
        composable("home") {
            // Llama a HomeScreen. Cuando el usuario selecciona una categoría,
            // se navega a la ruta "list/<categoria>" usando navController.navigate(...)
            HomeScreen(
                onCategorySelected = { category ->
                    // Navega a la pantalla de lista pasando el nombre de la categoría en la ruta
                    navController.navigate("list/$category")
                }
            )
        }

        // -------------------------------------------------------
        // Ruta: "list/{category}" (lista filtrada por categoría)
        // -------------------------------------------------------
        composable("list/{category}") { backStackEntry ->
            // Obtiene el argumento "category" desde los argumentos del backStackEntry.
            // Si no existe, usamos cadena vacía por seguridad.
            val category = backStackEntry.arguments?.getString("category") ?: ""

            // Pide al proveedor local la lista completa y la filtra por la categoría recibida.
            val recommendations = LocalRecommendationsDataProvider
                .getRecommendations()
                .filter { it.category.equals(category, ignoreCase = true) }

            // Llama al composable que muestra la lista. Le pasamos:
            // - recommendations: lista ya filtrada por categoría
            // - onRecommendationClick: lambda que se ejecuta al tocar un item
            RecommendationListScreen(
                recommendations = recommendations,
                onRecommendationClick = { recommendation ->
                    // Al seleccionar una recomendación, navegamos a la ruta de detalle
                    // pasando el id de la recomendación en la ruta.
                    navController.navigate("detail/${recommendation.id}")
                }
            )
        }

        // -------------------------------------------------------
        // Ruta: "detail/{id}" (pantalla de detalle de una recomendación)
        // -------------------------------------------------------
        composable("detail/{id}") { backStackEntry ->
            // Recupera el argumento "id" como String y lo convierte a Int (si es posible).
            // Si falla la conversión, recommendationId será null.
            val recommendationId = backStackEntry.arguments?.getString("id")?.toIntOrNull()

            // Busca la recomendación correspondiente en la lista del proveedor local.
            // Si no encuentra coincidencia, recommendation será null.
            val recommendation = LocalRecommendationsDataProvider
                .getRecommendations()
                .find { it.id == recommendationId }

            // Si encontramos la recomendación, mostramos la pantalla de detalle.
            // Si no se encuentra, no mostramos nada (podrías manejar un estado "NotFound" aquí).
            if (recommendation != null) {
                RecommendationDetailScreen(
                    recommendation = recommendation,
                    onBackPressed = { navController.popBackStack() } // regresa a la pantalla anterior
                )
            }
        }
    }
}

/*
-----------------------------------------
BLOQUE EXPLICATIVO (qué hace y cómo se relaciona)
-----------------------------------------

Qué hace este archivo
- Define el grafo de navegación de la app (las rutas / pantallas y cómo se enlazan).
- Usa NavHost y composable() para declarar 3 destinos principales:
  1) "home" — pantalla principal de categorías (HomeScreen)
  2) "list/{category}" — lista de recomendaciones filtrada por categoría
  3) "detail/{id}" — detalle de una recomendación por su id

Cómo funcionan los argumentos de navegación
- Las rutas dinámicas incluyen parámetros entre llaves: por ejemplo "list/{category}".
- Cuando se navega a "list/Cafeterías", la pantalla list recibe "Cafeterías" a través de backStackEntry.arguments.
- Igual para "detail/5" que pasa el id 5 como argumento.

Relación con el resto de la app (flujo de datos)
- HomeScreen: muestra las categorías; al seleccionar una categoría llama onCategorySelected, que navega a "list/<categoria>".
- LocalRecommendationsDataProvider: fuente de datos local; aquí se llama getRecommendations() para obtener y filtrar elementos.
- RecommendationListScreen: recibe la lista filtrada y muestra las tarjetas; al tocar una tarjeta ejecuta onRecommendationClick que navega a detalle.
- RecommendationDetailScreen: recibe la recomendación (objeto) y muestra la info completa; onBackPressed usa navController.popBackStack() para volver.

Notas/Mejoras posibles
- Manejo de argumentos ausentes o inválidos: actualmente si no existe la recomendación, no se muestra nada. Podrías:
  • Mostrar una pantalla "No encontrado".
  • Redirigir a la lista por defecto.
- Declarar explícitamente los tipos de argumentos (NavType) si quieres validación estricta. Ejemplo:
  composable(route = "detail/{id}", arguments = listOf(navArgument("id"){ type = NavType.IntType })) { ... }
- Si más adelante agregas ViewModel compartido, podrías obtener la recomendación seleccionada desde el ViewModel en vez de buscarla de nuevo en el proveedor.

Resumen final
- Este archivo es el «mapa» que conecta las pantallas entre sí.
- Mantiene la navegación simple y explícita usando rutas con parámetros.
- Es el punto central para controlar la lógica de navegación de la app Descubre Morelia.
*/



