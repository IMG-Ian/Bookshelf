package com.example.bookshelf.network

import com.example.bookshelf.data.BookSearchResponse
import com.example.bookshelf.data.BookVolume
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BooksApiService {

    /**
     * Paso 1: Buscar libros por un término.
     */
    @GET("volumes")
    suspend fun searchBooks(
        @Query("q") query: String
    ): BookSearchResponse

    /**
     * Paso 2: Obtener la info de un libro por su ID.
     */
    @GET("volumes/{volumeId}")
    suspend fun getBookInfo(
        @Path("volumeId") volumeId: String
    ): BookVolume
}