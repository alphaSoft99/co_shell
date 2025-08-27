package com.example.myapplication.android.ui.presentation.main.bottomnav

import BottomBarScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.android.ui.data.model.Device
import com.example.myapplication.android.ui.data.model.Room
import com.example.myapplication.android.ui.presentation.main.dashboard.DashboardScreen
import com.example.myapplication.android.ui.presentation.main.profile.ProfileScreen
import com.example.myapplication.android.ui.presentation.main.rooms.RoomsScreen

@Composable
fun BottomNavGraph(
    navController: NavHostController,
    navigateToDevice: (Device) -> Unit,
    navigateToRoom: (Room) -> Unit,
    navigateToEditProfile: () -> Unit,
    navigateToNotification: () -> Unit,
    showAddScene: () -> Unit,
    showAddRoom: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = BottomBarScreen.Dashboard.route,
    ) {
        composable(route = BottomBarScreen.Dashboard.route) {
            DashboardScreen(deviceClicked = {
                navigateToDevice(it)
            }, showAddDevice = {
                showAddScene()
            })
        }
        composable(route = BottomBarScreen.Rooms.route) {
            RoomsScreen(roomClicked = {
                navigateToRoom(it)
            }, showAddRoom = {
                showAddRoom()
            })
        }
        composable(route = BottomBarScreen.Profile.route) {
            ProfileScreen(
                navigateToEditProfile = {
                    navigateToEditProfile()
                },
                navigateToNotification = {
                    navigateToNotification()
                }
            )
        }
    }
}