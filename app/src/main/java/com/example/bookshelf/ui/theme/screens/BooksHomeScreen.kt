package com.example.bookshelf.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.bookshelf.R
import com.example.bookshelf.ui.BooksUiState

@Composable
fun BooksHomeScreen(
    booksUiState: BooksUiState,
    modifier: Modifier = Modifier
) {
    when (booksUiState) {
        is BooksUiState.Loading -> LoadingScreen(modifier = modifier)
        is BooksUiState.Success -> ThumbnailsGridScreen(
            thumbnails = booksUiState.thumbnails,
            modifier = modifier
        )
        is BooksUiState.Error -> ErrorScreen(modifier = modifier)
    }
}

/**
 * Pantalla de Carga
 */
@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ) {
        CircularProgressIndicator()
    }
}

/**
 * Pantalla de Error
 */
@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ) {
        // (Opcional: puedes añadir un string a R.string.error_message)
        Text("Error al cargar los datos.")
    }
}

/**
 * Pantalla de Éxito (Cuadrícula de miniaturas)
 */
@Composable
fun ThumbnailsGridScreen(
    thumbnails: List<String>,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2), // 2 columnas fijas
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(4.dp)
    ) {
        items(thumbnails) { thumbnailUrl ->
            BookThumbnailCard(
                thumbnailUrl = thumbnailUrl,
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxWidth()
                    .aspectRatio(1f) // Aspecto 1:1 para que sean cuadrados
            )
        }
    }
}

/**
 * Tarjeta individual para cada miniatura de libro.
 */
@Composable
fun BookThumbnailCard(
    thumbnailUrl: String,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(thumbnailUrl) // URL (ya está en Https)
                .crossfade(true) // Efecto de fundido
                // (Opcional: Añadir placeholders de carga/error)
                // .placeholder(R.drawable.loading_img)
                // .error(R.drawable.error_img)
                .build(),
            contentDescription = "Miniatura del libro", // (Opcional: añadir string resource)
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}