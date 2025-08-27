package com.example.myapplication.android.ui.presentation.main.room

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.R
import com.example.myapplication.android.ui.theme.border
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.thatBlue

@Composable
fun ScannerDeviceSheet(
    close: () -> Unit,
    next: () -> Unit,
) {
    Column(
        modifier = Modifier
            .padding(16.dp)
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
            "Add Device",
            style = MaterialTheme.typography.h4.copy(fontSize = 24.sp),
            modifier = Modifier.align(CenterHorizontally)
        )
        Text(
            "Scan code or hole your phone near \n" + "the device.",
            style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
            textAlign = TextAlign.Center,
            modifier = Modifier.align(CenterHorizontally)
        )
        Image(
            modifier = Modifier
                .fillMaxSize(fraction = 0.6f)
                .align(Alignment.CenterHorizontally)
                .clickable {
                    next()
                },
            painter = painterResource(id = R.drawable.scanner),
            contentDescription = null,
        )
        AddType(
            image = R.drawable.qrcode,
            title = "Scan Code",
            subtitle = "Look for the code on the device, or its packaging and place the code infront of your phone’s camera to scan it."
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Divider(
                color = border,
                thickness = 1.dp,
                modifier = Modifier
                    .weight(1f)
            )
            Text(
                "OR",
                color = thatBlue,
                style = MaterialTheme.typography.h4.copy(fontSize = 12.sp)
            )
            Divider(
                color = border,
                thickness = 1.dp,
                modifier = Modifier
                    .weight(1f)
            )
        }
        AddType(
            image = R.drawable.nfc,
            title = "Connect via NFC",
            subtitle = "Hold your phone near to the device, using NFC phone will automatically connect to the device."
        )
    }
}

@Composable
fun AddType(
    @DrawableRes image: Int,
    title: String,
    subtitle: String,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Image(
            modifier = Modifier
                .size(24.dp),
            painter = painterResource(id = image),
            contentDescription = null,
        )
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                title,
                style = MaterialTheme.typography.h4.copy(fontSize = 16.sp)
            )
            Text(
                subtitle,
                style = MaterialTheme.typography.h2.copy(fontSize = 12.sp)
            )
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun ScannerDeviceSheetPreview() {
    ScannerDeviceSheet(close = {

    }, next = {})
}