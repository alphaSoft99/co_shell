package com.example.myapplication.android.ui.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Room (
    val title: String,
    val subtitle: String,
    val image: String,
    val isActive: Boolean = false,
): Parcelable
