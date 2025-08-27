package com.example.myapplication.android.ui.presentation.main.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.ui.theme.darkGray
import com.example.myapplication.android.ui.theme.darkGreen
import com.example.myapplication.android.ui.theme.gray
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen

@Composable
fun SceneNameSheet(
    close: () -> Unit,
    next: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var nameError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .background(Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            "Name Scene",
            style = MaterialTheme.typography.h4.copy(fontSize = 24.sp),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        OutlinedTextField(
            value = name,
            onValueChange = { nameError = false; name = it },
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done,
                keyboardType = KeyboardType.Text
            ),
            label = {
                Text(
                    "Name",
                    color = darkGray,
                    style = MaterialTheme.typography.h3.copy(fontSize = 16.sp)
                )
            },
            shape = RoundedCornerShape(12.dp),
            isError = nameError,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                unfocusedBorderColor = Color.Transparent,
                textColor = maybeBlack,
                focusedBorderColor = darkGreen,
                cursorColor = darkGreen,
                backgroundColor = gray
            ),
        )
        if (nameError) {
            Text(
                "Name can't be empty!",
                style = MaterialTheme.typography.h2.copy(
                    fontSize = 14.sp,
                    color = MaterialTheme.colors.error
                ),
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        Button(
            onClick = {
                if (name.trim().isEmpty()) {
                    nameError = true
                    return@Button
                }
                next()
            }, shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp, top = 100.dp)
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = onlyGreen
            )
        ) {
            Text(
                text = "CONTINUE",
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                color = maybeBlack,
            )
        }
        Button(
            onClick = close, shape = RoundedCornerShape(12.dp),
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
                text = "BACK",
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                color = onlyGreen,
            )
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun SceneNameSheetPreview() {
    SceneNameSheet(close = {

    }, next = {

    })
}