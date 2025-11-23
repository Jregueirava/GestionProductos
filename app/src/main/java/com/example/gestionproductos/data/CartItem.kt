package com.example.gestionproductos.data

import android.provider.MediaStore
import androidx.annotation.DrawableRes

data class CartItem(
    val id: Int,
    val title: String,
    val image: String = "",
    val thumbnail: String = "",
    val description: String = "",
    val price: Double,
    val quantity: Int = 1
)