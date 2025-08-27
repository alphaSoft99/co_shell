import com.example.myapplication.android.R

sealed class BottomBarScreen(
    val route: String,
    val title: String,
    val icon: Int,
    val iconFocused: Int
) {

    // for home
    object Dashboard: BottomBarScreen(
        route = "dashboard",
        title = "Dashboard",
        icon = R.drawable.dashboard,
        iconFocused = R.drawable.dashboard_active
    )

    // for report
    object Rooms: BottomBarScreen(
        route = "room",
        title = "Rooms",
        icon = R.drawable.room,
        iconFocused = R.drawable.room
    )

    // for profile
    object Profile: BottomBarScreen(
        route = "profile",
        title = "Profile",
        icon = R.drawable.profile,
        iconFocused = R.drawable.profile
    )

}
