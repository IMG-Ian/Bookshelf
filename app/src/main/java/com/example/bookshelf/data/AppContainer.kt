package com.example.bookshelf.data

import com.example.bookshelf.network.BooksApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Interfaz para la Inyección de Dependencias.
 */
interface AppContainer {
    val booksRepository: BooksRepository
}

/**
 * Implementación del contenedor de DI.
 * Aquí se crea la instancia de Retrofit.
 */
class DefaultAppContainer : AppContainer {

    private val BASE_URL = "https://www.googleapis.com/books/v1/"

    /**
     * Creación del servicio de Retrofit con Gson.
     */
    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .baseUrl(BASE_URL)
        .build()

    /**
     * Instancia del servicio de la API (lazy).
     */
    private val retrofitService: BooksApiService by lazy {
        retrofit.create(BooksApiService::class.java)
    }

    /**
     * Instancia del Repositorio (lazy).
     * Se le inyecta el servicio de la API.
     */
    override val booksRepository: BooksRepository by lazy {
        NetworkBooksRepository(retrofitService)
    }
}