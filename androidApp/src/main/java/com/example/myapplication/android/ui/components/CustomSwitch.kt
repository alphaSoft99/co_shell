package com.example.myapplication.android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.HorizontalRule
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen


@Composable
fun CheckCircle(
    isActive: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        shape = CircleShape, modifier = modifier.size(14.dp), elevation = 0.dp
    ) {
        Box(modifier = Modifier.background(Color.White)) {
            Icon(
                imageVector = if (isActive) Icons.Filled.HorizontalRule else Icons.Filled.Circle,
                contentDescription = "circle",
                tint = if (isActive) onlyGreen else maybeBlack,
                modifier = Modifier
                    .padding(all = 3.dp)
                    .rotate(if (isActive) 90f else 0f)
            )
        }
    }
}

@Composable
fun CustomToggleButton(
    selected: Boolean,
    modifier: Modifier = Modifier,
    onUpdate: (Boolean) -> Unit
) {

    Card(
        modifier = modifier
            .width(32.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable {
                onUpdate(!selected)
            }, shape = RoundedCornerShape(16.dp), elevation = 0.dp
    ) {
        Box(
            modifier = Modifier.background(
                if (selected) onlyGreen else maybeBlack
            ), contentAlignment = if (selected) Alignment.TopEnd else Alignment.TopStart
        ) {
            CheckCircle(isActive = selected, modifier = Modifier.padding(1.dp))
        }
    }

}