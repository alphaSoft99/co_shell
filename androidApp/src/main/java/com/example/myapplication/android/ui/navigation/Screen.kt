import com.example.myapplication.android.ui.core.Constants.DEVICE_SCREEN
import com.example.myapplication.android.ui.core.Constants.SIGN_IN_SCREEN
import com.example.myapplication.android.ui.core.Constants.FORGOT_PASSWORD_SCREEN
import com.example.myapplication.android.ui.core.Constants.MAIN_SCREEN
import com.example.myapplication.android.ui.core.Constants.ROOM_SCREEN
import com.example.myapplication.android.ui.core.Constants.SIGN_UP_SCREEN

sealed class Screen(val route: String) {
    object SignInScreen: Screen(SIGN_IN_SCREEN)
    object ForgotPasswordScreen: Screen(FORGOT_PASSWORD_SCREEN)
    object SignUpScreen: Screen(SIGN_UP_SCREEN)
    object MainScreen: Screen(MAIN_SCREEN)
    object DeviceScreen: Screen(DEVICE_SCREEN)
    object RoomScreen: Screen(ROOM_SCREEN)
    object EditProfileScreen: Screen(ROOM_SCREEN)
    object NotificationScreen: Screen(ROOM_SCREEN)
}