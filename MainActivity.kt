package com.miraz.glorypro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val bg = Color(0xFF050A12)
private val panel = Color(0xFF091321)
private val cyan = Color(0xFF00E5F0)
private val green = Color(0xFF00E59B)
private val pink = Color(0xFFFF4D7D)
private val purple = Color(0xFFB78CFF)
private val gold = Color(0xFFFFD84D)
private val muted = Color(0xFF9AA8BC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MirazApp() }
    }
}

@Composable
fun MirazApp() {
    var running by remember { mutableStateOf(false) }
    var quantity by remember { mutableStateOf("4") }
    var threads by remember { mutableStateOf("4") }
    var server by remember { mutableStateOf("BD") }
    var prefix by remember { mutableStateOf("MIRAZ") }
    var command by remember { mutableStateOf("") }
    var elapsed by remember { mutableIntStateOf(0) }
    var logs by remember { mutableStateOf(listOf(
        "16:56:18  INFO  MIRAZ GLORY PRO initialized",
        "16:56:19  INFO  Demo console ready",
        "16:56:20  WARN  Demo mode: no external account service connected"
    )) }
    val scope = rememberCoroutineScope()
    val scroll = rememberScrollState()

    LaunchedEffect(running) {
        while (running) {
            delay(1000)
            elapsed++
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = bg, surface = panel, primary = cyan,
        secondary = green, onBackground = Color.White, onSurface = Color.White
    )) {
        Column(
            Modifier.fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFF0C1A2B), bg, Color(0xFF100B20))))
                .verticalScroll(scroll)
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                Modifier.fillMaxWidth().border(1.dp, green, RoundedCornerShape(18.dp))
                    .background(panel.copy(alpha = .92f), RoundedCornerShape(18.dp))
                    .padding(13.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("◈  MIRAZ GLORY PRO", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Text("ADVANCED TERMINAL  •  v1.0", color = muted, fontSize = 10.sp)
                }
                Text(if (running) "● RUNNING" else "● READY",
                    color = if (running) green else gold, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }

            Column(Modifier.fillMaxWidth().border(1.dp, cyan, RoundedCornerShape(16.dp))
                .background(Color(0xFF03070D), RoundedCornerShape(16.dp)).padding(12.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("● ● ●   LIVE CONSOLE", color = muted, fontFamily = FontFamily.Monospace, fontSize = 12.sp)
                    Text(if (running) "ONLINE" else "IDLE", color = green, fontSize = 12.sp)
                }
                HorizontalDivider(Modifier.padding(vertical = 10.dp), color = cyan.copy(alpha = .65f))
                Text("⚡ M I R A Z   S Q U A D   E N G I N E", color = gold, fontFamily = FontFamily.Monospace, fontSize = 12.sp)
                Text("› Account workflow • Local demo • BR setup preview", color = purple, fontFamily = FontFamily.Monospace, fontSize = 11.sp)
                Spacer(Modifier.height(12.dp))
                Text("SERVER  : $server     MODE : DEMO ONLY", color = green, fontFamily = FontFamily.Monospace, fontSize = 12.sp)
                Text("ENGINE  : local workflow simulator", color = Color.White, fontFamily = FontFamily.Monospace, fontSize = 11.sp)
                Text("THREADS : $threads     TIMER : ${elapsed}s", color = cyan, fontFamily = FontFamily.Monospace, fontSize = 11.sp)
                HorizontalDivider(Modifier.padding(vertical = 10.dp), color = purple.copy(alpha = .7f))
                logs.takeLast(24).forEach { line ->
                    Text(line, color = when {
                        "WARN" in line -> gold
                        "OK" in line -> green
                        "ERROR" in line -> pink
                        else -> Color(0xFFD2D9E5)
                    }, fontFamily = FontFamily.Monospace, fontSize = 10.sp, lineHeight = 15.sp)
                }
                LaunchedEffect(logs.size) { scroll.animateScrollTo(scroll.maxValue) }
            }

            Panel(title = "WORKFLOW SETTINGS") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Field("Quantity", quantity, { quantity = it }, Modifier.weight(1f))
                    Field("Threads", threads, { threads = it }, Modifier.weight(1f))
                }
                Spacer(Modifier.height(8.dp))
                Field("Name prefix", prefix, { prefix = it }, Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Server", color = muted, modifier = Modifier.weight(1f))
                    FilterChip(selected = server == "BD", onClick = { server = "BD" }, label = { Text("BD") })
                    Spacer(Modifier.width(8.dp))
                    FilterChip(selected = server == "IND", onClick = { server = "IND" }, label = { Text("IND") })
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ActionButton("▶ START", green, Modifier.weight(1f)) {
                    if (!running) {
                        running = true
                        elapsed = 0
                        logs = logs + "16:56:21  INFO  Local demo workflow started"
                        logs = logs + "16:56:21  INFO  Requested demo jobs: ${quantity.toIntOrNull() ?: 4}"
                        logs = logs + "16:56:22  WARN  No real guest accounts are created in demo mode"
                    }
                }
                ActionButton("■ STOP", pink, Modifier.weight(1f)) {
                    running = false
                    logs = logs + "16:56:23  INFO  Workflow stopped by user"
                }
                ActionButton("↻ RESET", cyan, Modifier.weight(1f)) {
                    running = false
                    elapsed = 0
                    logs = listOf("16:56:18  INFO  Console reset", "16:56:19  INFO  Demo mode ready")
                }
            }

            Row(Modifier.fillMaxWidth().border(1.dp, cyan, RoundedCornerShape(14.dp))
                .background(panel, RoundedCornerShape(14.dp)).padding(10.dp),
                verticalAlignment = Alignment.CenterVertically) {
                BasicTextField(
                    value = command, onValueChange = { command = it },
                    modifier = Modifier.weight(1f).padding(8.dp),
                    textStyle = androidx.compose.ui.text.TextStyle(color = Color.White, fontSize = 14.sp, fontFamily = FontFamily.Monospace),
                    decorationBox = { inner -> if (command.isEmpty()) Text("› Enter command (help / status / clear)", color = muted); inner() }
                )
                Button(onClick = {
                    val c = command.trim().lowercase()
                    logs = when (c) {
                        "help" -> logs + "HELP  Commands: help, status, clear"
                        "status" -> logs + "STATUS  ${if (running) "RUNNING" else "IDLE"} • DEMO MODE"
                        "clear" -> listOf("16:56:30  INFO  Console cleared")
                        "" -> logs
                        else -> logs + "WARN  Unknown local command: $c"
                    }
                    command = ""
                }, colors = ButtonDefaults.buttonColors(containerColor = cyan, contentColor = bg)) { Text("➤") }
            }
            Text("DEMO BUILD • No Garena login, account creation, anti-bot bypass, or remote API calls.",
                color = muted, fontSize = 10.sp, lineHeight = 14.sp)
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun Panel(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth().border(1.dp, purple, RoundedCornerShape(14.dp))
        .background(panel.copy(alpha = .96f), RoundedCornerShape(14.dp)).padding(12.dp)) {
        Text(title, color = purple, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        Spacer(Modifier.height(10.dp))
        content()
    }
}

@Composable
private fun Field(label: String, value: String, change: (String) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier) {
        Text(label, color = muted, fontSize = 11.sp)
        OutlinedTextField(value, change, singleLine = true, modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                focusedBorderColor = cyan, unfocusedBorderColor = muted,
                cursorColor = cyan
            ))
    }
}

@Composable
private fun ActionButton(label: String, color: Color, modifier: Modifier, click: () -> Unit) {
    OutlinedButton(onClick = click, modifier = modifier.height(48.dp),
        border = androidx.compose.foundation.BorderStroke(1.5.dp, color),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = color),
        contentPadding = PaddingValues(horizontal = 4.dp)) {
        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}
