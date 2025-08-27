package com.example.myapplication.android.ui.core

import android.content.Context
import android.util.Log
import android.widget.Toast
import com.example.myapplication.android.ui.core.Constants.TAG


class Utils {
    companion object {
        fun print(e: Exception) = Log.e(TAG, e.stackTraceToString())

        fun showMessage(
            context: Context,
            message: String?
        ) = Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }
}