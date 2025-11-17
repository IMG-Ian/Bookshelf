package com.example.bookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookshelf.ui.BooksViewModel
import com.example.bookshelf.ui.screens.BooksHomeScreen
import com.example.bookshelf.ui.theme.BookshelfTheme // (Tu tema de Compose)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BookshelfTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Obtenemos el ViewModel usando la Factory de DI
                    val booksViewModel: BooksViewModel =
                        viewModel(factory = BooksViewModel.Factory)

                    BooksHomeScreen(
                        booksUiState = booksViewModel.booksUiState,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}