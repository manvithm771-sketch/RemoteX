package com.remotex.app

import android.os.Bundle
import androidx.compose.ui.platform.LocalContext
import com.remotex.app.remote.ir.AndroidIrEmitter
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Shell = Color(0xFF55585A)
private val Key = Color(0xFF202326)
private val KeyEdge = Color(0xFF101214)
private val Letter = Color(0xFFE0E2E2)
private val Label = Color(0xFFBFC3C4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                primary = Color(0xFFB9C0C4),
                background = Color(0xFF17191B),
                surface = Shell,
                onBackground = Color.White,
                onSurface = Color.White
            )) { RemoteXApp() }
        }
    }
}

@Composable
private fun RemoteXApp() {
    val context = LocalContext.current
    val hasIrEmitter = remember(context) { AndroidIrEmitter(context).hasEmitter() }
    var lastAction by remember { mutableStateOf("Sun Direct remote layout · research prototype") }
    Surface(Modifier.fillMaxSize(), color = Color(0xFF17191B)) {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("RemoteX", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
            Text("SUN DIRECT REMOTE", color = Color(0xFF9EA5A8), fontSize = 10.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(14.dp))
            Column(
                Modifier.fillMaxWidth().widthIn(max = 390.dp)
                    .background(Brush.verticalGradient(listOf(Color(0xFF777A7B), Color(0xFF55585A), Color(0xFF45484A))), RoundedCornerShape(34.dp))
                    .border(2.dp, Color(0xFF25282A), RoundedCornerShape(34.dp))
                    .padding(horizontal = 24.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    RemoteKey("×", "MUTE", Modifier.weight(1f), accent = Color(0xFF202326)) { lastAction = "Mute selected · transport not connected" }
                    Spacer(Modifier.width(86.dp))
                    RemoteKey("⏻", "POWER", Modifier.weight(1f), accent = Color(0xFFB33F43)) { lastAction = "Power selected · transport not connected" }
                }
                Spacer(Modifier.height(17.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    RemoteKey("MEDIA", "", Modifier.weight(1f)) { lastAction = "Media selected · transport not connected" }
                    RemoteKey("RECALL", "", Modifier.weight(1f)) { lastAction = "Recall selected · transport not connected" }
                    RemoteKey("GUIDE", "", Modifier.weight(1f)) { lastAction = "Guide selected · transport not connected" }
                }
                Spacer(Modifier.height(17.dp))
                for (row in listOf(listOf("1", "2", "3"), listOf("4", "5", "6"), listOf("7", "8", "9"))) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        row.forEach { n -> RemoteKey(n, "", Modifier.weight(1f)) { lastAction = "Number $n selected · transport not connected" } }
                    }
                    Spacer(Modifier.height(12.dp))
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    RemoteKey("●", "TV/RADIO", Modifier.weight(1f)) { lastAction = "TV/Radio selected · transport not connected" }
                    RemoteKey("0", "", Modifier.weight(1f)) { lastAction = "Number 0 selected · transport not connected" }
                    RemoteKey("●", "REMINDER", Modifier.weight(1f)) { lastAction = "Reminder selected · transport not connected" }
                }
                Spacer(Modifier.height(15.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    RemoteKey("FAV", "", Modifier.weight(1f)) { lastAction = "Favourite selected · transport not connected" }
                    Spacer(Modifier.width(90.dp))
                    RemoteKey("INFO", "", Modifier.weight(1f)) { lastAction = "Info selected · transport not connected" }
                }
                Spacer(Modifier.height(16.dp))
                // Four-way navigation cluster
                RemoteKey("▲", "", Modifier.fillMaxWidth(0.48f).height(57.dp), rounded = 48.dp) { lastAction = "Up selected · transport not connected" }
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                    RemoteKey("◀", "", Modifier.weight(1f).height(92.dp), rounded = 42.dp) { lastAction = "Left selected · transport not connected" }
                    Spacer(Modifier.width(10.dp))
                    Box(Modifier.size(72.dp).background(Key, CircleShape).border(3.dp, KeyEdge, CircleShape), contentAlignment = Alignment.Center) {
                        Button(onClick = { lastAction = "OK selected · transport not connected" }, modifier = Modifier.size(62.dp), shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(containerColor = Key, contentColor = Letter), contentPadding = PaddingValues(0.dp)) {
                            Text("OK", fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.width(10.dp))
                    RemoteKey("▶", "", Modifier.weight(1f).height(92.dp), rounded = 42.dp) { lastAction = "Right selected · transport not connected" }
                }
                RemoteKey("▼", "", Modifier.fillMaxWidth(0.48f).height(57.dp), rounded = 48.dp) { lastAction = "Down selected · transport not connected" }
                Spacer(Modifier.height(15.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    RemoteKey("MENU", "", Modifier.weight(1f)) { lastAction = "Menu selected · transport not connected" }
                    Spacer(Modifier.width(100.dp))
                    RemoteKey("EXIT", "", Modifier.weight(1f)) { lastAction = "Exit selected · transport not connected" }
                }
                Spacer(Modifier.height(15.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    RemoteKey("＋\nVOL\n－", "", Modifier.weight(1f).height(142.dp), rounded = 30.dp, fontSize = 22) { lastAction = "Volume control selected · transport not connected" }
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        RemoteKey("LANG", "", Modifier.fillMaxWidth()) { lastAction = "Language selected · transport not connected" }
                        Spacer(Modifier.height(7.dp))
                        RemoteKey("◖)))", "AUDIO", Modifier.fillMaxWidth()) { lastAction = "Audio selected · transport not connected" }
                        Spacer(Modifier.height(7.dp))
                        RemoteKey("REC", "", Modifier.fillMaxWidth()) { lastAction = "Record selected · transport not connected" }
                    }
                    RemoteKey("⌃\nCH\n⌄", "", Modifier.weight(1f).height(142.dp), rounded = 30.dp, fontSize = 22) { lastAction = "Channel control selected · transport not connected" }
                }
                Spacer(Modifier.height(14.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    RemoteKey("▶Ⅱ", "TMS", Modifier.weight(1f)) { lastAction = "TMS selected · transport not connected" }
                    RemoteKey("■", "STOP", Modifier.weight(1f)) { lastAction = "Stop selected · transport not connected" }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    RemoteKey("●", "", Modifier.weight(1f), accent = Color(0xFFC94C55)) { lastAction = "Red key selected · transport not connected" }
                    RemoteKey("◀◀", "REW", Modifier.weight(1f), accent = Color(0xFFE3C344)) { lastAction = "Rewind selected · transport not connected" }
                    RemoteKey("▶▶", "FF", Modifier.weight(1f), accent = Color(0xFF315CCB)) { lastAction = "Fast-forward selected · transport not connected" }
                    RemoteKey("●", "", Modifier.weight(1f), accent = Color(0xFF18A77B)) { lastAction = "Green key selected · transport not connected" }
                }
                Spacer(Modifier.height(26.dp))
                Text("SUN", color = Color(0xFFE5E8E8), fontSize = 38.sp, fontWeight = FontWeight.Black, letterSpacing = (-2).sp)
                Text("D I R E C T", color = Color(0xFFE5E8E8), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Spacer(Modifier.height(10.dp))
                Text("24 × 7 Helpline", color = Letter, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text("☎  76010 12345", color = Letter, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(12.dp))
            Text(lastAction, color = Color(0xFFB9C0C4), fontSize = 11.sp, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text(
                if (hasIrEmitter) "IR HARDWARE DETECTED · COMMAND CODES NOT YET LEARNED"
                else "NO BUILT-IN IR TRANSMITTER DETECTED · IR CANNOT BE SENT FROM THIS PHONE",
                color = if (hasIrEmitter) Color(0xFF8BC9A6) else Color(0xFFFFB66E),
                fontSize = 9.sp,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(10.dp))
            Text("BUTTONS ARE VISUAL ONLY · CONTROL TRANSPORT NOT CONNECTED", color = Color(0xFF81898D), fontSize = 9.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun RemoteKey(
    symbol: String,
    label: String,
    modifier: Modifier = Modifier,
    accent: Color = Key,
    rounded: androidx.compose.ui.unit.Dp = 24.dp,
    fontSize: Int = 15,
    onClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier) {
        if (label.isNotBlank()) {
            Text(label, color = Color(0xFFE0E2E2), fontSize = 10.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
            Spacer(Modifier.height(3.dp))
        }
        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth().heightIn(min = 43.dp).border(2.dp, KeyEdge, RoundedCornerShape(rounded)),
            shape = RoundedCornerShape(rounded),
            colors = ButtonDefaults.buttonColors(containerColor = accent, contentColor = Letter),
            contentPadding = PaddingValues(horizontal = 5.dp, vertical = 7.dp)
        ) {
            Text(symbol, color = Letter, fontSize = fontSize.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, lineHeight = (fontSize + 3).sp)
        }
    }
}
