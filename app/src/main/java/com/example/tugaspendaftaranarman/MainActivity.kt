package com.example.tugaspendaftaranarman // <- Udah diganti

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


import com.example.tugaspendaftaranarman.ui.theme.TugaspendaftaranarmanTheme // <- Udah diganti

// 1. data class buat nampung semua data form
data class RegistrationData(
    val nim: String = "",
    val nama: String = "",
    val email: String = "",
    val alamat: String = ""
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // 3. Panggil tema yang bener
            TugaspendaftaranarmanTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RegistrationScreen()
                }
            }
        }
    }
}

@Composable
fun RegistrationScreen() {
    // State-nya jadi satu, lebih rapi
    var formData by remember { mutableStateOf(RegistrationData()) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(id = R.string.form_title),
            style = MaterialTheme.typography.titleLarge
        )

        // Panggil komponen reusable kita
        FormInput(
            value = formData.nim,
            onValueChange = { formData = formData.copy(nim = it) },
            label = stringResource(id = R.string.nim_label)
        )

        FormInput(
            value = formData.nama,
            onValueChange = { formData = formData.copy(nama = it) },
            label = stringResource(id = R.string.name_label)
        )

        FormInput(
            value = formData.email,
            onValueChange = { formData = formData.copy(email = it) },
            label = stringResource(id = R.string.email_label)
        )

        FormInput(
            value = formData.alamat,
            onValueChange = { formData = formData.copy(alamat = it) },
            label = stringResource(id = R.string.address_label)
        )

        Button(
            onClick = { /* Aksi submit bisa ditaro di sini */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(id = R.string.register_button))
        }
    }
}

// 2. Komponen reusable buat TextField
@Composable
fun FormInput(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth()
    )
}


@Preview(showBackground = true)
@Composable
fun RegistrationScreenPreview() {
    TugaspendaftaranarmanTheme {
        RegistrationScreen()
    }
}