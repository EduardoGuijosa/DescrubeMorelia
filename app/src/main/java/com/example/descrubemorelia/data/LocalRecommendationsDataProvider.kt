package com.example.descrubemorelia.data

// Importa los recursos del proyecto (imágenes y textos definidos en res/)
import com.example.descrubemorelia.R
// Importa la clase Recommendation, que define el modelo de datos para cada lugar
import com.example.descrubemorelia.data.Recommendation

/**
 * 📍 Proveedor local de datos para la app Descubre Morelia.
 *
 * Este objeto actúa como una "base de datos local" simulada,
 * almacenando una lista estática con recomendaciones de lugares
 * para visitar en la ciudad de Morelia.
 *
 * Es un objeto singleton (solo existe una instancia durante toda la ejecución).
 */
object LocalRecommendationsDataProvider {

    // 🟢 Recomendación por defecto (la primera de la lista)
    val defaultRecommendation = getRecommendations()[0]

    /**
     * 🔹 Devuelve la lista completa de recomendaciones de lugares.
     *
     * Cada recomendación contiene:
     *  - Un id único
     *  - Título, subtítulo y detalles (referencias a strings.xml)
     *  - Imágenes cuadradas y tipo banner (referencias a drawables)
     *  - Categoría (Cafeterías, Parques, Restaurantes, etc.)
     */
    fun getRecommendations(): List<Recommendation> {

        // 🔸 Retorna una lista inmutable de objetos Recommendation
        return listOf(

            // ======================
            // ☕ --- CAFETERÍAS ---
            // ======================

            Recommendation(
                id = 1, // Identificador único
                titleResourceId = R.string.cafe_europa_title, // Título desde strings.xml
                subtitleResourceId = R.string.cafe_europa_subtitle, // Subtítulo breve
                imageResourceId = R.drawable.ic_cafe_square, // Imagen cuadrada
                imageBannerResourceId = R.drawable.ic_cafe_banner, // Imagen tipo banner
                detailsResourceId = R.string.cafe_europa_details, // Texto detallado
                category = "Cafeterías" // Categoría a la que pertenece
            ),

            Recommendation(
                id = 2,
                titleResourceId = R.string.cafe_neo_title,
                subtitleResourceId = R.string.cafe_neo_subtitle,
                imageResourceId = R.drawable.ic_cafe_square,
                imageBannerResourceId = R.drawable.ic_cafe_banner,
                detailsResourceId = R.string.cafe_neo_details,
                category = "Cafeterías"
            ),

            // ======================
            // 🌳 --- PARQUES ---
            // ======================

            Recommendation(
                id = 3,
                titleResourceId = R.string.parque_cuauhtemoc_title,
                subtitleResourceId = R.string.parque_cuauhtemoc_subtitle,
                imageResourceId = R.drawable.ic_parque_square,
                imageBannerResourceId = R.drawable.ic_parque_banner,
                detailsResourceId = R.string.parque_cuauhtemoc_details,
                category = "Parques"
            ),

            Recommendation(
                id = 4,
                titleResourceId = R.string.parque_villahermosa_title,
                subtitleResourceId = R.string.parque_villahermosa_subtitle,
                imageResourceId = R.drawable.ic_parque_square,
                imageBannerResourceId = R.drawable.ic_parque_banner,
                detailsResourceId = R.string.parque_villahermosa_details,
                category = "Parques"
            ),

            // ======================
            // 🍽️ --- RESTAURANTES ---
            // ======================

            Recommendation(
                id = 5,
                titleResourceId = R.string.restaurant_san_miguelito_title,
                subtitleResourceId = R.string.restaurant_san_miguelito_subtitle,
                imageResourceId = R.drawable.ic_restaurante_square,
                imageBannerResourceId = R.drawable.ic_restaurante_banner,
                detailsResourceId = R.string.restaurant_san_miguelito_details,
                category = "Restaurantes"
            ),

            Recommendation(
                id = 6,
                titleResourceId = R.string.restaurant_los_mirasoles_title,
                subtitleResourceId = R.string.restaurant_los_mirasoles_subtitle,
                imageResourceId = R.drawable.ic_restaurante_square,
                imageBannerResourceId = R.drawable.ic_restaurante_banner,
                detailsResourceId = R.string.restaurant_los_mirasoles_details,
                category = "Restaurantes"
            ),

            // ======================
            // 🏬 --- CENTROS COMERCIALES ---
            // ======================

            Recommendation(
                id = 7,
                titleResourceId = R.string.mall_paseo_title,
                subtitleResourceId = R.string.mall_paseo_subtitle,
                imageResourceId = R.drawable.ic_centroscomerciales_square,
                imageBannerResourceId = R.drawable.ic_centroscomerciales_banner,
                detailsResourceId = R.string.mall_paseo_details,
                category = "Centros Comerciales"
            ),

            Recommendation(
                id = 8,
                titleResourceId = R.string.mall_espacio_title,
                subtitleResourceId = R.string.mall_espacio_subtitle,
                imageResourceId = R.drawable.ic_centroscomerciales_square,
                imageBannerResourceId = R.drawable.ic_centroscomerciales_banner,
                detailsResourceId = R.string.mall_espacio_details,
                category = "Centros Comerciales"
            )
        )
    }
}

/**
 * 🧩 RESUMEN GENERAL:
 *
 * 📘 Qué hace:
 * Este archivo define un proveedor local de datos (sin conexión a internet).
 * Contiene una lista de lugares de la ciudad de Morelia, organizada por categorías.
 *
 * ⚙️ Cómo funciona:
 * - La función getRecommendations() devuelve una lista de objetos Recommendation.
 * - Cada objeto Recommendation se asocia con recursos gráficos y textuales definidos en res/.
 * - La propiedad defaultRecommendation da un lugar inicial por defecto.
 *
 * 🔗 Relación con otras clases:
 * - Usado por: RecommendationsViewModel → obtiene los datos para la interfaz.
 * - Mostrado en: RecommendationListScreen y RecommendationDetailScreen.
 * - Permite seguir el patrón MVVM (Modelo - Vista - ViewModel),
 *   separando la capa de datos de la lógica de la interfaz.
 */


