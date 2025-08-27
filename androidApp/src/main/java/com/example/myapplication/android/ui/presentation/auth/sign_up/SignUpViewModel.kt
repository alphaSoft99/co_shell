package com.example.myapplication.android.ui.presentation.auth.sign_up

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.android.ui.data.model.Response.*
import com.example.myapplication.android.ui.domain.repository.AuthRepository
import com.example.myapplication.android.ui.domain.repository.OneTapSignInResponse
import com.example.myapplication.android.ui.domain.repository.SignInResponse
import com.example.myapplication.android.ui.domain.repository.SignInWithGoogleResponse
import com.google.android.gms.auth.api.identity.SignInClient
import com.google.firebase.auth.AuthCredential
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val repo: AuthRepository,
    val oneTapClient: SignInClient
): ViewModel() {
    var signUpResponse by mutableStateOf<SignInResponse>(Success(false))
        private set

    fun signUpWithEmailAndPassword(name: String, email: String, password: String) = viewModelScope.launch {
        if (name.trim().isEmpty()) {

            return@launch
        }
        signUpResponse = Loading
        signUpResponse = repo.firebaseSignUpWithEmailAndPassword(name, email, password)
    }

    var oneTapSignInResponse by mutableStateOf<OneTapSignInResponse>(Success(null))
        private set

    var signInWithGoogleResponse by mutableStateOf<SignInWithGoogleResponse>(Success(false))
        private set

    fun oneTapSignIn() = viewModelScope.launch {
            Log.d("TTT", "1asdsadasdsad")
        oneTapSignInResponse = Loading
        oneTapSignInResponse = repo.oneTapSignInWithGoogle()
        Log.d("TTT", oneTapSignInResponse.toString())
    }

    fun signInWithGoogle(googleCredential: AuthCredential) = viewModelScope.launch {
        Log.d("TTT", "2asdsadasdsad")
        oneTapSignInResponse = Loading
        signInWithGoogleResponse = repo.firebaseSignInWithGoogle(googleCredential)
        Log.d("TTT", "$signInWithGoogleResponse")
    }

    fun signInWithFacebook(credential: AuthCredential) = viewModelScope.launch {
        signUpResponse = Loading
        signUpResponse = repo.firebaseSignInWithFacebook(credential)
    }

    fun setError(e: Exception) {
        signUpResponse = Failure(e)
    }

    fun signInAnonymously() = viewModelScope.launch {
        signUpResponse = Loading
        signUpResponse = repo.firebaseSignInAnonymously()
    }
}