package com.example.wewq

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.wewq.ui.theme.*

@Composable
fun Level2Screen() {
    // Число, с которым работаем
    var value by remember { mutableIntStateOf(0) }

    // Текст, который вводит пользователь
    var inputText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Поле ввода числа в десятичном виде
        OutlinedTextField(
            value = inputText,
            onValueChange = { text ->
                inputText = text.filter { it.isDigit() || it == '-' }
                inputText.toIntOrNull()?.let { value = it }
            },
            label = { Text("Введите число (DEC)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Показываем DEC, HEX, BIN
        InfoPanel(value)

        Spacer(modifier = Modifier.height(16.dp))

        BitGrid(value = value, onBitToggle = {}, readOnly = true)

        Spacer(modifier = Modifier.weight(1f))

        // Кнопки сдвигов
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {

            Button(onClick = { value = value shl 1 }, colors = ButtonDefaults.buttonColors(containerColor = AccentButton)) {
                Text("<< (x2)")
            }

            Button(onClick = { value = value shr 1 }, colors = ButtonDefaults.buttonColors(containerColor = AccentButton)) {
                Text(">> (/2)")
            }

            Button(onClick = { value = value ushr 1 }, colors = ButtonDefaults.buttonColors(containerColor = AccentButton)) {
                Text(">>>")
            }
        }
    }
}