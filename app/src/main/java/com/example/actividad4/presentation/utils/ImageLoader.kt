package com.example.actividad4.presentation.utils

import android.widget.ImageView
import com.example.actividad4.R
import com.squareup.picasso.Picasso

/**
 * Helper para cargar imágenes con Picasso
 * Maneja URLs remotas, placeholders y error drawables
 */
object ImageLoader {

    /**
     * Cargar imagen de URL remota con Picasso
     *
     * @param imageView El ImageView donde cargar la imagen
     * @param url URL de la imagen (https://...)
     * @param placeholderId ID del drawable placeholder
     * @param errorId ID del drawable para errores
     */
    fun loadImage(
        imageView: ImageView,
        url: String?,
        placeholderId: Int = R.drawable.ic_launcher_foreground,
        errorId: Int = R.drawable.ic_launcher_foreground
    ) {
        if (url.isNullOrEmpty()) {
            // Si no hay URL, mostrar el error drawable
            imageView.setImageResource(errorId)
            return
        }

        Picasso.get()
            .load(url)
            .placeholder(placeholderId)
            .error(errorId)
            .fit()
            .centerCrop()
            .into(imageView)
    }

    /**
     * Cargar imagen de perfil
     * Alias para loadImage con configuración optimizada para perfiles
     */
    fun loadProfileImage(
        imageView: ImageView,
        url: String?,
        placeholderId: Int = R.drawable.ic_launcher_foreground,
        errorId: Int = R.drawable.ic_launcher_foreground
    ) {
        loadImage(imageView, url, placeholderId, errorId)
    }

    /**
     * Limpiar caché de Picasso (útil al logout)
     */
    fun clearCache() {
        Picasso.get().invalidate("https://picsum.photos/200")
    }

    /**
     * Cancelar todas las solicitudes pendientes
     */
    fun cancelAllRequests() {
        Picasso.get().pauseTag(Any())
    }

    /**
     * Reanudar solicitudes después de pausarlas
     */
    fun resumeRequests() {
        Picasso.get().resumeTag(Any())
    }
}

