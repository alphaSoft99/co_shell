package com.example.myapplication.android.ui.presentation.main.dashboard.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.example.myapplication.android.R
import com.example.myapplication.android.ui.components.DeviceItem
import com.example.myapplication.android.ui.data.model.Device
import com.google.accompanist.flowlayout.FlowMainAxisAlignment
import com.google.accompanist.flowlayout.FlowRow
import com.google.accompanist.flowlayout.SizeMode

@Composable
fun DeviceList(
    onClick: (Device) -> Unit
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

    FlowRow(
        mainAxisSize = SizeMode.Expand,
        mainAxisAlignment = FlowMainAxisAlignment.SpaceBetween,
        modifier = Modifier.padding(start = 16.dp, bottom = 86.dp, end = 16.dp),
        crossAxisSpacing = 16.dp,
        mainAxisSpacing = 8.dp,
    ) {
        dataList.forEach {
            DeviceItem(
                subtitle = it.subtitle,
                isActive = it.isActive,
                image = it.image,
                title = it.title,
                modifier = Modifier.width(itemWidth),
                onToggle = { value ->
                    dataList[dataList.indexOf(it)] = it.copy(isActive = value)
                },
                clickAble = true,
                onClick = {
                    onClick(it)
                }
            )
        }
    }
}
