package com.example.tugas03_halamanregistrasi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.tugas03_halamanregistrasi.ui.theme.Tugas03_HalamanRegistrasiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Tugas03_HalamanRegistrasiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Hal1Screen(
                        modifier = Modifier.padding(innerPadding),
                        onDaftarClick = { nim, nama, email, tglLahir, alamat ->
                            println("DAFTAR clicked: $nim, $nama, $email, $tglLahir, $alamat")
                        }
                    )
                }

            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Tugas03_HalamanRegistrasiTheme {
        Greeting("Android")
    }
}