package com.example.descrubemorelia.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/**
 * Modelo de datos para representar una recomendación de lugar en la app Descubre Morelia.
 * Cada objeto de esta clase contiene la información necesaria para mostrar un sitio recomendado.
 */
data class Recommendation(

    val id: Int, // Identificador único de la recomendación

    @StringRes
    val titleResourceId: Int, // Recurso de texto con el nombre del lugar (por ejemplo: "Café Europa")

    @StringRes
    val subtitleResourceId: Int, // Recurso de texto con una breve descripción o lema

    @DrawableRes
    val imageResourceId: Int, // Imagen cuadrada (ícono) asociada al lugar

    @DrawableRes
    val imageBannerResourceId: Int, // Imagen tipo banner (horizontal) del lugar

    @StringRes
    val detailsResourceId: Int, // Recurso de texto con la descripción detallada del lugar

    val category: String // Categoría a la que pertenece (Cafeterías, Parques, Restaurantes, etc.)
)

/*
---------------------------------------------------------
📘 Cómo funciona esta clase en la app Descubre Morelia
---------------------------------------------------------

🔹 Esta clase es el modelo de datos principal. Representa cada "recomendación" o lugar de interés.

🔹 Cada campo apunta a recursos (strings o drawables) definidos en los archivos XML dentro de res/.

🔹 Los objetos de tipo Recommendation se crean en la clase LocalRecommendationsDataProvider,
   que actúa como una base de datos local estática.

🔹 El ViewModel (RecommendationsViewModel) usa estos objetos para mostrar la información
   en las pantallas de lista y detalle de la app.

Ejemplo visual del flujo:
  📦 Recommendation → 🧠 RecommendationsViewModel → 🎨 Pantalla de Lista / Detalle (UI Compose)
*/

