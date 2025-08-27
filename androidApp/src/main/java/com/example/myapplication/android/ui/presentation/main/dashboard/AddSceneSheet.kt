package com.example.myapplication.android.ui.presentation.main.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.ui.presentation.main.dashboard.components.SceneList
import com.example.myapplication.android.ui.theme.border
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen
import com.example.myapplication.android.ui.theme.thatBlue

@Composable
fun AddSceneSheet(
    next: () -> Unit,
    create: () -> Unit,
) {
    Column(
        modifier = Modifier
            .background(Color.White)
            .padding(vertical = 16.dp)
    ) {
        Text(
            "Add a Scene",
            style = MaterialTheme.typography.h4.copy(fontSize = 24.sp),
            modifier = Modifier.align(CenterHorizontally)
        )
        Text(
            "Suggested scenes",
            style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 32.dp, bottom = 16.dp, start = 16.dp)
        )
        SceneList(fromSheet = true, next = next)
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp, horizontal = 16.dp),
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
        Button(
            onClick = create, shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp, start = 16.dp, end = 16.dp)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = onlyGreen
            )
        ) {
            Text(
                text = "CREATE YOUR OWN SCENE",
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                color = maybeBlack,
            )
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun AddSceneSheetPreview() {
    AddSceneSheet(next = {}, create = {})
}