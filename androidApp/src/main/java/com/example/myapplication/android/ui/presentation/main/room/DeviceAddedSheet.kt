package com.example.myapplication.android.ui.presentation.main.room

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
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen
import com.example.myapplication.android.ui.theme.white70

@Composable
fun DeviceAddedSheet(
    close: () -> Unit,
    done: () -> Unit,
    open: () -> Unit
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
        Icon(
            modifier = Modifier
                .size(80.dp)
                .background(white70, shape = CircleShape),
            imageVector = Icons.Outlined.CheckCircle,
            tint = onlyGreen,
            contentDescription = null,
        )
        Text(
            "Light Added to\n" + "“MasterBed”",
            style = MaterialTheme.typography.h4.copy(fontSize = 24.sp),
            modifier = Modifier
                .padding(vertical = 32.dp)
        )
        Button(
            onClick = done, shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = onlyGreen
            )
        ) {
            Text(
                text = "DONE",
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                color = maybeBlack,
            )
        }
        Button(
            onClick = open, shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
                .height(48.dp),
            elevation = ButtonDefaults.elevation(
                defaultElevation = 0.dp
            ),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color.White
            )
        ) {
            Text(
                text = "VIEW DEVICE",
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                color = onlyGreen,
            )
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun DeviceAddedSheetPreview() {
    DeviceAddedSheet(close = {

    }, done = {

    }, open = {

    })
}