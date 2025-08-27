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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowRight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition
import com.google.accompanist.flowlayout.FlowMainAxisAlignment
import com.google.accompanist.flowlayout.FlowRow
import com.google.accompanist.flowlayout.SizeMode

@Composable
fun ActiveDevicesScreen() {
    val dataList = remember {
        listOf(
            Device(
                title = "Air Conditions",
                subtitle = "Living Room",
                image = R.drawable.air,
                isActive = true
            ),
            Device(title = "Light 1", subtitle = "Living room", image = R.drawable.light),
            Device(title = "Fan", subtitle = "Living room", image = R.drawable.wind),
        ).toMutableStateList()
    }
    val itemWidth = (LocalConfiguration.current.screenWidthDp - 40) / 3

    Scaffold(
        timeText = {
            TimeText(
                timeTextStyle = MaterialTheme.typography.title1
            )
        },
        vignette = {
            Vignette(vignettePosition = VignettePosition.TopAndBottom)
        },
    ) {

        Column(
            Modifier
                .fillMaxSize()
                .padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Active Devices", style = MaterialTheme.typography.title1.copy(fontSize = 16.sp))
            Text("3 devices", style = MaterialTheme.typography.title3)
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
                    DeviceItem(
                        title = item.title,
                        subtitle = item.subtitle,
                        image = item.image,
                        width = itemWidth
                    )
                }
            }
        }
    }
}


@Composable
fun DeviceItem(
    title: String,
    subtitle: String,
    width: Int,
    @DrawableRes image: Int,
) {
    Column(
        modifier = Modifier.width(width.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier.size(width.dp)
                .background(onlyGreen, shape = CircleShape)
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
        Text(
            subtitle,
            style = MaterialTheme.typography.title1.copy(
                fontSize = 8.sp,
                color = Color.White.copy(0.6f)
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}