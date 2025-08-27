package com.example.myapplication.android.ui.presentation.auth.forgot_password

import ForgotPassword
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myapplication.android.ui.components.BackIcon
import com.example.myapplication.android.ui.core.Constants
import com.example.myapplication.android.ui.core.Constants.RESET_PASSWORD_MESSAGE
import com.example.myapplication.android.ui.core.Utils.Companion.showMessage
import com.example.myapplication.android.ui.core.isValidEmail
import com.example.myapplication.android.ui.theme.darkGray
import com.example.myapplication.android.ui.theme.gray
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen

@Composable
@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
fun ForgotPasswordScreen(
    viewModel: ForgotPasswordViewModel = hiltViewModel(),
    navigateBack: () -> Unit,
    navigateToSignUpScreen: () -> Unit
) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    var email by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentColor = MaterialTheme.colors.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(Constants.FORGOT_PASSWORD_SCREEN, style = MaterialTheme.typography.h2, color = maybeBlack)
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
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(top = 32.dp),
        ) {
            Text(
                "Recover Password",
                style = MaterialTheme.typography.h2,
                color = maybeBlack
            )
            Text(
                "Forgot your password? Don’t worry, enter your email to reset your current password.",
                style = MaterialTheme.typography.h3,
                color = darkGray
            )
            OutlinedTextField(
                value = email,
                onValueChange = { emailError = false; email = it },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done,
                    keyboardType = KeyboardType.Email
                ),
                keyboardActions = KeyboardActions(
                    onDone = { focusManager.clearFocus() }
                ),
                isError = emailError,
                label = {
                    Text(
                        "Email",
                        color = darkGray,
                        style = MaterialTheme.typography.h3.copy(fontSize = 16.sp)
                    )
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    unfocusedBorderColor = Color.Transparent,
                    textColor = maybeBlack,
                    backgroundColor = gray
                ),
            )
            if (emailError) {
                Text(
                    "Email is not valid!",
                    style = MaterialTheme.typography.h2.copy(
                        fontSize = 14.sp,
                        color = MaterialTheme.colors.error
                    ),
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            Spacer(modifier = Modifier.weight(1.0f)) // fill height with spacer
            Button(
                onClick = {
                    if (!email.isValidEmail()) {
                        emailError = true
                        return@Button
                    }
                    focusManager.clearFocus()
                    viewModel.sendPasswordResetEmail(email)
                }, shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = onlyGreen
                )
            ) {
                Text(
                    text = "SUBMIT",
                    style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                    color = maybeBlack,
                )
            }
            Button(
                onClick = {
                    navigateToSignUpScreen()
                }, shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Transparent
                ),
                elevation = null
            ) {
                Text(
                    text = "Don’t have an account? ",
                    style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                    color = maybeBlack,
                )
                Text(
                    text = "Sign up",
                    style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                    color = onlyGreen,
                )
            }
        }
    }

    ForgotPassword(
        navigateBack = navigateBack,
        showResetPasswordMessage = {
            showMessage(context, RESET_PASSWORD_MESSAGE)
        },
        showErrorMessage = { errorMessage ->
            showMessage(context, errorMessage)
        }
    )
}