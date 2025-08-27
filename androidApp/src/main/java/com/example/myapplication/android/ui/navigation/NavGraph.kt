package com.example.myapplication.android.ui.navigation

import android.net.Uri
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import com.example.myapplication.android.ui.presentation.auth.forgot_password.ForgotPasswordScreen
import com.example.myapplication.android.ui.presentation.auth.sign_in.SignInScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.myapplication.android.ui.core.DeviceAssetParamType
import com.example.myapplication.android.ui.core.RoomAssetParamType
import com.example.myapplication.android.ui.data.model.Device
import com.example.myapplication.android.ui.data.model.Room
import com.example.myapplication.android.ui.presentation.auth.sign_up.SignUpScreen
import com.example.myapplication.android.ui.presentation.main.MainScreen
import com.example.myapplication.android.ui.presentation.main.devive.DeviceScreen
import com.example.myapplication.android.ui.presentation.main.editProfile.EditProfileScreen
import com.example.myapplication.android.ui.presentation.main.notification.NotificationScreen
import com.example.myapplication.android.ui.presentation.main.room.RoomScreen
import com.google.firebase.auth.FirebaseAuth
import com.google.gson.Gson

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.SignInScreen.route,
    ) {
        composable(
            route = Screen.SignInScreen.route,
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            }
        ) {
            SignInScreen(
                navigateToForgotPasswordScreen = {
                    navController.navigate(Screen.ForgotPasswordScreen.route)
                },
                navigateToSignUpScreen = {
                    navController.navigate(Screen.SignUpScreen.route)
                },
                navigateToMainScreen = {
                    navController.navigate(Screen.MainScreen.route)
                }
            )
        }
        composable(
            route = Screen.SignUpScreen.route,
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            }
        ) {
            SignUpScreen(
                navigateToMainScreen = {
                    navController.navigate(Screen.MainScreen.route)
                },
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(
            route = Screen.ForgotPasswordScreen.route,
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            }
        ) {
            ForgotPasswordScreen(
                navigateBack = {
                    navController.popBackStack()
                },
                navigateToSignUpScreen = {
                    navController.navigate(Screen.SignUpScreen.route)
                }
            )
        }
        composable(
            route = Screen.MainScreen.route,
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            }
        ) {
            MainScreen(navigateToDevice = {
                val json = Uri.encode(Gson().toJson(it))
                navController.navigate(Screen.DeviceScreen.route + "/$json")
            }, navigateToRoom = {
                val json = Uri.encode(Gson().toJson(it))
                navController.navigate(Screen.RoomScreen.route + "/$json")
            },
                navigateToEditProfile = {
                    navController.navigate(Screen.EditProfileScreen.route)
                },
                navigateToNotification = {
                    navController.navigate(Screen.NotificationScreen.route)
                }
            )
        }
        composable(
            route = Screen.DeviceScreen.route + "/{argKey}",
            arguments = listOf(navArgument("argKey") { type = DeviceAssetParamType() }),
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            }
        ) {
            @Suppress("DEPRECATION") val argKey = it.arguments?.getParcelable<Device>("argKey")
            if (argKey != null) {
                DeviceScreen(
                    device = argKey,
                    navigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
        composable(
            route = Screen.RoomScreen.route + "/{argKey}",
            arguments = listOf(navArgument("argKey") { type = RoomAssetParamType() }),
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            }
        ) {
            @Suppress("DEPRECATION") val argKey = it.arguments?.getParcelable<Room>("argKey")
            if (argKey != null) {
                RoomScreen(
                    room = argKey,
                    navigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
        composable(
            route = Screen.EditProfileScreen.route,
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            }
        ) {
            val user = FirebaseAuth.getInstance().currentUser
            if (user != null) {
                EditProfileScreen(
                    navigateBack = {
                        navController.popBackStack()
                    },
                    user = user
                )
            }
        }
        composable(
            route = Screen.NotificationScreen.route,
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Left,
                    animationSpec = tween(700)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Companion.Right,
                    animationSpec = tween(700)
                )
            }
        ) {
            NotificationScreen(
                navigateBack = {
                    navController.popBackStack()
                },
            )
        }
    }
}