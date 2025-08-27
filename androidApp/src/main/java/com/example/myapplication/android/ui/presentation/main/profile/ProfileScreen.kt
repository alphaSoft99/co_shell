package com.example.myapplication.android.ui.presentation.main.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.myapplication.android.R
import com.example.myapplication.android.ui.core.Constants.PROFILE_SCREEN
import com.example.myapplication.android.ui.presentation.main.profile.components.ProfileItem
import com.example.myapplication.android.ui.theme.maybeBlack
import com.example.myapplication.android.ui.theme.onlyGreen

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = hiltViewModel(),
    navigateToEditProfile: () -> Unit,
    navigateToNotification: () -> Unit,
) {


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(PROFILE_SCREEN, style = MaterialTheme.typography.h2, color = maybeBlack)
                },
                navigationIcon = null,
                backgroundColor = Color.White,
                elevation = 0.dp
            )
        }
    ) {
        Modifier.padding(it)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(start = 16.dp, bottom = 86.dp, top = 16.dp, end = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(viewModel.photoUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .border(2.dp, onlyGreen, CircleShape)
                        .clip(CircleShape)
                        .width(110.dp)
                        .height(110.dp)
                )
                IconButton(
                    onClick = {
                    },
                    modifier = Modifier
                        .offset(x = 72.dp, y = 72.dp)
                        .background(
                            onlyGreen,
                            shape = (CircleShape)
                        )
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Edit,
                        tint = Color.White,
                        contentDescription = "Edit",
                    )
                }
            }
            Text(
                text = viewModel.displayName,
                style = MaterialTheme.typography.h4,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = viewModel.email,
                style = MaterialTheme.typography.h2.copy(fontSize = 14.sp, color = Color.Black)
            )
            Spacer(modifier = Modifier.height(16.dp))
            ProfileItem(
                onClick = {
                    navigateToEditProfile()

                },
                title = "Profile Details",
                icon = R.drawable.profile,
            )
            ProfileItem(
                onClick = {},
                title = "Settings",
                icon = R.drawable.settings,
            )
            ProfileItem(
                onClick = {
                    navigateToNotification()
                },
                title = "Push Notification",
                icon = R.drawable.notification,
            )
            Divider(
                modifier = Modifier.padding(top = 24.dp, bottom = 8.dp),
                thickness = 1.dp,
                color = maybeBlack.copy(alpha = 0.1f)
            )
            ProfileItem(
                onClick = {},
                title = "Support",
                icon = R.drawable.support,
            )
            ProfileItem(
                onClick = {
                    viewModel.signOut()
                },
                title = "Logout",
                icon = R.drawable.logout,
            )
        }
    }
}