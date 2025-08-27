package com.example.myapplication.android.ui.presentation.main.devive

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.R
import com.example.myapplication.android.ui.components.BackIcon
import com.example.myapplication.android.ui.components.DeviceItem
import com.example.myapplication.android.ui.data.model.Device
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen
import com.example.myapplication.android.ui.theme.white
import com.example.myapplication.android.ui.theme.white70
import com.google.accompanist.flowlayout.FlowMainAxisAlignment
import com.google.accompanist.flowlayout.FlowRow
import com.google.accompanist.flowlayout.SizeMode

@Composable
fun DeviceScreen(
    navigateBack: () -> Unit,
    device: Device,
) {
    val dataList = remember {
        listOf(
            Device(
                title = "Mute",
                subtitle = "",
                image = R.drawable.mute,
                isActive = true
            ),
            Device(title = "Cast", subtitle = "", image = R.drawable.tv),
        ).toMutableStateList()
    }
    var isActive by remember { mutableStateOf(device.isActive) }
    val itemWidth = (LocalConfiguration.current.screenWidthDp.dp - 48.dp) / 2

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentColor = MaterialTheme.colors.background,
        topBar = {
            TopAppBar(
                title = {
                    Text("Living Room", style = MaterialTheme.typography.h2, color = maybeBlack)
                },
                navigationIcon = {
                    BackIcon(
                        navigateBack = navigateBack
                    )
                },
                backgroundColor = Color.White,
                elevation = 0.dp
            )
        }
    ) {
        Modifier.padding(it)
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            DeviceItem(
                onToggle = { value ->
                    isActive = value
                },
                title = device.title,
                subtitle = device.subtitle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp, horizontal = 16.dp),
                image = device.image,
                isActive = isActive,
                onClick = {

                }
            )
            Spacer(modifier = Modifier.weight(1.0f))
            Text(
                "24°",
                style = MaterialTheme.typography.h5
            )
            Text(
                "Celsius",
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 32.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .height(64.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                        .background(onlyGreen)
                        .padding(start = 24.dp, end = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        "24°",
                        style = MaterialTheme.typography.h2.copy(fontSize = 24.sp)
                    )
                    Divider(
                        color = white,
                        thickness = 2.dp,
                        modifier = Modifier
                            .fillMaxHeight()  //fill the max height
                            .width(2.dp)
                            .padding(vertical = 15.dp),
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                        .background(white70)
                )
            }
            FlowRow(
                mainAxisSize = SizeMode.Expand,
                mainAxisAlignment = FlowMainAxisAlignment.SpaceBetween,
                modifier = Modifier.padding(start = 16.dp, bottom = 86.dp, end = 16.dp, top = 32.dp),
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
            Spacer(modifier = Modifier.weight(1.0f))
        }
    }
}