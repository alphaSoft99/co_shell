package alpha.soft.coshell.myapplication.presentation

import alpha.soft.coshell.myapplication.R
import alpha.soft.coshell.myapplication.model.Device
import alpha.soft.coshell.myapplication.theme.gray30
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.PositionIndicator
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition

@Composable
fun RoomsScreen(
    navController: NavHostController
) {
    val listState = rememberLazyListState()
    val dataList = remember {
        listOf(
            Device(
                title = "Living Room",
                subtitle = "9 devices",
                image = R.drawable.light,
                isActive = true
            ),
            Device(title = "MasterBed", subtitle = "4 rooms", image = R.drawable.room),
            Device(title = "Bedroom 1", subtitle = "4 scenes", image = R.drawable.scene),
        ).toMutableStateList()
    }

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
        Column(Modifier.fillMaxSize().padding(top = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Rooms", style = MaterialTheme.typography.title1.copy(fontSize = 16.sp))
            LazyColumn(state = listState,
                contentPadding = PaddingValues(all = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                itemsIndexed(items = dataList) { _, item ->
                    RoomItem(
                        onClick = {
                            navController.navigate("RoomDetail")
                        },
                        title = item.title,
                        subtitle = item.subtitle,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}


@Composable
fun RoomItem(
    onClick: () -> Unit,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier
            .clip(RoundedCornerShape(12.dp))
            .background(gray30)
            .clickable {
                onClick()
            }
            .padding(all = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(space = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                title,
                style = MaterialTheme.typography.title1,
            )
            Text(
                subtitle,
                style = MaterialTheme.typography.title3
            )
        }
        Icon(
            imageVector = Icons.Outlined.KeyboardArrowRight,
            tint = Color.White,
            contentDescription = null,
        )
    }
}