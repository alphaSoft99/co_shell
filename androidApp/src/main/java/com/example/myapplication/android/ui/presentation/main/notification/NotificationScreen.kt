package com.example.myapplication.android.ui.presentation.main.notification

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.ui.components.BackIcon
import com.example.myapplication.android.ui.components.CustomToggleButton
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.white70

@Composable
fun NotificationScreen(
    navigateBack: () -> Unit,
) {
    var toggle by remember { mutableStateOf(true) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentColor = MaterialTheme.colors.background,
        topBar = {
            TopAppBar(
                title = {
                    Text("Notification", style = MaterialTheme.typography.h2, color = maybeBlack)
                },
                navigationIcon = {
                    BackIcon(
                        navigateBack = navigateBack
                    )
                },
                backgroundColor = Color.White,
                elevation = 0.dp
            )
        }
    ) {
        Modifier.padding(it)
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(vertical = 16.dp),
        ) {
            Text(
                "Push Notifications",
                style = MaterialTheme.typography.h4.copy(fontSize = 24.sp),
                color = maybeBlack
            )
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(white70)
                    .padding(all = 16.dp),
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(end = 16.dp).weight(1f)
                    ) {
                        Text(
                            "Push Notifications",
                            style = MaterialTheme.typography.h2.copy(fontSize = 16.sp),
                        )
                        Text(
                            "Allow app to send you push notifications on your lockscreen",
                            style = MaterialTheme.typography.h2.copy(fontSize = 12.sp, color = Color.Black),
                        )
                    }
                    CustomToggleButton(selected = toggle) {
                        toggle = it
                    }
                }
            }
        }
    }
}