package com.remotex.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF0B1020)
private val Panel = Color(0xFF151D32)
private val Accent = Color(0xFF69E0C1)
private val Muted = Color(0xFF9AA7BD)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Accent, background = Background, surface = Panel,
                onPrimary = Color(0xFF071510), onBackground = Color.White, onSurface = Color.White
            )) { RemoteXApp() }
        }
    }
}

@Composable
private fun RemoteXApp() {
    var lastAction by remember { mutableStateOf("Research prototype — no TV connection yet") }
    Surface(Modifier.fillMaxSize(), color = Background) {
        Column(
            Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("RemoteX", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                    Text("UNIVERSAL CONTROL LAB", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
                }
                Box(Modifier.background(Color(0xFF193B38), CircleShape).padding(horizontal = 12.dp, vertical = 7.dp)) {
                    Text("PROTOTYPE", color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(24.dp))
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Panel)) {
                Column(Modifier.padding(18.dp)) {
                    Text("DEVICE STATUS", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(9.dp).background(Color(0xFFFFB45C), CircleShape))
                        Text("  No device connected", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Spacer(Modifier.height(5.dp))
                    Text("Onida TV · Sun Direct set-top box", color = Muted, fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(24.dp))
            Text("REMOTE CONTROL", Modifier.fillMaxWidth(), color = Muted, fontSize = 10.sp,
                fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
            Spacer(Modifier.height(14.dp))
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Panel)) {
                Column(Modifier.fillMaxWidth().padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        RemoteButton("⏻", "Power", Modifier.weight(1f)) { lastAction = "Power selected — transport not connected" }
                        Spacer(Modifier.width(10.dp))
                        RemoteButton("⌂", "Home", Modifier.weight(1f)) { lastAction = "Home selected — transport not connected" }
                        Spacer(Modifier.width(10.dp))
                        RemoteButton("↩", "Back", Modifier.weight(1f)) { lastAction = "Back selected — transport not connected" }
                    }
                    Spacer(Modifier.height(22.dp))
                    Text("NAVIGATION", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
                    Spacer(Modifier.height(12.dp))
                    RemoteButton("▲", "Up", Modifier.fillMaxWidth(0.36f)) { lastAction = "Up selected — transport not connected" }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically) {
                        RemoteButton("◀", "Left", Modifier.weight(1f)) { lastAction = "Left selected — transport not connected" }
                        Spacer(Modifier.width(10.dp))
                        Button(onClick = { lastAction = "OK selected — transport not connected" },
                            Modifier.size(76.dp), shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(containerColor = Accent)) {
                            Text("OK", color = Color(0xFF071510), fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.width(10.dp))
                        RemoteButton("▶", "Right", Modifier.weight(1f)) { lastAction = "Right selected — transport not connected" }
                    }
                    RemoteButton("▼", "Down", Modifier.fillMaxWidth(0.36f)) { lastAction = "Down selected — transport not connected" }
                    Spacer(Modifier.height(22.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        RemoteButton("−", "Volume", Modifier.weight(1f)) { lastAction = "Volume down selected — transport not connected" }
                        RemoteButton("+", "Volume", Modifier.weight(1f)) { lastAction = "Volume up selected — transport not connected" }
                        RemoteButton("⌃", "Channel", Modifier.weight(1f)) { lastAction = "Channel selected — transport not connected" }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Text(lastAction, Modifier.fillMaxWidth().background(Color(0xFF111A2B), RoundedCornerShape(12.dp)).padding(12.dp),
                color = Muted, fontSize = 11.sp)
            Spacer(Modifier.weight(1f))
            Text("COMMUNICATION RESEARCH IN PROGRESS", color = Muted, fontSize = 9.sp, letterSpacing = 1.2.sp)
        }
    }
}

@Composable
private fun RemoteButton(symbol: String, label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = modifier.height(58.dp), shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF24314B), contentColor = Color.White)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text(symbol, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text(label, fontSize = 9.sp, color = Muted)
        }
    }
}
