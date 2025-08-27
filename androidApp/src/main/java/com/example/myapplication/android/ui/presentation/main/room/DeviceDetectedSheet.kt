package com.example.myapplication.android.ui.presentation.main.room

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.R
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen
import com.example.myapplication.android.ui.theme.white70

@Composable
fun DeviceDetectedSheet(
    close: () -> Unit,
    add: () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            modifier = Modifier
                .size(20.dp)
                .background(maybeBlack, shape = CircleShape)
                .padding(2.dp)
                .align(Alignment.End)
                .clickable {
                    close()
                },
            imageVector = Icons.Outlined.Close,
            tint = Color.White,
            contentDescription = null,
        )
        Text(
            "Light",
            style = MaterialTheme.typography.h4.copy(fontSize = 24.sp)
        )
        Image(
            modifier = Modifier
                .padding(vertical = 56.dp)
                .size(110.dp)
                .background(white70, shape = CircleShape)
                .padding(20.dp),
            painter = painterResource(id = R.drawable.light),
            contentDescription = null,
        )
        Button(
            onClick = add, shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = onlyGreen
            )
        ) {
            Text(
                text = "ADD DEVICE",
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                color = maybeBlack,
            )
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun DeviceDetectedSheetPreview() {
    DeviceDetectedSheet(close = {

    }, add = {

    })
}