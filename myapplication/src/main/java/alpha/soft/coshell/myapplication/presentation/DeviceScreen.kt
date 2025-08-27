package alpha.soft.coshell.myapplication.presentation

import alpha.soft.coshell.myapplication.R
import alpha.soft.coshell.myapplication.theme.gray30
import alpha.soft.coshell.myapplication.theme.maybeBlack
import alpha.soft.coshell.myapplication.theme.onlyGreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.CircularProgressIndicator
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition

@Composable
fun DeviceScreen() {
    var isActive by remember { mutableStateOf(true) }

    Scaffold(
        timeText = {
            TimeText(
                timeTextStyle = MaterialTheme.typography.title1
            )
        },
        vignette = {
            Vignette(vignettePosition = VignettePosition.TopAndBottom)
        },
    ) {
        Column(
            modifier = Modifier.padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Light 1", style = MaterialTheme.typography.title1.copy(fontSize = 16.sp))
            Box(
                Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .fillMaxSize(),
                    startAngle = 115f,
                    endAngle = 65f,
                    progress = 0.3f,
                    strokeWidth = 12.dp,
                    indicatorColor = if (isActive) onlyGreen else gray30,
                    trackColor = if (isActive) gray30 else maybeBlack,
                )
                Image(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(if (isActive) onlyGreen else gray30)
                        .clickable {
                            isActive = !isActive
                        }
                        .padding(20.dp),
                    painter = painterResource(id = R.drawable.power),
                    colorFilter = ColorFilter.tint(if (isActive) Color.Black else Color.White),
                    contentDescription = null,
                )
                Text(
                    if (isActive) "On" else "Off",
                    style = MaterialTheme.typography.title1.copy(fontSize = 12.sp),
                    modifier = Modifier.align(Alignment.BottomCenter)
                        .padding(bottom = 4.dp)
                )
            }
        }
    }
}