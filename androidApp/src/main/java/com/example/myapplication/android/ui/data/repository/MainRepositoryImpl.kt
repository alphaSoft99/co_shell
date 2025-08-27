package com.example.myapplication.android.ui.data.repository

import com.example.myapplication.android.ui.core.Constants.USERS
import com.example.myapplication.android.ui.data.model.Response.*
import com.example.myapplication.android.ui.domain.repository.MainRepository
import com.example.myapplication.android.ui.domain.repository.RevokeAccessResponse
import com.example.myapplication.android.ui.domain.repository.SignOutResponse
import com.google.android.gms.auth.api.identity.SignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MainRepositoryImpl @Inject constructor(
    private val auth: FirebaseAuth,
    private var oneTapClient: SignInClient,
    private var signInClient: GoogleSignInClient,
    private val db: FirebaseFirestore
) : MainRepository {
    override val email = auth.currentUser?.email.toString()
    override val displayName = "Shakhzod"
    override val photoUrl = "https://lh3.googleusercontent.com/a/AAcHTtdhuEyMv43mW9HjsQo9ZvN2LDQHYynBAxz3grsWfm5E=s96-c"

    override suspend fun signOut(): SignOutResponse {
        return try {
            oneTapClient.signOut().await()
            auth.signOut()
            Success(true)
        } catch (e: Exception) {
            Failure(e)
        }
    }

    override suspend fun revokeAccess(): RevokeAccessResponse {
        return try {
            auth.currentUser?.apply {
                db.collection(USERS).document(uid).delete().await()
                signInClient.revokeAccess().await()
                oneTapClient.signOut().await()
                delete().await()
            }
            Success(true)
        } catch (e: Exception) {
            Failure(e)
        }
    }
}