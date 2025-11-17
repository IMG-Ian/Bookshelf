package com.example.bookshelf.data

import com.example.bookshelf.network.BooksApiService

/**
 * Interfaz para el repositorio.
 * Abstrae el origen de datos (red o falso).
 */
interface BooksRepository {
    /**
     * Obtiene una lista de URLs de miniaturas para una consulta.
     * Devuelve solo la lista de strings (URLs seguras).
     */
    suspend fun getBookThumbnails(query: String): List<String>
}

/**
 * Implementación del repositorio que usa la red.
 * Recibe el ApiService por inyección de dependencias.
 */
class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {

    override suspend fun getBookThumbnails(query: String): List<String> {
        val thumbnailUrls = mutableListOf<String>()

        // 1. Primera llamada: Obtener la lista de IDs
        val searchResponse = booksApiService.searchBooks(query)

        // 2. Iterar sobre cada libro y hacer la segunda llamada
        for (item in searchResponse.items) {
            try {
                // 3. Segunda llamada: Obtener info del volumen
                val volume = booksApiService.getBookInfo(item.id)

                // 4. Extraer la URL de la miniatura
                val thumbnailUrl = volume.volumeInfo?.imageLinks?.thumbnail

                // 5. Corregir HTTP -> HTTPS y añadir a la lista
                // ¡IMPORTANTE! El proyecto pide reemplazar http por https
                thumbnailUrl?.let {
                    val secureUrl = it.replace("http://", "https://")
                    thumbnailUrls.add(secureUrl)
                }
            } catch (e: Exception) {
                // Ignorar errores de libros individuales (ej. si no tiene miniatura)
                println("Error al obtener el libro ${item.id}: ${e.message}")
            }
        }

        return thumbnailUrls
    }
}