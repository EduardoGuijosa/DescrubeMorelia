package com.example.descrubemorelia.ui

// ===================================================
// 🔹 IMPORTACIONES Y SU FUNCIÓN
// ===================================================

import androidx.lifecycle.ViewModel               // Clase base para ViewModels (gestiona la lógica y estado)
import com.example.descrubemorelia.data.LocalRecommendationsDataProvider // Fuente local de datos (lista de lugares)
import com.example.descrubemorelia.data.Recommendation                   // Modelo de datos: una recomendación
import kotlinx.coroutines.flow.MutableStateFlow     // Flujo mutable que mantiene el estado actual
import kotlinx.coroutines.flow.StateFlow            // Versión inmutable (para exponer el estado a la UI)
import kotlinx.coroutines.flow.update               // Permite actualizar el valor del flujo de forma segura


// ===================================================
// 🧠 ViewModel principal de la app
// ===================================================

/**
 * ViewModel para la app Descubre Morelia.
 * Gestiona el estado de la interfaz (lista de lugares, lugar actual y navegación).
 */
class RecommendationsViewModel : ViewModel() {

    // ---------------------------------------------------
    // 🔸 _uiState: flujo privado que guarda el estado interno de la interfaz
    // ---------------------------------------------------
    private val _uiState = MutableStateFlow(
        RecommendationsUiState(
            // Se inicializa con la lista completa de recomendaciones
            recommendationsList = LocalRecommendationsDataProvider.getRecommendations(),

            // Define cuál será la recomendación actual por defecto (la primera o la de respaldo)
            currentRecommendation = LocalRecommendationsDataProvider.getRecommendations().getOrElse(0) {
                LocalRecommendationsDataProvider.defaultRecommendation
            }
        )
    )

    // 🔹 uiState: versión pública y de solo lectura del estado
    val uiState: StateFlow<RecommendationsUiState> = _uiState


    // ===================================================
    // 🟢 FUNCIONES DEL VIEWMODEL
    // ===================================================

    /**
     * Cambia la recomendación actualmente seleccionada
     * (por ejemplo, cuando el usuario toca una tarjeta en la lista).
     */
    fun updateCurrentRecommendation(selected: Recommendation) {
        _uiState.update {
            // Crea una nueva copia del estado con el lugar actualizado
            it.copy(currentRecommendation = selected)
        }
    }

    /**
     * Indica que la app debe mostrar la pantalla de lista de lugares.
     * Se puede usar para volver desde la vista de detalle.
     */
    fun navigateToListPage() {
        _uiState.update {
            it.copy(isShowingListPage = true)
        }
    }

    /**
     * Indica que la app debe mostrar la pantalla de detalle de un lugar.
     * Se usa cuando el usuario selecciona una recomendación.
     */
    fun navigateToDetailPage() {
        _uiState.update {
            it.copy(isShowingListPage = false)
        }
    }
}


// ===================================================
// 📦 DATA CLASS: Estado completo de la interfaz
// ===================================================

/**
 * Estado de la interfaz de la app Descubre Morelia.
 * Representa lo que se está mostrando actualmente.
 */
data class RecommendationsUiState(
    val recommendationsList: List<Recommendation> = emptyList(), // Lista de lugares disponibles
    val currentRecommendation: Recommendation = LocalRecommendationsDataProvider.defaultRecommendation, // Lugar actual
    val isShowingListPage: Boolean = true // true = lista visible, false = detalle visible
)

