package com.example.studikasus3

import android.app.DatePickerDialog
import android.widget.DatePicker
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.util.*

@Composable
fun DaftarScreen(onSubmit: (String, String, String) -> Unit, kembali: () -> Unit) {
    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var tglLahir by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Form Pendaftaran",
            style = MaterialTheme.typography.headlineLarge,
            color = Color(0xFF1565C0)
        )

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = nim,
            onValueChange = { nim = it },
            label = { Text("NIM") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFBBDEFB),
                unfocusedContainerColor = Color(0xFFE3F2FD)
            )
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama Lengkap") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFBBDEFB),
                unfocusedContainerColor = Color(0xFFE3F2FD)
            )
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFBBDEFB),
                unfocusedContainerColor = Color(0xFFE3F2FD)
            )
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = tglLahir,
            onValueChange = {},
            label = { Text("Tanggal Lahir") },
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFBBDEFB),
                unfocusedContainerColor = Color(0xFFE3F2FD)
            )
        )

        Spacer(Modifier.height(10.dp))

        Button(
            onClick = {
                val c = Calendar.getInstance()
                DatePickerDialog(
                    context,
                    { _: DatePicker, year, month, day ->
                        tglLahir = "%02d-%02d-%04d".format(day, month + 1, year)
                    },
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
                ).show()
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF42A5F5))
        ) {
            Text("Pilih Tanggal Lahir", color = Color.White)
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { onSubmit(nim, nama, email) },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
        ) {
            Text("DAFTAR", color = Color.White)
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = kembali,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
        ) {
            Text("Kembali", color = Color.White)
        }
    }
}
