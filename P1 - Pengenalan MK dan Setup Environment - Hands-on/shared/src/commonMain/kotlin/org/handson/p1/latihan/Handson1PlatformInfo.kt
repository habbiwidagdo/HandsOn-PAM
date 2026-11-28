package org.handson.p1.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.handson.p1.getPlatform

// Hands-on 1: Expect/Actual — Info Platform
// getPlatformName() sudah didefinisikan lewat expect/actual (lihat Platform.kt
// dan Platform.android.kt / Platform.ios.kt / Platform.desktop.kt).
//
// TODO 1: Panggil getPlatformName() untuk mendapatkan nama platform saat ini
// TODO 2: Kembalikan pesan sapaan yang menyebutkan nama platform tsb,
//         contoh: "Halo dari Android 34!" / "Halo dari Desktop JVM 21!"

fun getGreetingMessage(): String {
    // Kode kamu di sini...
    val platformName = getPlatform()
    val greeting = "Halo Habbi Widagdo (NIM 123140204) dari $platformName"
    return greeting
}

@Composable
fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Expect/Actual")
        Text(getGreetingMessage())
    }
}
