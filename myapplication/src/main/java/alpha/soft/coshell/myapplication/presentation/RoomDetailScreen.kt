package alpha.soft.coshell.myapplication.presentation

import alpha.soft.coshell.myapplication.R
import alpha.soft.coshell.myapplication.model.Device
import alpha.soft.coshell.myapplication.theme.gray30
import alpha.soft.coshell.myapplication.theme.maybeBlack
import alpha.soft.coshell.myapplication.theme.onlyGreen
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.PositionIndicator
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition
import com.google.accompanist.flowlayout.FlowMainAxisAlignment
import com.google.accompanist.flowlayout.FlowRow
import com.google.accompanist.flowlayout.SizeMode

@Composable
fun RoomDetailScreen(
    navController: NavHostController
) {
    val listState = rememberLazyListState()
    val dataList = remember {
        listOf(
            Device(title = "Smart TV", subtitle = "Living Room", image = R.drawable.tv),
            Device(title = "Air Conditions", subtitle = "Living Room", image = R.drawable.air, isActive = true),
            Device(title = "Air Purifier", subtitle = "Living room", image = R.drawable.purifier),
            Device(title = "Light 1", subtitle = "Living room", image = R.drawable.light, isActive = true),
            Device(title = "Fan", subtitle = "Living room", image = R.drawable.wind, isActive = true),
            Device(title = "Light 2", subtitle = "Living room", image = R.drawable.light),
            Device(title = "Light 3", subtitle = "Living room", image = R.drawable.light),
            Device(title = "Light 4", subtitle = "Living room", image = R.drawable.light),
            Device(title = "Light 5", subtitle = "Living room", image = R.drawable.light),
        ).toMutableStateList()
    }
    val itemWidth = (LocalConfiguration.current.screenWidthDp - 40) / 3

    Scaffold(
        timeText = {
            TimeText(
                timeTextStyle = MaterialTheme.typography.title1
            )
        },
        positionIndicator = {
            PositionIndicator(
                lazyListState = listState
            )
        },
        vignette = {
            Vignette(vignettePosition = VignettePosition.TopAndBottom)
        },
    ) {

        LazyColumn(
            Modifier
                .fillMaxSize()
                .padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            state = listState,
        ) {
            item {
                Text("Active Devices", style = MaterialTheme.typography.title1.copy(fontSize = 16.sp))
                Text("3 devices", style = MaterialTheme.typography.title3)
            }
            item {
                FlowRow(
                    mainAxisSize = SizeMode.Expand,
                    mainAxisAlignment = FlowMainAxisAlignment.SpaceBetween,
                    modifier = Modifier.padding(
                        start = 8.dp,
                        bottom = 8.dp,
                        end = 8.dp,
                        top = 12.dp
                    ),
                    crossAxisSpacing = 12.dp,
                    mainAxisSpacing = 12.dp,
                ) {
                    dataList.forEach { item ->
                        DeviceListItem(
                            title = item.title,
                            image = item.image,
                            width = itemWidth,
                            isActive = item.isActive,
                            onClick = {
                                navController.navigate(if (item.title == "Smart TV") "TV" else "Device")
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DeviceListItem(
    title: String,
    isActive: Boolean,
    onClick: () -> Unit,
    width: Int,
    @DrawableRes image: Int,
) {
    Column(
        modifier = Modifier.width(width.dp)
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier.size(width.dp)
                .background(if (isActive) onlyGreen else gray30, shape = CircleShape)
                .padding(10.dp),
            painter = painterResource(id = image),
            colorFilter = ColorFilter.tint(maybeBlack),
            contentDescription = null,
        )
        Text(
            title,
            style = MaterialTheme.typography.title1.copy(fontSize = 8.sp),
            modifier = Modifier.padding(top = 4.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}