
package com.example.myapplication.android.ui.presentation.main.dashboard

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import com.example.myapplication.android.ui.data.model.Device
import com.example.myapplication.android.ui.presentation.main.dashboard.components.ActiveList
import com.example.myapplication.android.ui.presentation.main.dashboard.components.DeviceList
import com.example.myapplication.android.ui.presentation.main.dashboard.components.SceneList
import com.example.myapplication.android.ui.theme.maybeBlack

@Composable
fun DashboardScreen(
    deviceClicked: (Device) -> Unit,
    showAddDevice: () -> Unit
) {
    Scaffold(
        backgroundColor = Color.White,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "My Home",
                        style = MaterialTheme.typography.h2,
                        color = maybeBlack
                    )
                },
                actions = {
                    IconButton(onClick = {
                        showAddDevice()
                    }) {
                        Icon(
                            imageVector = Icons.Filled.AddCircle,
                            contentDescription = "Add Scenes",
                            modifier = Modifier.size(32.dp),
                            tint = maybeBlack
                        )
                    }
                },
                navigationIcon = null,
                backgroundColor = Color.White,
                elevation = 0.dp
            )
        },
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
                ActiveList()
                Text(
                    "Scenes",
                    style = MaterialTheme.typography.h2,
                    modifier = Modifier.padding(top = 24.dp, bottom = 16.dp, start = 16.dp)
                )
                SceneList(
                    fromSheet = false,
                    next = {}
                )
                Text(
                    "Frequently Used",
                    style = MaterialTheme.typography.h2,
                    modifier = Modifier.padding(top = 24.dp, bottom = 16.dp, start = 16.dp)
                )
            }
            item {
                DeviceList(onClick = { device ->
                    deviceClicked(device)
                })
            }
        }
    }
}
