package com.example.myapplication.android.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.RadioButton
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.ui.theme.white70

@Composable
fun DeviceItem(
    onToggle: (Boolean) -> Unit,
    onClick: () -> Unit,
    title: String,
    subtitle: String,
    modifier: Modifier,
    @DrawableRes image: Int,
    isActive: Boolean,
    isRadioButton: Boolean = false,
    clickAble: Boolean = false,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(white70)
            .clickable(enabled = clickAble) {
                onClick()
            }
            .padding(horizontal = 16.dp, vertical = if (isRadioButton) 8.dp else 16.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color.White, shape = CircleShape)
                    .padding(6.dp),
                painter = painterResource(id = image),
                contentDescription = title,
            )
            if (isRadioButton) {
                RadioButton(
                    selected = isActive,
                    onClick = {
                        onToggle(!isActive)
                    }
                )
            } else {
                CustomToggleButton(selected = isActive) {
                    onToggle(it)
                }
            }
        }
        Text(
            title,
            style = MaterialTheme.typography.h2.copy(fontSize = 16.sp),
            modifier = Modifier.padding(top = 16.dp)
        )
        if (subtitle.isNotEmpty()) {
            Text(
                subtitle,
                style = MaterialTheme.typography.h2.copy(fontSize = 12.sp)
            )
        }
    }
}