@file:OptIn(ExperimentalMaterialApi::class)

package com.example.myapplication.android.ui.presentation.main.room

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.ModalBottomSheetLayout
import androidx.compose.material.ModalBottomSheetValue
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.myapplication.android.R
import com.example.myapplication.android.ui.components.BackIcon
import com.example.myapplication.android.ui.components.DeviceItem
import com.example.myapplication.android.ui.data.model.Device
import com.example.myapplication.android.ui.data.model.Room
import com.example.myapplication.android.ui.theme.maybeBlack
import com.google.accompanist.flowlayout.FlowMainAxisAlignment
import com.google.accompanist.flowlayout.FlowRow
import com.google.accompanist.flowlayout.SizeMode
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun RoomScreen(
    navigateBack: () -> Unit,
    room: Room,
) {
    val dataList = remember {
        listOf(
            Device(
                title = "Smart TV",
                subtitle = "1 Active",
                image = R.drawable.tv,
                isActive = true
            ),
            Device(title = "Air Conditioner", subtitle = "2 Device", image = R.drawable.air),
            Device(title = "Air Purifier", subtitle = "4 Device", image = R.drawable.purifier),
            Device(title = "Smart Light", subtitle = "1 Device", image = R.drawable.light),
            Device(title = "Fans", subtitle = "2 Device", image = R.drawable.wind),
        ).toMutableStateList()
    }
    val itemWidth = (LocalConfiguration.current.screenWidthDp.dp - 48.dp) / 2
    val imageHeight = (LocalConfiguration.current.screenWidthDp.dp - 32.dp) / 2
    val animatedFloat = remember { Animatable(0f) }
    val sheetState = rememberModalBottomSheetState(
        initialValue = ModalBottomSheetValue.Hidden,
        confirmValueChange = { it != ModalBottomSheetValue.HalfExpanded },
        skipHalfExpanded = true,
    )
    val coroutineScope = rememberCoroutineScope()

    val content: @Composable (() -> Unit) = {
        Text(text = "")
    }
    var customSheetContent by remember { mutableStateOf(content) }

    BackHandler(sheetState.isVisible) {
        coroutineScope.launch { sheetState.hide() }
    }

    ModalBottomSheetLayout(
        sheetState = sheetState,
        sheetContent = {
            customSheetContent()
        },
        modifier = Modifier.fillMaxSize(),
        sheetShape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        sheetBackgroundColor = Color.White,
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentColor = MaterialTheme.colors.background,
            topBar = {
                TopAppBar(
                    title = {
                        Text(room.title, style = MaterialTheme.typography.h2, color = maybeBlack)
                    },
                    navigationIcon = {
                        BackIcon(
                            navigateBack = navigateBack
                        )
                    },
                    backgroundColor = Color.White,
                    elevation = 0.dp,
                    actions = {
                        IconButton(onClick = {
                            customSheetContent = {
                                ScannerDeviceSheet(close = {
                                    coroutineScope.launch { sheetState.hide() }
                                }) {
                                    coroutineScope.launch {
                                        sheetState.hide()
                                    }
                                    customSheetContent = {
                                        DeviceDetectedSheet(close = {
                                            coroutineScope.launch { sheetState.hide() }
                                        }) {
                                            coroutineScope.launch {
                                                sheetState.hide()
                                            }
                                            customSheetContent = {
                                                SelectLocationSheet(close = {
                                                    coroutineScope.launch { sheetState.hide() }
                                                }) {
                                                    coroutineScope.launch {
                                                        sheetState.hide()
                                                    }
                                                    customSheetContent = {
                                                        DeviceNameSheet(close = {
                                                            coroutineScope.launch { sheetState.hide() }
                                                        }) {
                                                            coroutineScope.launch {
                                                                sheetState.hide()
                                                            }
                                                            customSheetContent = {
                                                                DeviceAddedSheet(close = {
                                                                    coroutineScope.launch { sheetState.hide() }
                                                                }, done = {
                                                                    coroutineScope.launch {
                                                                        sheetState.hide()
                                                                    }
                                                                }) {
                                                                    coroutineScope.launch {
                                                                        sheetState.hide()
                                                                    }
                                                                }
                                                                LaunchedEffect(animatedFloat) {
                                                                    delay(300) // to avoid repeated delays
                                                                    coroutineScope.launch {
                                                                        sheetState.show()
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        LaunchedEffect(animatedFloat) {
                                                            delay(300) // to avoid repeated delays
                                                            coroutineScope.launch {
                                                                sheetState.show()
                                                            }
                                                        }
                                                    }
                                                }
                                                LaunchedEffect(animatedFloat) {
                                                    delay(300) // to avoid repeated delays
                                                    coroutineScope.launch {
                                                        sheetState.show()
                                                    }
                                                }
                                            }
                                        }
                                        LaunchedEffect(animatedFloat) {
                                            delay(300) // to avoid repeated delays
                                            coroutineScope.launch {
                                                sheetState.show()
                                            }
                                        }
                                    }
                                }
                            }
                            coroutineScope.launch {
                                if (sheetState.isVisible) sheetState.hide()
                                else sheetState.show()
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Filled.AddCircle,
                                contentDescription = "Add Scenes",
                                modifier = Modifier.size(32.dp),
                                tint = maybeBlack
                            )
                        }
                    },
                )
            }
        ) {
            Modifier.padding(it)
            LazyColumn(
                state = rememberLazyListState(),
                modifier = Modifier
                    .padding()
                    .fillMaxSize()
                    .nestedScroll(object : NestedScrollConnection {})
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .padding(top = 24.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                    ) {
                        AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(room.image)
                                .crossfade(true)
                                .build(),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(imageHeight)
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(imageHeight)
                                .background(
                                    brush = Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Black,
                                            Color.Transparent,
                                        ),
                                    ),
                                    alpha = 0.4f,
                                )
                                .padding(top = 20.dp, start = 24.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                room.title,
                                style = MaterialTheme.typography.h2.copy(
                                    color = Color.White,
                                    fontSize = 14.sp
                                )
                            )
                            Text(
                                room.subtitle,
                                style = MaterialTheme.typography.h3.copy(
                                    color = Color.White,
                                    fontSize = 12.sp
                                )
                            )
                        }
                    }
                    Text(
                        "Devices",
                        style = MaterialTheme.typography.h2,
                        modifier = Modifier.padding(top = 24.dp, start = 16.dp)
                    )
                }
                item {
                    FlowRow(
                        mainAxisSize = SizeMode.Expand,
                        mainAxisAlignment = FlowMainAxisAlignment.SpaceBetween,
                        modifier = Modifier.padding(
                            start = 16.dp,
                            bottom = 86.dp,
                            end = 16.dp,
                            top = 16.dp
                        ),
                        crossAxisSpacing = 16.dp,
                        mainAxisSpacing = 8.dp,
                    ) {
                        dataList.forEach { device ->
                            DeviceItem(
                                subtitle = device.subtitle,
                                isActive = device.isActive,
                                image = device.image,
                                title = device.title,
                                modifier = Modifier.width(itemWidth),
                                onToggle = { value ->
                                    dataList[dataList.indexOf(device)] = device.copy(isActive = value)
                                },
                                onClick = {

                                }
                            )
                        }
                    }
                }
            }
        }
    }
}