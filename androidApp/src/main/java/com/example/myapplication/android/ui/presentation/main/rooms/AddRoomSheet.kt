package com.example.myapplication.android.ui.presentation.main.rooms

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.myapplication.android.ui.data.model.Room
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen
import com.example.myapplication.android.ui.theme.white70
import com.google.accompanist.flowlayout.FlowMainAxisAlignment
import com.google.accompanist.flowlayout.FlowRow
import com.google.accompanist.flowlayout.SizeMode

@Composable
fun AddRoomSheet(
    next: () -> Unit,
    close: () -> Unit,
) {
    val dataList = remember {
        listOf(
            Room(
                title = "Living Room",
                subtitle = "3/3 is on",
                image = "https://img.freepik.com/free-photo/sofa-living-room-with-copy-space_43614-869.jpg?w=2000",
            ),
            Room(
                title = "Dining Room",
                subtitle = "3/4 is on",
                image = "https://assets.architecturaldigest.in/photos/63fdd15ca3b6ca40fb58057b/16:9/w_1615,h_908,c_limit/Feng%20Shui-%204%20ways%20to%20decorate%20your%20dining%20room%20to%20attract%20abundance.jpg"
            ),
            Room(
                title = "Bed Room",
                subtitle = "2/4 is on",
                image = "https://images.unsplash.com/photo-1540518614846-7eded433c457?ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8YmVkcm9vbXxlbnwwfHwwfHx8MA%3D%3D&w=1000&q=80"
            ),
        ).toMutableStateList()
    }
    val itemWidth = (LocalConfiguration.current.screenWidthDp.dp - 48.dp) / 2

    Column(
        modifier = Modifier
            .background(Color.White)
            .padding(vertical = 16.dp)
    ) {
        Text(
            "Add devices to\n”Good Night \uD83D\uDE34”",
            style = MaterialTheme.typography.h4.copy(fontSize = 24.sp),
            modifier = Modifier
                .align(CenterHorizontally)
                .padding(bottom = 16.dp)
        )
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
            dataList.forEach { device ->
                AddedRoomItem(
                    image = device.image,
                    isActive = device.isActive,
                    modifier = Modifier.width(itemWidth),
                    onClick = {
                        dataList[dataList.indexOf(device)] = device.copy(isActive = !device.isActive)
                    },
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
fun AddedRoomItem(
    image: String,
    isActive: Boolean,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(white70)
            .clickable {
                onClick()
            },
    ) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(image)
                .crossfade(true)
                .build(),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
        if (isActive) {
            Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .padding(10.dp)
                    .size(20.dp)
                    .align(Alignment.BottomEnd)
            )
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun AddRoomSheetPreview() {
    AddRoomSheet(next = {}, close = {})
}