package com.example.myapplication.android.ui.presentation.main.rooms

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.myapplication.android.R
import com.example.myapplication.android.ui.data.model.Room
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.white70

@Composable
fun RoomsScreen(
    roomClicked: (Room) -> Unit,
    showAddRoom: () -> Unit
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
    val imageHeight = (LocalConfiguration.current.screenWidthDp.dp - 32.dp) / 2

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
                        showAddRoom()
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
    ) { it ->
        Modifier.padding(it)
        LazyColumn(
            state = rememberLazyListState(),
            contentPadding = PaddingValues(start = 16.dp, top = 24.dp, end = 16.dp, bottom = 86.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier
                .padding()
                .fillMaxSize()
                .nestedScroll(object : NestedScrollConnection {})
        ) {
            items(dataList) {
                RoomItem(
                    onClick = {
                        roomClicked(it)
                    },
                    title = it.title,
                    image = it.image,
                    subtitle = it.subtitle,
                    modifier = Modifier.fillMaxWidth().height(imageHeight)
                )
            }
        }
    }
}

@Composable
fun RoomItem(
    title: String,
    subtitle: String,
    image: String,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(white70)
            .clickable {
                onClick()
            },
    ) {
        Box {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(image)
                    .crossfade(true)
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = modifier
            )
            Column(
                modifier = modifier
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
                    title,
                    style = MaterialTheme.typography.h2.copy(color = Color.White, fontSize = 14.sp)
                )
                Text(
                    subtitle,
                    style = MaterialTheme.typography.h3.copy(color = Color.White, fontSize = 12.sp)
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DeviceIcon(R.drawable.tv)
            DeviceIcon(R.drawable.air)
            DeviceIcon(R.drawable.purifier)
            DeviceIcon(R.drawable.light)
        }
    }
}

@Composable
fun DeviceIcon(
    @DrawableRes image: Int
) {
    Image(
        modifier = Modifier
            .size(32.dp)
            .background(Color.White, shape = CircleShape)
            .padding(6.dp),
        painter = painterResource(id = image),
        contentDescription = null,
    )
}
