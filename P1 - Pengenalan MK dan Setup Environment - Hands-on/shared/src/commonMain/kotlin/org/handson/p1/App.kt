package org.handson.p1

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource

import org.handson.p1.latihan.Handson1Screen
import org.handson.p1.latihan.Handson2Screen

import p1_pengenalanmkdansetupenvironment_hands_on.shared.generated.resources.Res
import p1_pengenalanmkdansetupenvironment_hands_on.shared.generated.resources.compose_multiplatform

private enum class Screen(val label: String) {
    Menu("Menu"),
    Latihan1("Latihan 1 - Expect/Actual"),
    Latihan2("Latihan 2 - Counter"),
//    Latihan3("Latihan 3 - Profile Card"),
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf(Screen.Menu) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {


            if (screen != Screen.Menu) {
                Button(onClick = { screen = Screen.Menu }) { Text("< Kembali ke Menu") }
            }
            when (screen) {
                Screen.Menu -> {
                    Text("Hands-on Pertemuan 1")
                    Text("Introduction to Kotlin Multiplatform")
                    Screen.entries.filter { it != Screen.Menu }.forEach { s ->
                        Button(onClick = { screen = s }) { Text(s.label) }
                    }
                }
            Screen.Latihan1 -> Handson1Screen()
            Screen.Latihan2 -> Handson2Screen()
            }
        }
    }
}