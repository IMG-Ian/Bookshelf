package com.example.bookshelf.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.bookshelf.BooksApplication
import com.example.bookshelf.data.BooksRepository
import kotlinx.coroutines.launch
import java.io.IOException

/**
 * Definición del estado de la UI.
 */
sealed interface BooksUiState {
    data class Success(val thumbnails: List<String>) : BooksUiState
    object Error : BooksUiState
    object Loading : BooksUiState
}

class BooksViewModel(private val booksRepository: BooksRepository) : ViewModel() {

    /**
     * El estado de la UI, expuesto como mutable para Compose.
     */
    var booksUiState: BooksUiState by mutableStateOf(BooksUiState.Loading)
        private set

    init {
        // Cargar los libros al iniciar el ViewModel
        // Usamos "jazz+history" como ejemplo, como en el proyecto.
        getBooks("jazz+history")
    }

    /**
     * Función para obtener los libros desde el repositorio.
     */
    fun getBooks(query: String) {
        viewModelScope.launch {
            booksUiState = BooksUiState.Loading
            try {
                val thumbnails = booksRepository.getBookThumbnails(query)
                booksUiState = BooksUiState.Success(thumbnails)
            } catch (e: IOException) { // Error de red
                booksUiState = BooksUiState.Error
            } catch (e: Exception) { // Otro error
                booksUiState = BooksUiState.Error
            }
        }
    }

    /**
     * Factory para la Inyección de Dependencias.
     * Esto le dice a la UI cómo crear el ViewModel
     * y le pasa el repositorio desde el AppContainer.
     */
    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as BooksApplication)
                val booksRepository = application.container.booksRepository
                BooksViewModel(booksRepository = booksRepository)
            }
        }
    }
}