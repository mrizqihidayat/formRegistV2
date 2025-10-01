package com.example.studikasus3

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(nim: String, nama: String, email: String, kembali: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        Text("Detail Pendaftar", style = MaterialTheme.typography.headlineLarge)

        Spacer(Modifier.height(20.dp))
        Text("NIM   : $nim")
        Text("Nama  : $nama")
        Text("Email : $email")

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = kembali,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Kembali ke Daftar")
        }
    }
}
