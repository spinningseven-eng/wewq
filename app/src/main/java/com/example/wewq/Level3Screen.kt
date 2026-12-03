package com.example.wewq

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.wewq.ui.theme.AccentButton

@Composable
fun Level3Screen() {
    // Два числа
    var valA by remember { mutableIntStateOf(0) }
    var valB by remember { mutableIntStateOf(0) }

    // Выбранная операция: 0 = AND, 1 = OR, 2 = XOR
    var operation by remember { mutableIntStateOf(0) }
    val ops = listOf("AND", "OR", "XOR")

    // ВЫЧИСЛЕНИЕ РЕЗУЛЬТАТА:
    // Мы не храним результат в переменной, а вычисляем его "на лету" при каждой перерисовке.
    val result = when (operation) {
        0 -> valA and valB
        1 -> valA or valB
        else -> valA xor valB
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Переключатель операций (SegmentedButton)
        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            ops.forEachIndexed { index, name ->
                SegmentedButton(
                    selected = operation == index,
                    onClick = { operation = index },
                    shape = SegmentedButtonDefaults.itemShape(index = index, count = ops.size)
                ) {
                    Text(name)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Число A (DEC: $valA)", color = MaterialTheme.colorScheme.onBackground)
        BitGrid(value = valA, onBitToggle = { valA = valA xor (1 shl it) })

        Spacer(modifier = Modifier.height(16.dp))

        Text("Число B (DEC: $valB)", color = MaterialTheme.colorScheme.onBackground)
        BitGrid(value = valB, onBitToggle = { valB = valB xor (1 shl it) })

        Spacer(modifier = Modifier.height(16.dp))

        Text("Результат", color = MaterialTheme.colorScheme.onBackground)
        BitGrid(value = result, onBitToggle = {}, readOnly = true, isResult = true)

        Spacer(modifier = Modifier.weight(1f))

        Button(onClick = { valA = 0; valB = 0 }, colors = ButtonDefaults.buttonColors(containerColor = AccentButton)) {
            Text("Очистить всё")
        }
    }
}