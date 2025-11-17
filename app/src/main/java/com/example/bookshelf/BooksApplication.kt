package com.example.bookshelf

import android.app.Application
import com.example.bookshelf.data.AppContainer
import com.example.bookshelf.data.DefaultAppContainer

class BooksApplication : Application() {
    /**
     * La instancia de AppContainer se crea al iniciar la app
     * y se comparte globalmente.
     */
    lateinit var container: AppContainer
        private set // Solo modificable dentro de esta clase

    override fun onCreate() {
        super.onCreate()
        // Inicializa el contenedor de DI
        container = DefaultAppContainer()
    }
}