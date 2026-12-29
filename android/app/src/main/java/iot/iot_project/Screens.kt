package iot.iot_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.google.firebase.auth.FirebaseAuth

@Composable
fun LoginScreen(onSignIn: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(painterResource(R.drawable.ecolight), "Eco Light", contentScale = ContentScale.FillWidth)
        Spacer(Modifier.height(100.dp))
        Image(
            painterResource(R.drawable.googlelogin),
            "Sign in with Google",
            Modifier.clickable(onClick = onSignIn).size(300.dp, 75.dp),
        )
        Spacer(Modifier.height(80.dp))
    }
}

@Composable
fun MainScreen(
    isLightOn: Boolean,
    startHour: String,
    endHour: String,
    onHoursChange: (String, String) -> Unit,
    onToggleLight: () -> Unit,
    onNotifications: () -> Unit,
    onDisconnect: () -> Unit,
) {
    Box(Modifier.fillMaxSize()) {
        Column(
            Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                if (isLightOn) "Press to turn light off" else "Press to turn light on",
                Modifier.padding(25.dp),
                fontSize = 27.5.sp,
            )
            Image(
                painterResource(if (isLightOn) R.drawable.lighton1 else R.drawable.lightoff1),
                if (isLightOn) "Light is on" else "Light is off",
                Modifier.clickable(onClick = onToggleLight).size(300.dp),
            )
        }
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painterResource(R.drawable.sunicon),
                "Daytime hours",
                Modifier.size(70.dp).padding(end = 8.dp),
                tint = Color.Yellow,
            )
            HourPicker(startHour) { onHoursChange(it, endHour) }
            Text(" - ")
            HourPicker(endHour) { onHoursChange(startHour, it) }
        }
        UserMenu(Modifier.align(Alignment.TopEnd).padding(16.dp), onNotifications, onDisconnect)
    }
}

@Composable
private fun HourPicker(selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        Text(
            selected,
            Modifier.clickable { expanded = true }.padding(8.dp).background(Color.Gray).padding(8.dp),
        )
        DropdownMenu(expanded, onDismissRequest = { expanded = false }, Modifier.heightIn(max = 200.dp)) {
            generateTimeOptions().forEach { option ->
                DropdownMenuItem(text = { Text(option) }, onClick = {
                    onSelect(option)
                    expanded = false
                })
            }
        }
    }
}

@Composable
private fun UserMenu(modifier: Modifier, onNotifications: () -> Unit, onDisconnect: () -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box(modifier) {
        IconButton(onClick = { expanded = true }, Modifier.size(48.dp)) {
            AsyncImage(
                model = FirebaseAuth.getInstance().currentUser?.photoUrl,
                contentDescription = "Account menu",
                modifier = Modifier.fillMaxSize().clip(CircleShape).background(Color.Gray),
                contentScale = ContentScale.Crop,
            )
        }
        DropdownMenu(expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(text = { Text("Notifications") }, onClick = {
                expanded = false
                onNotifications()
            })
            DropdownMenuItem(text = { Text("Disconnect") }, onClick = {
                expanded = false
                onDisconnect()
            })
        }
    }
}

@Composable
fun NotificationsScreen(showWarning: Boolean, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            "Notifications",
            Modifier.align(Alignment.CenterHorizontally).padding(16.dp),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )
        TextButton(onClick = onBack) { Text("← Back") }
        if (showWarning) {
            Card(Modifier.fillMaxWidth().padding(vertical = 16.dp)) {
                Text("Warning: Bulb on during the day", Modifier.padding(16.dp), color = Color.White, fontSize = 20.sp)
            }
        } else {
            Text("No notifications", Modifier.padding(16.dp))
        }
    }
}
