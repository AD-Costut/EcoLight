package iot.iot_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.firebase.ui.auth.AuthUI
import com.firebase.ui.auth.FirebaseAuthUIActivityResultContract
import com.google.firebase.auth.FirebaseAuth
import iot.iot_project.ui.theme.EcoLightTheme

class MainActivity : ComponentActivity() {
    private var navController: NavController? = null

    private val signInLauncher =
        registerForActivityResult(FirebaseAuthUIActivityResultContract()) { result ->
            if (result.resultCode == RESULT_OK) navController?.navigate("mainPage")
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EcoLightTheme {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val nav = rememberNavController()
                    navController = nav
                    val savedHours = remember { readDaytimeHours(this) }
                    var startHour by rememberSaveable { mutableStateOf(savedHours.first) }
                    var endHour by rememberSaveable { mutableStateOf(savedHours.second) }
                    // Time the light was turned on, or 0 when it is off.
                    var onSince by rememberSaveable { mutableStateOf(0L) }

                    NavHost(nav, startDestination = "login") {
                        composable("login") { LoginScreen(onSignIn = ::startSignIn) }
                        composable("mainPage") {
                            MainScreen(
                                isLightOn = onSince != 0L,
                                startHour = startHour,
                                endHour = endHour,
                                onHoursChange = { start, end ->
                                    startHour = start
                                    endHour = end
                                    saveDaytimeHours(this@MainActivity, start, end)
                                },
                                onToggleLight = {
                                    val now = System.currentTimeMillis()
                                    if (onSince == 0L) {
                                        sendLightCommand(this@MainActivity, turnOn = true)
                                        onSince = now
                                    } else {
                                        logUsage(this@MainActivity, (now - onSince) / 1000)
                                        sendLightCommand(this@MainActivity, turnOn = false)
                                        onSince = 0L
                                    }
                                },
                                onNotifications = { nav.navigate("notifications") },
                                onDisconnect = {
                                    FirebaseAuth.getInstance().signOut()
                                    nav.navigate("login")
                                },
                            )
                        }
                        composable("notifications") {
                            NotificationsScreen(
                                showWarning = onSince != 0L && isInRange(startHour, endHour),
                                onBack = { nav.popBackStack() },
                            )
                        }
                    }
                }
            }
        }
    }

    private fun startSignIn() {
        signInLauncher.launch(
            AuthUI.getInstance()
                .createSignInIntentBuilder()
                .setAvailableProviders(listOf(AuthUI.IdpConfig.GoogleBuilder().build()))
                .build()
        )
    }
}
