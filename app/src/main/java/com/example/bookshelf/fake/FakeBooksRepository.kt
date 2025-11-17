package com.example.bookshelf.fake

import com.example.bookshelf.data.BooksRepository
import java.io.IOException

class FakeBooksRepository : BooksRepository {

    // Una bandera para simular errores de red
    var shouldThrowError = false

    // Una lista de datos falsos para devolver en caso de éxito
    private val fakeThumbnailList = listOf(
        "https://fake.url/img1.png",
        "https://fake.url/img2.png"
    )

    /**
     * Sobrescribimos el método de la interfaz.
     */
    override suspend fun getBookThumbnails(query: String): List<String> {
        if (shouldThrowError) {
            // Simulamos un error de red
            throw IOException("Error de red simulado")
        }
        // Devolvemos los datos falsos
        return fakeThumbnailList
    }
}