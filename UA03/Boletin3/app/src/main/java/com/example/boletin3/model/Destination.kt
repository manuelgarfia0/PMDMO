package com.example.boletin3.model

import androidx.annotation.DrawableRes

data class Destination(
    val id: Int,
    val name: String,
    val country: String,
    val description: String,
    @param:DrawableRes val imageRes: Int
)
