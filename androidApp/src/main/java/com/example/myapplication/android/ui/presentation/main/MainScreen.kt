package com.example.myapplication.android.ui.presentation.main

import com.example.myapplication.android.ui.presentation.main.bottomnav.BottomNav
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.myapplication.android.ui.data.model.Device
import com.example.myapplication.android.ui.data.model.Room

@Composable
fun MainScreen(
    navigateToDevice: (Device) -> Unit,
    navigateToRoom: (Room) -> Unit,
    navigateToEditProfile: () -> Unit,
    navigateToNotification: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        BottomNav(
            navigateToDevice = navigateToDevice,
            navigateToRoom = navigateToRoom,
            navigateToEditProfile = navigateToEditProfile,
            navigateToNotification = navigateToNotification,
            )
    }
}