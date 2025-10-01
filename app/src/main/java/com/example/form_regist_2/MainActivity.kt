package com.example.studikasus3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*

enum class Screen {
    LOGIN, DAFTAR, DETAIL
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MyApp() }
    }
}

@Composable
fun MyApp() {
    var screenAktif by remember { mutableStateOf(Screen.LOGIN) }

    // data yang dikirim ke detail
    var nimUser by remember { mutableStateOf("") }
    var namaUser by remember { mutableStateOf("") }
    var emailUser by remember { mutableStateOf("") }

    Surface(color = MaterialTheme.colorScheme.background) {
        when (screenAktif) {
            Screen.LOGIN -> LoginScreen(
                onLogin = { /* aksi login */ },
                keDaftar = { screenAktif = Screen.DAFTAR }
            )

            Screen.DAFTAR -> DaftarScreen(
                onSubmit = { nim, nama, email ->
                    nimUser = nim
                    namaUser = nama
                    emailUser = email
                    screenAktif = Screen.DETAIL
                },
                kembali = { screenAktif = Screen.LOGIN }
            )

            Screen.DETAIL -> DetailScreen(
                nim = nimUser,
                nama = namaUser,
                email = emailUser,
                kembali = { screenAktif = Screen.DAFTAR }
            )
        }
    }
}
