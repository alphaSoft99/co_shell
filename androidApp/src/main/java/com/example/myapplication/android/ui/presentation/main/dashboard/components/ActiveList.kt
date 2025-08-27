package com.example.myapplication.android.ui.presentation.main.dashboard.components


import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.R
import com.example.myapplication.android.ui.data.model.Device
import com.example.myapplication.android.ui.theme.onlyGreen
import com.example.myapplication.android.ui.theme.white70

@Composable
fun ActiveList() {
    val dataList = remember {
        listOf(
            Device(
                title = "Smart TV",
                subtitle = "2 Active",
                image = R.drawable.tv,
                isActive = true
            ),
            Device(title = "Lights", subtitle = "2 Active", image = R.drawable.light),
            Device(title = "Air Purifier", subtitle = "1 Active", image = R.drawable.air),
        ).toMutableStateList()
    }

    LazyRow(
        verticalAlignment = Alignment.CenterVertically,
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(space = 8.dp),
    ) {
        items(dataList) {
            ActiveItem(
                onClick = {
                    dataList[dataList.indexOf(it)] = it.copy(isActive = !it.isActive)
                },
                title = it.title,
                subtitle = it.subtitle,
                image = it.image,
                isActive = it.isActive
            )
        }
    }
}

@Composable
fun ActiveItem(
    onClick: () -> Unit,
    title: String,
    subtitle: String,
    @DrawableRes image: Int,
    isActive: Boolean,
) {
    Row(
        Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (isActive) onlyGreen else white70)
            .clickable {
                onClick()
            }
            .padding(horizontal = 12.dp, vertical = 8.dp),
        Arrangement.spacedBy(space = 8.dp),
    ) {
        Image(
            modifier = Modifier
                .size(24.dp)
                .background(Color.White, shape = CircleShape)
                .padding(4.dp),
            painter = painterResource(id = image),
            contentDescription = "logo",
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                title,
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp)
            )
            Text(
                subtitle,
                style = MaterialTheme.typography.h3.copy(fontSize = 11.sp)
            )
        }
    }
}