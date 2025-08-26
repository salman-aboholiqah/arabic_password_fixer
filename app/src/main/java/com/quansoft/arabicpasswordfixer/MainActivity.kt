package com.quansoft.arabicpasswordfixer


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PasswordFixerScreen(
                    onClose = { finish() }
                )
            }
        }
    }
}

// Convert Arabic Unicode string to ASCII by taking the low byte of each character
fun toAscii(arabic: String): String {
    val sb = StringBuilder(arabic.length)
    for (c in arabic) {
        val low = (c.code and 0xFF).toChar()
        sb.append(low)
    }
    return sb.toString()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PasswordFixerScreen(onClose: () -> Unit) {
    var input by remember { mutableStateOf("") }
    var output by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    fun convert() {
        try {
            output = toAscii(input)
            error = null
        } catch (e: Exception) {
            error = e.message
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Arabic Password Fixer") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("النص الأصلي (Arabic / Unicode)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = false,
                minLines = 3,
                maxLines = 6
            )

            Button(onClick = { convert() }, modifier = Modifier.fillMaxWidth()) {
                Text("تحويل (ToAscii)")
            }

            OutlinedTextField(
                value = output,
                onValueChange = { /* read-only */ },
                label = { Text("الناتج") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = false,
                minLines = 3,
                maxLines = 6,
                readOnly = true,
                textStyle = LocalTextStyle.current.copy(fontFamily = FontFamily.Monospace)
            )

            if (error != null) {
                Text(
                    text = "خطأ: $error",
                    color = MaterialTheme.colorScheme.error
                )
            }

            OutlinedButton(onClick = onClose, modifier = Modifier.fillMaxWidth()) {
                Text("إغلاق")
            }
        }
    }
}
