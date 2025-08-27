package com.example.myapplication.android.ui.presentation.main.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.R
import com.example.myapplication.android.ui.components.DeviceItem
import com.example.myapplication.android.ui.components.LocationRoomItem
import com.example.myapplication.android.ui.data.model.Device
import com.example.myapplication.android.ui.data.model.LocationRoom
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen
import com.google.accompanist.flowlayout.FlowMainAxisAlignment
import com.google.accompanist.flowlayout.FlowRow
import com.google.accompanist.flowlayout.SizeMode

@Composable
fun AddDeviceSheet(
    next: () -> Unit,
    close: () -> Unit,
) {
    val dataList = remember {
        listOf(
            LocationRoom(title = "Living Room", isActive = true),
            LocationRoom(title = "Dining", isActive = false),
            LocationRoom(title = "Kitchen", isActive = false),
            LocationRoom(title = "MasterBed", isActive = false),
            LocationRoom(title = "Bedroom 1", isActive = false),
            LocationRoom(title = "Bedroom 2", isActive = false),
            LocationRoom(title = "Garage", isActive = false),
            LocationRoom(title = "Lounge", isActive = false),
            LocationRoom(title = "Bathroom", isActive = false),
        ).toMutableStateList()
    }
    val deviceList = remember {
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
    val deviceItemWidth = (LocalConfiguration.current.screenWidthDp.dp - 48.dp) / 2
    val itemWidth = (LocalConfiguration.current.screenWidthDp.dp - 64.dp) / 2

    Column(
        modifier = Modifier
            .background(Color.White)
            .padding(vertical = 16.dp)
    ) {
        Text(
            "Add devices to\n”Good Night \uD83D\uDE34”",
            style = MaterialTheme.typography.h4.copy(fontSize = 24.sp),
            modifier = Modifier.align(CenterHorizontally)
                .padding(bottom = 16.dp)
        )
        LazyRow(
            verticalAlignment = Alignment.CenterVertically,
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(space = 8.dp),
        ) {
            items(dataList) {
                LocationRoomItem(
                    title = it.title,
                    isActive = it.isActive,
                    onClick = {
                        dataList[dataList.indexOf(it)] = it.copy(isActive = !it.isActive)
                    },
                    modifier = Modifier.width(itemWidth),
                )
            }
        }
        FlowRow(
            mainAxisSize = SizeMode.Expand,
            mainAxisAlignment = FlowMainAxisAlignment.SpaceBetween,
            modifier = Modifier.padding(
                start = 16.dp,
                bottom = 32.dp,
                end = 16.dp,
                top = 16.dp
            ),
            crossAxisSpacing = 16.dp,
            mainAxisSpacing = 8.dp,
        ) {
            deviceList.forEach { device ->
                DeviceItem(
                    subtitle = "",
                    isActive = device.isActive,
                    image = device.image,
                    title = device.title,
                    modifier = Modifier.width(deviceItemWidth),
                    isRadioButton = true,
                    onToggle = { value ->
                        deviceList[deviceList.indexOf(device)] = device.copy(isActive = value)
                    },
                    onClick = {

                    }
                )
            }
        }
        Button(
            onClick = next, shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp, start = 16.dp, end = 16.dp)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = onlyGreen
            )
        ) {
            Text(
                text = "CONTINUE",
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                color = maybeBlack,
            )
        }
        Button(
            onClick = close, shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
                .height(48.dp),
            elevation = ButtonDefaults.elevation(
                defaultElevation = 0.dp
            ),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color.White
            )
        ) {
            Text(
                text = "BACK",
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                color = onlyGreen,
            )
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun AddDeviceSheetPreview() {
    AddDeviceSheet(next = {}, close = {})
}