@file:OptIn(ExperimentalMaterialApi::class)

package com.example.myapplication.android.ui.presentation.main.bottomnav

import BottomBarScreen
import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.dokar.sheets.BottomSheetState
import com.dokar.sheets.m3.BottomSheet
import com.dokar.sheets.m3.BottomSheetLayout
import com.dokar.sheets.rememberBottomSheetState
import com.example.myapplication.android.ui.data.model.Device
import com.example.myapplication.android.ui.data.model.Room
import com.example.myapplication.android.ui.presentation.main.dashboard.AddDeviceSheet
import com.example.myapplication.android.ui.presentation.main.dashboard.AddSceneSheet
import com.example.myapplication.android.ui.presentation.main.dashboard.SceneAddedSheet
import com.example.myapplication.android.ui.presentation.main.dashboard.SceneNameSheet
import com.example.myapplication.android.ui.presentation.main.rooms.AddRoomSheet
import com.example.myapplication.android.ui.presentation.main.rooms.RoomAddedSheet
import com.example.myapplication.android.ui.presentation.main.rooms.RoomDeviceSheet
import com.example.myapplication.android.ui.presentation.main.rooms.RoomNameSheet
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.naturalWhite
import kotlinx.coroutines.launch

@Composable
fun BottomNav(
    navigateToDevice: (Device) -> Unit,
    navigateToRoom: (Room) -> Unit,
    navigateToEditProfile: () -> Unit,
    navigateToNotification: () -> Unit,
) {
    val navController = rememberNavController()
    val coroutineScope = rememberCoroutineScope()

    val addSceneState = rememberBottomSheetState()
    val sceneNameState = rememberBottomSheetState()
    val addDeviceState = rememberBottomSheetState()
    val sceneAddedState = rememberBottomSheetState()
    var sceneCreated by remember { mutableStateOf(false) }

    val roomNameState = rememberBottomSheetState()
    val addRoomState = rememberBottomSheetState()
    val roomDeviceState = rememberBottomSheetState()
    val roomAddedState = rememberBottomSheetState()

    Box {
        Scaffold(
            bottomBar = { BottomBar(navController = navController) },
            backgroundColor = Color.White
        ) {
            Modifier.padding(it)
            BottomNavGraph(
                navController = navController,
                navigateToDevice = navigateToDevice,
                navigateToRoom = navigateToRoom,
                navigateToEditProfile = navigateToEditProfile,
                navigateToNotification = navigateToNotification,
                showAddScene = {
                    coroutineScope.launch {
                        addSceneState.expand()
                    }
                },
                showAddRoom = {
                    coroutineScope.launch {
                        roomNameState.expand()
                    }
                },
            )
        }
        BottomSheet(state = addSceneState) {
            AddSceneSheet(
                next = {
                    sceneCreated = false
                    coroutineScope.launch {
                        addSceneState.collapse()
                        addDeviceState.expand()
                    }
                },
                create = {
                    sceneCreated = true
                    coroutineScope.launch {
                        addSceneState.collapse()
                        sceneNameState.expand()
                    }
                }
            )
        }
        BottomSheet(state = roomNameState) {
            RoomNameSheet(
                next = {
                    coroutineScope.launch {
                        roomNameState.collapse()
                        addRoomState.expand()
                    }
                },
                close = {
                    coroutineScope.launch {
                        roomNameState.collapse()
                    }
                }
            )
        }
        if (sceneNameState.visible) {
            BottomSheetLayout(state = sceneNameState) {
                SceneNameSheet(
                    next = {
                        coroutineScope.launch {
                            sceneNameState.collapse()
                            addDeviceState.expand()
                        }
                    },
                    close = {
                        coroutineScope.launch {
                            sceneNameState.collapse()
                            addSceneState.expand()
                        }
                    }
                )
            }
        }
        if (addDeviceState.visible) {
            BottomSheetLayout(state = addDeviceState) {
                AddDeviceSheet(
                    next = {
                        coroutineScope.launch {
                            addDeviceState.collapse()
                            sceneAddedState.expand()
                        }
                    },
                    close = {
                        Log.d("TTT", sceneCreated.toString())
                        coroutineScope.launch {
                            addDeviceState.collapse()
                            if (sceneCreated) {
                                sceneNameState.expand()
                            } else {
                                addSceneState.expand()
                            }
                        }
                    }
                )
            }
        }
        if (sceneAddedState.visible) {
            BottomSheetLayout(state = sceneAddedState) {
                SceneAddedSheet(
                    done = {
                        coroutineScope.launch {
                            sceneAddedState.collapse()
                        }
                    },
                )
            }
        }
        if (addRoomState.visible) {
            BottomSheetLayout(state = addRoomState) {
                AddRoomSheet(
                    next = {
                        coroutineScope.launch {
                            roomNameState.collapse()
                            roomDeviceState.expand()
                        }
                    },
                    close = {
                        coroutineScope.launch {
                            addRoomState.collapse()
                            roomNameState.expand()
                        }
                    }
                )
            }
        }
        if (roomDeviceState.visible) {
            BottomSheetLayout(state = roomDeviceState) {
                RoomDeviceSheet(
                    next = {
                        coroutineScope.launch {
                            roomDeviceState.collapse()
                            roomAddedState.expand()
                        }
                    },
                    close = {
                        coroutineScope.launch {
                            roomDeviceState.collapse()
                            roomNameState.expand()
                        }
                    }
                )
            }
        }
        if (roomAddedState.visible) {
            BottomSheetLayout(state = roomAddedState) {
                RoomAddedSheet(
                    done = {
                        coroutineScope.launch {
                            roomAddedState.collapse()
                        }
                    }
                )
            }
        }
    }
}

fun Modifier.iosBottomSheetTransitions(
    state: BottomSheetState,
    statusBarInsets: WindowInsets,
): Modifier = graphicsLayer {
    val progress = (state.dragProgress - 0.5f) / 0.5f
    if (progress <= 0f) {
        return@graphicsLayer
    }

    val scale = 1f - 0.1f * progress
    scaleX = scale
    scaleY = scale

    val statusBarHeight = statusBarInsets.getTop(this)
    val scaledTopSpacing = size.height * 0.1f / 2f
    translationY = progress * (statusBarHeight +
            16.dp.toPx() - scaledTopSpacing)

    clip = true
    shape = RoundedCornerShape((progress * 16).dp)
}

@Composable
fun BottomBar(navController: NavHostController) {
    val screens = listOf(
        BottomBarScreen.Dashboard,
        BottomBarScreen.Rooms,
        BottomBarScreen.Profile,
    )

    val navStackBackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navStackBackEntry?.destination

    Box {
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .background(Color.White)
                .fillMaxWidth()
                .height(32.dp)
        )
        Card(
            border = BorderStroke(8.dp, Color.White),
            shape = RoundedCornerShape(12.dp),
            elevation = 0.dp,
            modifier = Modifier
                .offset(y = (-6).dp)
                .height(56.dp)
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp)
        ) {

        }
        Row(
            modifier = Modifier
                .padding(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 16.dp)
                .background(
                    color = maybeBlack,
                    shape = RoundedCornerShape(16.dp)
                )
                .height(56.dp)
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            screens.forEach { screen ->
                AddItem(
                    screen = screen,
                    currentDestination = currentDestination,
                    navController = navController
                )
            }
        }
    }
}

@Composable
fun AddItem(
    screen: BottomBarScreen,
    currentDestination: NavDestination?,
    navController: NavHostController
) {
    val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true

    val background =
        if (selected) naturalWhite else Color.Transparent

    val contentColor = Color.White

    Box(
        modifier = Modifier
            .height(40.dp)
            .background(
                color = background,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(onClick = {
                navController.navigate(screen.route) {
                    popUpTo(navController.graph.findStartDestination().id)
                    launchSingleTop = true
                }
            })
    ) {
        Row(
            modifier = Modifier
                .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                painter = painterResource(id = if (selected) screen.iconFocused else screen.icon),
                contentDescription = "icon",
                tint = contentColor
            )
            AnimatedVisibility(visible = selected) {
                Text(
                    text = screen.title,
                    color = contentColor
                )
            }
        }
    }
}

@Composable
@Preview
fun BottomNavPreview() {
    BottomNav(
        navigateToDevice = {},
        navigateToRoom = {},
        navigateToNotification = {},
        navigateToEditProfile = {})
}

















