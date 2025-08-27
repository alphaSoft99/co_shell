@file:Suppress("UNUSED_EXPRESSION")

package com.example.myapplication.android.ui.presentation.auth.sign_up.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myapplication.android.ui.components.ProgressBar
import com.example.myapplication.android.ui.data.model.Response
import com.example.myapplication.android.ui.presentation.auth.sign_up.SignUpViewModel

@Composable
fun SignUp(
    viewModel: SignUpViewModel = hiltViewModel(),
    showErrorMessage: (errorMessage: String?) -> Unit
) {
    when(val signUpResponse = viewModel.signUpResponse) {
        is Response.Loading -> ProgressBar()
        is Response.Success -> null
        is Response.Failure -> signUpResponse.apply {
            LaunchedEffect(e) {
                print(e)
                showErrorMessage(e.message)
            }
        }
    }
}
