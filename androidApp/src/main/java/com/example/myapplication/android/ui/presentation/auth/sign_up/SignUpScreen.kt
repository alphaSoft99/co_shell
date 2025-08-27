package com.example.myapplication.android.ui.presentation.auth.sign_up

import android.annotation.SuppressLint
import android.app.Activity
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material.Divider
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myapplication.android.R
import com.example.myapplication.android.ui.components.BackIcon
import com.example.myapplication.android.ui.core.Constants
import com.example.myapplication.android.ui.core.Constants.SIGN_UP_SCREEN
import com.example.myapplication.android.ui.core.Utils
import com.example.myapplication.android.ui.core.isValidEmail
import com.example.myapplication.android.ui.presentation.auth.sign_in.components.FacebookButton
import com.example.myapplication.android.ui.presentation.auth.sign_up.components.OneTapSignUp
import com.example.myapplication.android.ui.presentation.auth.sign_up.components.SignUp
import com.example.myapplication.android.ui.presentation.auth.sign_up.components.SignUpWithGoogle
import com.example.myapplication.android.ui.theme.border
import com.example.myapplication.android.ui.theme.darkGray
import com.example.myapplication.android.ui.theme.gray
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen
import com.example.myapplication.android.ui.theme.thatBlue
import com.google.android.gms.auth.api.identity.BeginSignInResult
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.GoogleAuthProvider

@Composable
@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
fun SignUpScreen(
    viewModel: SignUpViewModel = hiltViewModel(),
    navigateToMainScreen: () -> Unit,
    navigateBack: () -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var nameError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentColor = MaterialTheme.colors.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(SIGN_UP_SCREEN, style = MaterialTheme.typography.h2, color = maybeBlack)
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
                "SIGN UP",
                style = MaterialTheme.typography.h2,
                color = maybeBlack
            )
            Text(
                "Looks like you don’t have an account. Let’s create a new account for you.",
                style = MaterialTheme.typography.h3,
                color = darkGray
            )
            OutlinedTextField(
                value = name,
                onValueChange = { nameError = false; name = it },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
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
                isError = nameError,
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
            if (nameError) {
                Text(
                    "Name empty!",
                    style = MaterialTheme.typography.h2.copy(
                        fontSize = 14.sp,
                        color = MaterialTheme.colors.error
                    ),
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
            OutlinedTextField(
                value = email,
                onValueChange = { emailError = false; email = it },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next,
                    keyboardType = KeyboardType.Email
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                ),
                label = {
                    Text(
                        "Email",
                        color = darkGray,
                        style = MaterialTheme.typography.h3.copy(fontSize = 16.sp)
                    )
                },
                isError = emailError,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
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
            OutlinedTextField(
                value = password,
                onValueChange = { passwordError = false; password = it },
                label = {
                    Text(
                        "Password",
                        color = darkGray,
                        style = MaterialTheme.typography.h3.copy(fontSize = 16.sp)
                    )
                },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        focusManager.clearFocus()
                    }
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                isError = passwordError,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    unfocusedBorderColor = Color.Transparent,
                    textColor = maybeBlack,
                    backgroundColor = gray
                ),
            )
            if (passwordError) {
                Text(
                    "Password min character is 6",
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
                    if (!email.isValidEmail()) {
                        emailError = true
                        return@Button
                    }
                    if (password.length < 6) {
                        passwordError = true
                        return@Button
                    }
                    focusManager.clearFocus()
                    viewModel.signUpWithEmailAndPassword(name, email, password)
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
                    text = "CREATE ACCOUNT",
                    style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                    color = maybeBlack,
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth(),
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
                    style = MaterialTheme.typography.h3
                )
                Divider(
                    color = border,
                    thickness = 1.dp,
                    modifier = Modifier
                        .weight(1f)
                )
            }
            Button(
                onClick = {
                    viewModel.oneTapSignIn()
                }, shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = gray
                ),
                elevation = null
            ) {
                Image(
                    modifier = Modifier.padding(end = 16.dp),
                    painter = painterResource(id = R.drawable.google),
                    contentDescription = "google",
                )
                Text(
                    text = "Sign Up with Google",
                    style = MaterialTheme.typography.h3,
                    color = thatBlue,
                )
            }
            FacebookButton(
                isSignIn = false,
                onFirebaseAuth = {
                    viewModel.signInWithFacebook(it)
                },
                onAuthError = {
                    viewModel.setError(it)
                },
            )
            Spacer(modifier = Modifier.weight(1.0f)) // fill height with spacer
            Button(
                onClick = {
                    viewModel.signInAnonymously()
                }, shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Transparent
                ),
                elevation = null
            ) {
                Text(
                    text = "CONTINUE AS A GUEST",
                    style = MaterialTheme.typography.h2.copy(fontSize = 14.sp),
                    color = thatBlue,
                )
            }
        }
    }

    SignUp(
        showErrorMessage = { errorMessage ->
            Utils.showMessage(context, errorMessage)
        }
    )

    val launcher =
        rememberLauncherForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                try {
                    val credentials =
                        viewModel.oneTapClient.getSignInCredentialFromIntent(result.data)
                    val googleIdToken = credentials.googleIdToken
                    val googleCredentials = GoogleAuthProvider.getCredential(googleIdToken, null)
                    viewModel.signInWithGoogle(googleCredentials)
                } catch (it: ApiException) {
                    Log.d(Constants.TAG, it.status.statusMessage.toString())
                }
            }
        }

    fun launch(signInResult: BeginSignInResult) {
        val intent = IntentSenderRequest.Builder(signInResult.pendingIntent.intentSender).build()
        launcher.launch(intent)

    }

    OneTapSignUp(
        launch = {
            launch(it)
        }
    )

    SignUpWithGoogle(
        navigateToHomeScreen = { signedIn ->
            if (signedIn) {
                navigateToMainScreen()
            }
        }
    )
}
