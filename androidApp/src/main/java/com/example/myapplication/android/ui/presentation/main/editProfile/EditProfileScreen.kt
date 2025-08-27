package com.example.myapplication.android.ui.presentation.main.editProfile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.android.ui.components.BackIcon
import com.example.myapplication.android.ui.theme.darkGray
import com.example.myapplication.android.ui.theme.gray
import com.example.myapplication.android.ui.theme.gray20
import com.example.myapplication.android.ui.theme.maybeBlack
import com.google.firebase.auth.FirebaseUser
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    navigateBack: () -> Unit,
    user: FirebaseUser
) {
    var name by remember { mutableStateOf("") }
    var lastname by remember { mutableStateOf("") }
    var nameError by remember { mutableStateOf(false) }
    var lastnameError by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val calendar = Calendar.getInstance()
    calendar.set(1990, 0, 22) // add year, month (Jan), date
    val datePickerState = rememberDatePickerState(initialSelectedDateMillis = calendar.timeInMillis)
    val formatter = SimpleDateFormat("dd MMMM, yyyy")

    var showDatePicker by remember {
        mutableStateOf(false)
    }

    var selectedDate by remember {
        mutableLongStateOf(calendar.timeInMillis) // or use mutableStateOf(calendar.timeInMillis)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentColor = MaterialTheme.colors.background,
        topBar = {
            TopAppBar(
                title = {
                    Text("Profile", style = MaterialTheme.typography.h2, color = maybeBlack)
                },
                navigationIcon = {
                    BackIcon(
                        navigateBack = navigateBack
                    )
                },
                actions = {
                    Text("Save", style = MaterialTheme.typography.h2.copy(fontSize = 18.sp), color = maybeBlack,
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .clickable {
                            if (name.trim().isEmpty()) {
                                nameError = true
                                return@clickable
                            }
                            if (lastname.trim().isEmpty()) {
                                lastnameError = true
                                return@clickable
                            }
                            focusManager.clearFocus()
                            navigateBack()
                        }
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
                "Profile Details",
                style = MaterialTheme.typography.h4.copy(fontSize = 24.sp),
                color = maybeBlack
            )
            OutlinedTextField(
                value = name,
                onValueChange = { nameError = false; name = it },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next,
                    keyboardType = KeyboardType.Text
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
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
                    .padding(top = 32.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    unfocusedBorderColor = Color.Transparent,
                    textColor = maybeBlack,
                    backgroundColor = gray
                ),
            )
            if (nameError) {
                Text(
                    "Email is not valid!",
                    style = MaterialTheme.typography.h2.copy(
                        fontSize = 14.sp,
                        color = MaterialTheme.colors.error
                    ),
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            OutlinedTextField(
                value = lastname,
                onValueChange = { lastnameError = false; lastname = it },
                label = {
                    Text(
                        "Lastname",
                        color = darkGray,
                        style = MaterialTheme.typography.h3.copy(fontSize = 16.sp)
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                    }
                ),
                shape = RoundedCornerShape(12.dp),
                isError = lastnameError,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    unfocusedBorderColor = Color.Transparent,
                    textColor = maybeBlack,
                    backgroundColor = gray
                ),
            )
            if (lastnameError) {
                Text(
                    "Lastname is empty!",
                    style = MaterialTheme.typography.h2.copy(
                        fontSize = 14.sp,
                        color = MaterialTheme.colors.error
                    ),
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            Box {
                OutlinedTextField(
                    value = "${formatter.format(Date(selectedDate))}",
                    onValueChange = {

                    },
                    label = {
                        Text(
                            "Birthday",
                            color = darkGray,
                            style = MaterialTheme.typography.h3.copy(fontSize = 16.sp)
                        )
                    },
                    trailingIcon = {
                        Icon(
                            Icons.Default.CalendarToday,
                            contentDescription = "",
                        )
                    },
                    enabled = false,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        unfocusedBorderColor = Color.Transparent,
                        textColor = maybeBlack,
                        backgroundColor = gray
                    ),
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .alpha(0f)
                        .clickable(onClick = {
                            showDatePicker = true
                        }),
                )
            }
            user.email?.let { it1 ->
                OutlinedTextField(
                    value = it1,
                    onValueChange = { },
                    label = {
                        Text(
                            "Email",
                            color = darkGray,
                            style = MaterialTheme.typography.h3.copy(fontSize = 16.sp)
                        )
                    },
                    enabled = false,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        unfocusedBorderColor = Color.Transparent,
                        textColor = maybeBlack,
                        backgroundColor = gray
                    ),
                )
            }
            user.email?.let {
                Text(
                    modifier = Modifier
                        .padding(top = 8.dp),
                    text = "Your email address cannot be changed",
                    style = MaterialTheme.typography.h3.copy(fontSize = 12.sp, color = gray20),
                )
            }
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = {
                showDatePicker = false
            },
            confirmButton = {
                TextButton(onClick = {
                    showDatePicker = false
                    selectedDate = datePickerState.selectedDateMillis!!
                }) {
                    Text(text = "Confirm")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showDatePicker = false
                }) {
                    Text(text = "Cancel")
                }
            }
        ) {
            DatePicker(
                state = datePickerState
            )
        }
    }
}