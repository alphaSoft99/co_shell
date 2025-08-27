package com.example.myapplication.android.ui.presentation.main.dashboard.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.KeyboardArrowRight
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
import com.example.myapplication.android.ui.components.CustomToggleButton
import com.example.myapplication.android.ui.data.model.Scene
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.white70

@Composable
fun SceneList(
    fromSheet: Boolean,
    next: () -> Unit,
) {
    val dataList = remember {
        listOf(
            Scene(title = "Morning Scene", image = R.drawable.sun, isActive = true),
            Scene(title = "Night Scene", image = R.drawable.moon, isActive = true),
        ).toMutableStateList()
    }

    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(space = 16.dp),
    ) {
        dataList.forEach {
            SceneItem(
                isActive = it.isActive,
                title = it.title,
                image = it.image,
                onToggle = { value ->
                    dataList[dataList.indexOf(it)] = it.copy(isActive = value)
                },
                fromSheet = fromSheet,
                next = next,
            )
        }
    }
}

@Composable
fun SceneItem(
    onToggle: (Boolean) -> Unit,
    title: String,
    @DrawableRes image: Int,
    isActive: Boolean,
    fromSheet: Boolean,
    next: () -> Unit,
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(enabled = fromSheet, onClick = next)
            .background(white70)
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .fillMaxWidth()
            .height(64.dp),
        horizontalArrangement = Arrangement.spacedBy(space = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier
                .size(40.dp)
                .background(Color.White, shape = CircleShape)
                .padding(8.dp),
            painter = painterResource(id = image),
            contentDescription = title,
        )
        Text(
            title,
            style = MaterialTheme.typography.h2.copy(fontSize = 16.sp)
        )
        Spacer(modifier = Modifier.weight(1.0f)) // fill height with spacer
        if (fromSheet) {
            Icon(
                imageVector = Icons.Filled.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = maybeBlack
            )
        }
        else {
            CustomToggleButton(selected = isActive) {
                onToggle(it)
            }
        }
    }
}