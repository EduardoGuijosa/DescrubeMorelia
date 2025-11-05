package com.example.descrubemorelia.ui

// ===================================================
// 🔹 IMPORTACIONES Y SU FUNCIÓN EN ESTE ARCHIVO
// ===================================================

import androidx.compose.foundation.Image               // Para mostrar imágenes
import androidx.compose.foundation.layout.*             // Para organizar elementos (Column, Spacer, Padding, etc.)
import androidx.compose.material3.*                    // Componentes visuales Material 3 (Scaffold, TopAppBar, Text, etc.)
import androidx.compose.runtime.Composable              // Permite definir funciones @Composable (UI declarativa)
import androidx.compose.ui.Modifier                     // Modificadores para tamaño, padding, etc.
import androidx.compose.ui.layout.ContentScale           // Controla cómo se ajusta una imagen a su contenedor
import androidx.compose.ui.res.painterResource           // Carga imágenes desde los recursos (res/drawable)
import androidx.compose.ui.res.stringResource            // Carga textos desde los recursos (res/values/strings.xml)
import androidx.compose.ui.unit.dp                       // Define medidas en “dp” (density-independent pixels)
import com.example.descrubemorelia.R                    // Accede a los recursos del proyecto (imágenes, textos)
import com.example.descrubemorelia.data.Recommendation  // Modelo de datos con la información de cada recomendación


// ===================================================
// 📄 PANTALLA DE DETALLE — RecommendationDetailScreen()
// ===================================================

/**
 * Pantalla que muestra los detalles de una recomendación (ejemplo: una cafetería específica).
 *
 * @param recommendation Objeto de tipo Recommendation que contiene todos los datos a mostrar.
 * @param onBackPressed Función que se ejecuta al presionar el botón de retroceso.
 */
@OptIn(ExperimentalMaterial3Api::class) // Se usa porque TopAppBar aún está marcada como experimental en Material3
@Composable
fun RecommendationDetailScreen(
    recommendation: Recommendation, // Recomendación actual (nombre, descripción, imagen, etc.)
    onBackPressed: () -> Unit        // Acción que se ejecuta al presionar el botón “Atrás”
) {

    // ===================================================
    // 🧱 Scaffold: estructura base de pantalla
    // Incluye una barra superior (TopAppBar) y un cuerpo (content)
    // ===================================================
    Scaffold(
        topBar = {
            // 🔹 Barra superior con título y botón de regreso
            TopAppBar(
                title = {
                    // Muestra el título de la recomendación (extraído de resources)
                    Text(text = stringResource(id = recommendation.titleResourceId))
                },
                navigationIcon = {
                    // Ícono de “regresar” en la esquina izquierda
                    IconButton(onClick = { onBackPressed() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back), // Ícono de flecha hacia atrás
                            contentDescription = stringResource(id = R.string.back_button) // Descripción accesible
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        // ===================================================
        // 🧩 Contenido principal debajo de la barra superior
        // ===================================================
        Column(
            modifier = Modifier
                .fillMaxSize()               // Ocupa toda la pantalla
                .padding(paddingValues)      // Respeta el espacio ocupado por la TopAppBar
                .padding(16.dp)              // Margen interno para el contenido
        ) {
            // 🔹 Imagen principal (banner del lugar)
            Image(
                painter = painterResource(id = recommendation.imageBannerResourceId),
                contentDescription = stringResource(id = recommendation.titleResourceId),
                contentScale = ContentScale.Crop, // Ajusta la imagen recortando para llenar el espacio
                modifier = Modifier
                    .fillMaxWidth()          // Imagen ocupa todo el ancho disponible
                    .height(200.dp)          // Altura fija de 200dp
            )

            // Espacio entre la imagen y el texto
            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 Texto con los detalles o descripción del lugar
            Text(
                text = stringResource(id = recommendation.detailsResourceId), // Texto descriptivo desde strings.xml
                style = MaterialTheme.typography.bodyLarge                    // Estilo de texto del tema Material
            )
        }
    }
}


