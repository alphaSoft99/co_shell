package com.example.myapplication.android.ui.presentation.main.profile.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.white70

@Composable
fun ProfileItem(
    onClick: () -> Unit,
    title: String,
    icon: Int,
) {
    Button(
        onClick = {
            onClick()
        }, shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp)
            .height(64.dp),
        elevation = null,
        colors = ButtonDefaults.buttonColors(
            backgroundColor = white70
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                modifier = Modifier.padding(end = 16.dp),
                painter = painterResource(id = icon),
                contentDescription = "logout",
                colorFilter = ColorFilter.tint(color = maybeBlack)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.h2.copy(fontSize = 16.sp),
                color = maybeBlack,
            )
            Spacer(modifier = Modifier.weight(1f))
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                tint = maybeBlack,
                contentDescription = "Edit",
            )
        }
    }
}