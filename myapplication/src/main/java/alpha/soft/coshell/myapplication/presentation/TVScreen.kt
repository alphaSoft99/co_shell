package alpha.soft.coshell.myapplication.presentation

import alpha.soft.coshell.myapplication.R
import alpha.soft.coshell.myapplication.theme.gray30
import alpha.soft.coshell.myapplication.theme.onlyGreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.compose.material.Vignette
import androidx.wear.compose.material.VignettePosition

@Composable
fun TVScreen() {
    val itemSize = (LocalConfiguration.current.screenWidthDp - 56) / 2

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
            Modifier
                .fillMaxSize()
                .padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Smart TV", style = MaterialTheme.typography.title1.copy(fontSize = 16.sp))
            Row(
                Modifier
                    .padding(top = 16.dp, start = 20.dp, end = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Image(
                        modifier = Modifier
                            .size(itemSize.dp)
                            .background(onlyGreen, shape = CircleShape)
                            .padding(20.dp),
                        painter = painterResource(id = R.drawable.power),
                        contentDescription = null,
                    )
                    Image(
                        modifier = Modifier
                            .size(itemSize.dp)
                            .background(gray30, shape = CircleShape)
                            .padding(20.dp),
                        painter = painterResource(id = R.drawable.sound),
                        contentDescription = null,
                    )
                }
                Column(
                    modifier = Modifier
                        .height((itemSize * 2 + 12).dp)
                        .background(gray30, shape = RoundedCornerShape(size = (itemSize/2).dp))
                        .padding(all = 16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        modifier = Modifier
                            .size((itemSize / 2).dp),
                        painter = painterResource(id = R.drawable.plus),
                        contentDescription = null,
                    )
                    Image(
                        modifier = Modifier
                            .size((itemSize / 2).dp),
                        painter = painterResource(id = R.drawable.minus),
                        contentDescription = null,
                    )
                }
            }
        }
    }
}