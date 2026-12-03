package com.example.wewq

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wewq.ui.theme.*
import kotlin.random.Random

@Composable
fun Level1Screen() {
    // remember { mutableIntStateOf(0) } означает, что при изменении числа Compose перерисует экран.
    var value by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        InfoPanel(value)

        Spacer(modifier = Modifier.height(24.dp))

        BitGrid(value = value, onBitToggle = { index ->
            // 1 - 0 0 - 1
            value = value xor (1 shl index)
        })

        Spacer(modifier = Modifier.weight(1f))

        // Кнопки управления
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            // Сброс всех битов в 0
            Button(onClick = { value = 0 }, colors = ButtonDefaults.buttonColors(containerColor = AccentButton)) {
                Text("Сброс")
            }
            // Генерация случайного 32-битного числа
            Button(onClick = { value = Random.nextInt() }, colors = ButtonDefaults.buttonColors(containerColor = AccentButton)) {
                Text("Random")
            }
            // Побитовое НЕ (инверсия всех 32 битов)
            Button(onClick = { value = value.inv() }, colors = ButtonDefaults.buttonColors(containerColor = AccentButton)) {
                Text("NOT")
            }
        }
    }
}

// Компонент, показывающий число в трех системах счисления
@Composable
fun InfoPanel(value: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceDark, RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Text("DEC: $value", fontFamily = FontFamily.Monospace, color = TextPrimary, fontSize = 24.sp)
        Text("HEX: ${BitUtils.toHexString(value)}", fontFamily = FontFamily.Monospace, color = TextPrimary, fontSize = 20.sp)
        Text("BIN: ${BitUtils.toBinString(value)}", fontFamily = FontFamily.Monospace, color = TextPrimary, fontSize = 16.sp)
    }
}

@Composable
fun BitGrid(
    value: Int, //число
    onBitToggle: (Int) -> Unit, //колбэк
    readOnly: Boolean = false, //можно нельхя нажим квадрат
    isResult: Boolean = false //зел вкл биты
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Проходим по 4 рядам
        for (row in 0 until 4) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Проходим по 8 колонкам
                for (col in 0 until 8) {
                    // Индекс бита считается с конца (от 31 до 0).
                    val bitIndex = 31 - (row * 8 + col)

                    // сдвигаем, бит младш
                    val isOn = (value shr bitIndex) and 1 == 1

                    // Выбираем цвет квадратика
                    val bgColor = when {
                        isOn && isResult -> BitResult // Включен и это результат (зеленый)
                        isOn -> BitOn                 // Просто включен (циан)
                        else -> BitOff                // Выключен (серый)
                    }

                    // Рисуем квадратик
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(bgColor, RoundedCornerShape(6.dp))
                            // Если не readOnly, добавляем обработчик кликов
                            .then(
                                if (!readOnly) Modifier.clickable { onBitToggle(bitIndex) } else Modifier
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        // Показываем индекс бита мелким шрифтом (для удобства)
                        Text(
                            text = bitIndex.toString(),
                            fontSize = 10.sp,
                            color = if (isOn) Color.Black else Color.Gray
                        )
                    }
                }
            }
        }
    }
}