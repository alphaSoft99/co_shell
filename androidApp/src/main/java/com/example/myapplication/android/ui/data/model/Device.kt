package com.example.myapplication.android.ui.data.model

import android.os.Parcelable
import androidx.annotation.DrawableRes
import kotlinx.parcelize.Parcelize

@Parcelize
data class Device(
    val title: String,
    val subtitle: String,
    @DrawableRes
    val image: Int,
    val isActive: Boolean = false,
) : Parcelable