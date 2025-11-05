package com.example.descrubemorelia.ui

// ===================================================
// 🔹 IMPORTACIONES Y SU FUNCIÓN
// ===================================================

import androidx.compose.foundation.Image              // Permite mostrar imágenes en pantalla
import androidx.compose.foundation.clickable          // Permite que un elemento sea clickeable (tap)
import androidx.compose.foundation.layout.*           // Proporciona estructuras de diseño (Column, Row, Spacer, etc.)
import androidx.compose.foundation.lazy.LazyColumn    // Lista vertical eficiente (solo renderiza lo visible)
import androidx.compose.material3.*                   // Componentes visuales basados en Material Design 3
import androidx.compose.runtime.Composable             // Permite definir funciones @Composable (UI declarativa)
import androidx.compose.ui.Alignment                  // Alineación de elementos en layouts
import androidx.compose.ui.Modifier                    // Modificadores para tamaño, padding, etc.
import androidx.compose.ui.layout.ContentScale         // Controla cómo la imagen se adapta al contenedor
import androidx.compose.ui.res.painterResource         // Carga imágenes desde los recursos (drawable)
import androidx.compose.ui.res.stringResource          // Carga texto desde los recursos (strings.xml)
import androidx.compose.ui.text.font.FontWeight        // Permite configurar el grosor del texto
import androidx.compose.ui.unit.dp                     // Define medidas en “dp” (density-independent pixels)
import com.example.descrubemorelia.data.Recommendation // Modelo de datos que representa una recomendación


// ===================================================
// 📄 RecommendationListScreen()
// Pantalla que muestra una lista de recomendaciones
// ===================================================

@OptIn(ExperimentalMaterial3Api::class) // Se usa porque TopAppBar es experimental en Material3
@Composable
fun RecommendationListScreen(
    recommendations: List<Recommendation>,              // Lista de lugares a mostrar
    onRecommendationClick: (Recommendation) -> Unit     // Acción al tocar una tarjeta
) {

    // Scaffold es la estructura base de la pantalla
    Scaffold(
        topBar = {
            // 🔹 Barra superior con el título de la pantalla
            TopAppBar(
                title = { Text("Descubre Morelia") }    // Título mostrado en la barra superior
            )
        }
    ) { paddingValues ->

        // ===================================================
        // 🧱 LazyColumn — Lista vertical que muestra las recomendaciones
        // ===================================================
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()              // Ocupa todo el espacio disponible
                .padding(paddingValues)     // Evita superponerse con la barra superior
                .padding(16.dp),            // Márgenes generales de la lista
            verticalArrangement = Arrangement.spacedBy(16.dp) // Espaciado entre tarjetas
        ) {
            // Crea un ítem (tarjeta) por cada recomendación
            items(recommendations.size) { index ->
                RecommendationCard(
                    recommendation = recommendations[index],          // Elemento actual
                    onClick = { onRecommendationClick(recommendations[index]) } // Acción al tocar la tarjeta
                )
            }
        }
    }
}


// ===================================================
// 📄 RecommendationCard()
// Muestra una tarjeta individual con la info del lugar
// ===================================================
@Composable
fun RecommendationCard(
    recommendation: Recommendation,  // Datos de la recomendación actual
    onClick: () -> Unit               // Acción al presionar la tarjeta
) {
    // Tarjeta contenedora (con sombreado y borde redondeado)
    Card(
        modifier = Modifier
            .fillMaxWidth()           // La tarjeta ocupa todo el ancho disponible
            .clickable { onClick() }, // Hace que la tarjeta sea clickeable
        elevation = CardDefaults.cardElevation(4.dp) // Sombra sutil
    ) {
        Column {
            // 🔹 Imagen principal del lugar
            Image(
                painter = painterResource(id = recommendation.imageResourceId), // Imagen de recurso drawable
                contentDescription = stringResource(id = recommendation.titleResourceId), // Texto alternativo accesible
                contentScale = ContentScale.Crop, // Escala para llenar el ancho sin deformar
                modifier = Modifier
                    .fillMaxWidth()    // Imagen del mismo ancho que la tarjeta
                    .height(180.dp)    // Altura fija
            )

            // 🔹 Texto (título y subtítulo) dentro de la tarjeta
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = stringResource(id = recommendation.titleResourceId), // Nombre del lugar
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold) // Texto grande y en negrita
                )
                Spacer(modifier = Modifier.height(8.dp)) // Espaciado entre título y subtítulo
                Text(
                    text = stringResource(id = recommendation.subtitleResourceId), // Descripción corta o ubicación
                    style = MaterialTheme.typography.bodyMedium // Texto de cuerpo medio
                )
            }
        }
    }
}

