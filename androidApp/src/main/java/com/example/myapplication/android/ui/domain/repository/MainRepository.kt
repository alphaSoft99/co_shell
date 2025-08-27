package com.example.myapplication.android.ui.domain.repository

import com.example.myapplication.android.ui.data.model.Response


typealias SignOutResponse = Response<Boolean>
typealias RevokeAccessResponse = Response<Boolean>

interface MainRepository {
    val email: String
    val displayName: String
    val photoUrl: String

    suspend fun signOut(): SignOutResponse

    suspend fun revokeAccess(): RevokeAccessResponse
}