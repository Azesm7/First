package com.example.first

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun VariantsScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Задания по вариантам",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
        item { Variant1Card() }
        item { Variant2Card() }
        item { Variant3Card() }
        item { Variant4Card() }
        item { Variant5Card() }
        item { Variant6Card() }
        item { Variant7Card() }
        item { Variant8Card() }
        item { Variant9Card() }
        item { Variant0Card() }
    }
}

@Composable
private fun TaskCard(
    title: String,
    description: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            content()
        }
    }
}

@Composable
private fun ResultText(text: String) {
    if (text.isNotBlank()) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun SingleLineField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier.fillMaxWidth()
    )
}

private fun parseDoubleOrNull(text: String): Double? = text.replace(',', '.').toDoubleOrNull()

@Composable
private fun Variant1Card() {
    var day by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 1. День недели",
        description = "Вывести название дня недели по его номеру (1–7)."
    ) {
        SingleLineField(
            value = day,
            onValueChange = { if (it.length <= 1 && it.all { ch -> ch.isDigit() }) day = it },
            label = "Номер дня недели",
            keyboardType = KeyboardType.Number
        )
        Button(onClick = {
            val number = day.toIntOrNull()
            result = if (number == null) "Введите номер дня" else BranchLogic.dayOfWeek(number)
        }) { Text("Вывести день") }
        ResultText(result)
    }
}

@Composable
private fun Variant2Card() {
    var letter by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 2. Растение «Дуб»",
        description = "Если введена буква d или D — вывести «это Дуб»."
    ) {
        SingleLineField(
            value = letter,
            onValueChange = { letter = it.take(1) },
            label = "Буква"
        )
        Button(onClick = {
            result = if (letter.isEmpty()) "Введите букву" else BranchLogic.plantByLetter(letter[0])
        }) { Text("Проверить") }
        ResultText(result)
    }
}

@Composable
private fun Variant3Card() {
    var method by remember { mutableStateOf("1") }
    var first by remember { mutableStateOf("") }
    var second by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    val firstIsSide = method == "1"

    TaskCard(
        title = "Вариант 3. Площадь ромба",
        description = "Способ 1: S = a·h. Способ 2: S = (d1·d2)/2. Выберите номер способа и введите два значения."
    ) {
        SingleLineField(
            value = method,
            onValueChange = { if (it.length <= 1 && it.all { ch -> ch.isDigit() }) method = it },
            label = "Номер способа (1 или 2)",
            keyboardType = KeyboardType.Number
        )
        SingleLineField(
            value = first,
            onValueChange = { if (it.matches(Regex("^\\d*[.,]?\\d*$"))) first = it },
            label = if (firstIsSide) "Сторона a" else "Диагональ d1",
            keyboardType = KeyboardType.Decimal
        )
        SingleLineField(
            value = second,
            onValueChange = { if (it.matches(Regex("^\\d*[.,]?\\d*$"))) second = it },
            label = if (firstIsSide) "Высота h" else "Диагональ d2",
            keyboardType = KeyboardType.Decimal
        )
        Button(onClick = {
            val m = method.toIntOrNull()
            val a = parseDoubleOrNull(first)
            val b = parseDoubleOrNull(second)
            result = when {
                m == null -> "Введите номер способа"
                a == null || b == null -> "Введите оба числа"
                else -> BranchLogic.rhombusArea(m, a, b)
            }
        }) { Text("Вычислить площадь") }
        ResultText(result)
    }
}

@Composable
private fun Variant4Card() {
    var element by remember { mutableStateOf("") }
    var value by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 4. Элементы равнобедренного прямоугольного треугольника",
        description = "Введите первую букву элемента (к — катет, г — гипотенуза, п — площадь) и его значение — программа найдёт остальные."
    ) {
        SingleLineField(
            value = element,
            onValueChange = { element = it.take(1) },
            label = "Буква элемента (к / г / п)"
        )
        SingleLineField(
            value = value,
            onValueChange = { if (it.matches(Regex("^\\d*[.,]?\\d*$"))) value = it },
            label = "Значение элемента",
            keyboardType = KeyboardType.Decimal
        )
        Button(onClick = {
            val v = parseDoubleOrNull(value)
            result = when {
                element.isEmpty() -> "Введите букву элемента"
                v == null -> "Введите числовое значение"
                else -> BranchLogic.triangleElements(element[0], v)
            }
        }) { Text("Найти остальные элементы") }
        ResultText(result)
    }
}

@Composable
private fun Variant5Card() {
    var letter by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 5. Латинская строчная буква",
        description = "Если символ не латинская строчная буква — сообщение; гласные a, i, e, o, u — «Это гласные буквы»; иначе — «Возможно, это согласные буквы»."
    ) {
        SingleLineField(
            value = letter,
            onValueChange = { letter = it.take(1) },
            label = "Символ"
        )
        Button(onClick = {
            result = if (letter.isEmpty()) "Введите символ" else BranchLogic.lowercaseLetterClass(letter[0])
        }) { Text("Проверить символ") }
        ResultText(result)
    }
}

@Composable
private fun Variant6Card() {
    var number by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 6. Время года",
        description = "1 — зима, 2 — весна, 3 — лето, 4 — осень; иначе — сообщение об ошибке."
    ) {
        SingleLineField(
            value = number,
            onValueChange = { if (it.length <= 1 && it.all { ch -> ch.isDigit() }) number = it },
            label = "Номер времени года",
            keyboardType = KeyboardType.Number
        )
        Button(onClick = {
            val n = number.toIntOrNull()
            result = if (n == null) "Введите номер" else BranchLogic.seasonByNumber(n)
        }) { Text("Вывести время года") }
        ResultText(result)
    }
}

@Composable
private fun Variant7Card() {
    var letter by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 7. Латинская прописная буква",
        description = "Если символ не латинская прописная буква — сообщение; для L, M, K, D — «Это согласные буквы»; иначе — «Возможно, это гласные буквы»."
    ) {
        SingleLineField(
            value = letter,
            onValueChange = { letter = it.take(1) },
            label = "Символ"
        )
        Button(onClick = {
            result = if (letter.isEmpty()) "Введите символ" else BranchLogic.uppercaseLetterClass(letter[0])
        }) { Text("Проверить символ") }
        ResultText(result)
    }
}

@Composable
private fun Variant8Card() {
    var age by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 8. Возраст",
        description = "≤ 20 — «Вы слишком молоды!»; 30, 40, 50, 60 — «Поздравляем с повышением!»; 65 — золотые часы; > 65 — «Вы слишком стары!»; иначе — накапливайте опыт."
    ) {
        SingleLineField(
            value = age,
            onValueChange = { if (it.length <= 3 && it.all { ch -> ch.isDigit() }) age = it },
            label = "Возраст",
            keyboardType = KeyboardType.Number
        )
        Button(onClick = {
            val n = age.toIntOrNull()
            result = if (n == null) "Введите возраст" else BranchLogic.ageMessage(n)
        }) { Text("Проверить возраст") }
        ResultText(result)
    }
}

@Composable
private fun Variant9Card() {
    var letter by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 9. Цифра или спецсимвол",
        description = "Цифра 0–9 — «Это цифра!»; &, #, < — «Это спец символ!»; иначе — «Непредусмотренный вариант!»."
    ) {
        SingleLineField(
            value = letter,
            onValueChange = { letter = it.take(1) },
            label = "Символ"
        )
        Button(onClick = {
            result = if (letter.isEmpty()) "Введите символ" else BranchLogic.charType(letter[0])
        }) { Text("Определить тип") }
        ResultText(result)
    }
}

@Composable
private fun Variant0Card() {
    var first by remember { mutableStateOf("") }
    var second by remember { mutableStateOf("") }
    var third by remember { mutableStateOf("") }
    var symbol by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 0. Среднее трёх чисел",
        description = "Введите три числа и символ: a — среднее арифметическое, g — среднее геометрическое, иначе — сообщение об ошибке."
    ) {
        SingleLineField(
            value = first,
            onValueChange = { if (it.matches(Regex("^-?\\d*[.,]?\\d*$"))) first = it },
            label = "Первое число",
            keyboardType = KeyboardType.Decimal
        )
        SingleLineField(
            value = second,
            onValueChange = { if (it.matches(Regex("^-?\\d*[.,]?\\d*$"))) second = it },
            label = "Второе число",
            keyboardType = KeyboardType.Decimal
        )
        SingleLineField(
            value = third,
            onValueChange = { if (it.matches(Regex("^-?\\d*[.,]?\\d*$"))) third = it },
            label = "Третье число",
            keyboardType = KeyboardType.Decimal
        )
        SingleLineField(
            value = symbol,
            onValueChange = { symbol = it.take(1) },
            label = "Символ (a или g)"
        )
        Button(onClick = {
            val a = parseDoubleOrNull(first)
            val b = parseDoubleOrNull(second)
            val c = parseDoubleOrNull(third)
            result = when {
                a == null || b == null || c == null -> "Введите три числа"
                symbol.isEmpty() -> "Введите символ"
                else -> BranchLogic.meanBySymbol(a, b, c, symbol[0])
            }
        }) { Text("Вычислить") }
        ResultText(result)
    }
}
