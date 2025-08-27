package com.example.myapplication.android.ui.data.model

import androidx.annotation.DrawableRes

data class Scene (
    val title: String,
    @DrawableRes
    val image: Int,
    var isActive: Boolean = false,
)
