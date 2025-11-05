package com.example.descrubemorelia.ui

// ===================================================
// 🔹 IMPORTACIONES Y SU FUNCIÓN EN ESTE ARCHIVO
// ===================================================

import androidx.compose.foundation.Image                    // Para mostrar imágenes (banners e íconos)
import androidx.compose.foundation.clickable                // Permite que un elemento responda a clics
import androidx.compose.foundation.layout.*                 // Contiene herramientas para organizar vistas (Column, Row, Box)
import androidx.compose.foundation.lazy.LazyColumn          // Lista optimizada que carga elementos al hacer scroll
import androidx.compose.foundation.shape.RoundedCornerShape // Da forma redondeada a los bordes de un Card o imagen
import androidx.compose.material3.*                        // Componentes visuales del diseño Material 3
import androidx.compose.runtime.Composable                  // Permite declarar funciones composables
import androidx.compose.ui.Alignment                        // Alineación de elementos dentro de un contenedor
import androidx.compose.ui.Modifier                         // Modificador que controla tamaño, padding, clics, etc.
import androidx.compose.ui.draw.clip                        // Permite recortar imágenes o layouts con esquinas redondeadas
import androidx.compose.ui.layout.ContentScale               // Define cómo se adapta una imagen a su contenedor
import androidx.compose.ui.res.painterResource               // Carga imágenes desde recursos (res/drawable)
import androidx.compose.ui.res.stringResource                // Carga textos desde recursos (res/values/strings.xml)
import androidx.compose.ui.text.font.FontWeight              // Permite aplicar negritas o estilos de texto
import androidx.compose.ui.unit.dp                           // Define medidas en “dp” (density-independent pixels)
import com.example.descrubemorelia.R                        // Acceso a los recursos del proyecto (imágenes, strings)
import com.example.descrubemorelia.data.Recommendation      // Import de modelo (no se usa directamente aquí pero está disponible)


// ===================================================
// 🏠 PANTALLA PRINCIPAL — HomeScreen()
// ===================================================

/**
 * Pantalla principal de la app Descubre Morelia.
 * Muestra las categorías principales (Cafeterías, Parques, etc.) como tarjetas.
 *
 * @param onCategorySelected función que se ejecuta al hacer clic en una categoría.
 *                           Navega a la lista de lugares de esa categoría.
 */
@Composable
fun HomeScreen(
    onCategorySelected: (String) -> Unit // Callback para manejar la navegación al seleccionar una categoría
) {
    // ===========================================
    // 🔸 Lista de categorías a mostrar
    // Cada categoría tiene nombre, ícono y banner
    // ===========================================
    val categories = listOf(
        CategoryItem(
            name = "Cafeterías",
            icon = R.drawable.ic_cafe_square,
            banner = R.drawable.ic_cafe_banner
        ),
        CategoryItem(
            name = "Restaurantes",
            icon = R.drawable.ic_restaurante_square,
            banner = R.drawable.ic_restaurante_banner
        ),
        CategoryItem(
            name = "Parques",
            icon = R.drawable.ic_parque_square,
            banner = R.drawable.ic_parque_banner
        ),
        CategoryItem(
            name = "Centros Comerciales",
            icon = R.drawable.ic_restaurante_square, // (Puedes reemplazar por un ícono propio de centros comerciales)
            banner = R.drawable.ic_restaurante_banner
        )
    )

    // ===========================================
    // 🔹 Lista desplazable (LazyColumn)
    // Muestra una tarjeta por cada categoría
    // ===========================================
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()     // Ocupa toda la pantalla
            .padding(16.dp),   // Márgenes alrededor
        verticalArrangement = Arrangement.spacedBy(16.dp) // Espaciado vertical entre tarjetas
    ) {
        // items() recorre la lista de categorías
        items(categories.size) { index ->
            // Crea una tarjeta visual para cada categoría
            CategoryCard(
                category = categories[index],
                onClick = { onCategorySelected(categories[index].name) } // Navega al hacer clic
            )
        }
    }
}


// ===================================================
// 🔸 TARJETA VISUAL — CategoryCard()
// ===================================================

/**
 * Composable que representa una tarjeta visual de categoría.
 *
 * @param category Objeto CategoryItem con el nombre, ícono y banner.
 * @param onClick Acción a ejecutar cuando se hace clic en la tarjeta.
 */
@Composable
fun CategoryCard(
    category: CategoryItem,
    onClick: () -> Unit
) {
    // Tarjeta de Material3
    Card(
        modifier = Modifier
            .fillMaxWidth()        // La tarjeta ocupa todo el ancho del contenedor
            .clickable { onClick() }, // Responde a clics
        shape = RoundedCornerShape(16.dp), // Bordes redondeados
        elevation = CardDefaults.cardElevation(6.dp) // Sombra (elevación)
    ) {
        Column {
            // ===========================================
            // 🔹 Imagen superior (banner de categoría)
            // ===========================================
            Image(
                painter = painterResource(id = category.banner), // Carga el banner desde recursos
                contentDescription = category.name,               // Descripción accesible
                contentScale = ContentScale.Crop,                 // Cubre todo el espacio manteniendo proporciones
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)) // Redondea solo la parte superior
            )

            // ===========================================
            // 🔹 Fila con el ícono y el nombre
            // ===========================================
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically, // Centra verticalmente el ícono y el texto
                horizontalArrangement = Arrangement.Start       // Los alinea a la izquierda
            ) {
                // Ícono de la categoría
                Image(
                    painter = painterResource(id = category.icon),
                    contentDescription = null,     // Decorativo, no accesible
                    modifier = Modifier
                        .size(48.dp)              // Tamaño del ícono
                        .padding(end = 12.dp)     // Espacio entre ícono y texto
                )

                // Nombre de la categoría
                Text(
                    text = category.name,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}


// ===================================================
// 🧱 MODELO DE DATOS — CategoryItem
// ===================================================

/**
 * Clase simple que representa una categoría mostrada en la pantalla de inicio.
 *
 * @param name Nombre de la categoría (ejemplo: "Cafeterías")
 * @param icon Recurso drawable del ícono cuadrado
 * @param banner Recurso drawable de la imagen banner (horizontal)
 */
data class CategoryItem(
    val name: String,
    val icon: Int,
    val banner: Int
)

