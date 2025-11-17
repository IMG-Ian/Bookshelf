package com.example.bookshelf.data

import com.google.gson.annotations.SerializedName

/**
 * Respuesta de la primera llamada (búsqueda).
 * Contiene la lista de libros (items).
 */
data class BookSearchResponse(
    @SerializedName("items")
    val items: List<BookItem>
)

/**
 * Un solo libro en la lista de búsqueda.
 * Solo nos interesa su ID.
 */
data class BookItem(
    @SerializedName("id")
    val id: String
)

/**
 * Respuesta de la segunda llamada (volumen específico).
 */
data class BookVolume(
    @SerializedName("volumeInfo")
    val volumeInfo: VolumeInfo
)

/**
 * Contiene los enlaces de las imágenes.
 * Lo hacemos nulable (?) por seguridad.
 */
data class VolumeInfo(
    @SerializedName("imageLinks")
    val imageLinks: ImageLinks?
)

/**
 * Contiene la URL de la miniatura (thumbnail).
 * También lo hacemos nulable (?).
 */
data class ImageLinks(
    @SerializedName("thumbnail")
    val thumbnail: String?
)