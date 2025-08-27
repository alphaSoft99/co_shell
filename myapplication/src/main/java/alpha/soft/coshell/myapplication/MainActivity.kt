/* While this template provides a good starting point for using Wear Compose, you can always
 * take a look at https://github.com/android/wear-os-samples/tree/main/ComposeStarter and
 * https://github.com/android/wear-os-samples/tree/main/ComposeAdvanced to find the most up to date
 * changes to the libraries and their usages.
 */

package alpha.soft.coshell.myapplication

import alpha.soft.coshell.myapplication.presentation.ActiveDevicesScreen
import alpha.soft.coshell.myapplication.presentation.DeviceScreen
import alpha.soft.coshell.myapplication.presentation.HomeScreen
import alpha.soft.coshell.myapplication.presentation.RoomDetailScreen
import alpha.soft.coshell.myapplication.presentation.RoomsScreen
import alpha.soft.coshell.myapplication.presentation.TVScreen
import alpha.soft.coshell.myapplication.theme.MyApplicationTheme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyApplicationTheme {
                ListExample()
            }
        }
    }
}

@Preview(device = Devices.WEAR_OS_SMALL_ROUND, showSystemUi = true)
@Composable
fun DefaultPreview() {
    ListExample()
}

@Composable
fun ListExample() {
    val navController = rememberSwipeDismissableNavController()

    SwipeDismissableNavHost(
        navController = navController,
        startDestination = "home",
        modifier = Modifier.background(MaterialTheme.colors.background)
    ) {
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable("Active Devices") {
            ActiveDevicesScreen()
        }
        composable("Rooms") {
            RoomsScreen(navController = navController)
        }
        composable("Scenes") {
            ActiveDevicesScreen()
        }
        composable("RoomDetail") {
            RoomDetailScreen(
                navController = navController
            )
        }
        composable("TV") {
            TVScreen()
        }
        composable("Device") {
            DeviceScreen()
        }
    }
}