package com.example.tugas03_halamanregistrasi

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun Hal2Screen(
    nim: String,
    nama: String,
    email: String,
    tglLahir: String,
    alamat: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Data Registrasi", fontSize = 26.sp)
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "NIM : $nim", fontSize = 18.sp)
        Text(text = "Nama : $nama", fontSize = 18.sp)
        Text(text = "Email : $email", fontSize = 18.sp)
        Text(text = "Tanggal Lahir : $tglLahir", fontSize = 18.sp)
        Text(text = "Alamat : $alamat", fontSize = 18.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHal2() {
    Hal2Screen("235150407111000", "Sonia", "sonia@gmail.com", "01-01-2003", "Sumatra Barat")
}