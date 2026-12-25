package com.example.first

import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.math.cbrt
import kotlin.math.sqrt

/**
 * Чистая логика приложения First: конвертер аршин → метры (пример)
 * и все 10 вариантов задания на условные операторы if / when.
 */
object BranchLogic {

    const val METERS_IN_ARSHIN = 0.7112

    /** Форматирует число без лишних нулей: 711.20 -> "711.2", 0.7112 -> "0.7112". */
    fun formatNumber(value: Double): String =
        BigDecimal.valueOf(value)
            .setScale(4, RoundingMode.HALF_UP)
            .stripTrailingZeros()
            .toPlainString()

    /** Пример из лабораторной: перевод аршин в метры. */
    fun arshinToMeters(arshins: Double): Double = arshins * METERS_IN_ARSHIN

    /** Вариант 1. Название дня недели по номеру. */
    fun dayOfWeek(day: Int): String = when (day) {
        1 -> "Понедельник"
        2 -> "Вторник"
        3 -> "Среда"
        4 -> "Четверг"
        5 -> "Пятница"
        6 -> "Суббота"
        7 -> "Воскресенье"
        else -> "Ошибка: введите номер дня недели от 1 до 7"
    }

    /** Вариант 2. Растение «это Дуб» при букве d/D, иначе сообщение. */
    fun plantByLetter(letter: Char): String {
        val lower = letter.lowercaseChar()
        return when (lower) {
            'd' -> "это Дуб"
            else -> "Это не Дуб: введена буква «$letter»"
        }
    }

    /** Вариант 3. Площадь ромба по номеру способа: 1 — S = a·h, 2 — S = (d1·d2)/2. */
    fun rhombusArea(method: Int, first: Double, second: Double): String = when (method) {
        1 -> {
            if (first <= 0.0 || second <= 0.0) {
                "Ошибка: сторона и высота должны быть положительными"
            } else {
                val area = first * second
                "S = a · h = ${formatNumber(first)} · ${formatNumber(second)} = ${formatNumber(area)}"
            }
        }
        2 -> {
            if (first <= 0.0 || second <= 0.0) {
                "Ошибка: диагонали должны быть положительными"
            } else {
                val area = first * second / 2.0
                "S = (d1 · d2) / 2 = (${formatNumber(first)} · ${formatNumber(second)}) / 2 = ${formatNumber(area)}"
            }
        }
        else -> "Ошибка: номер способа должен быть 1 или 2"
    }

    /**
     * Вариант 4. Прямоугольный равнобедренный треугольник: катет a, гипотенуза c, площадь S.
     * Вводится первая буква элемента (к/г/п; также поддерживаются a/c/s) и его значение.
     */
    fun triangleElements(letter: Char, value: Double): String {
        if (value <= 0.0) return "Ошибка: значение должно быть положительным"
        return when (letter.lowercaseChar()) {
            'к', 'a' -> {
                val leg = value
                val hypotenuse = leg * sqrt(2.0)
                val area = leg * leg / 2.0
                "катет a = ${formatNumber(leg)}; гипотенуза c = a·√2 = ${formatNumber(hypotenuse)}; площадь S = a²/2 = ${formatNumber(area)}"
            }
            'г', 'c' -> {
                val hypotenuse = value
                val leg = hypotenuse / sqrt(2.0)
                val area = hypotenuse * hypotenuse / 4.0
                "гипотенуза c = ${formatNumber(hypotenuse)}; катет a = c/√2 = ${formatNumber(leg)}; площадь S = c²/4 = ${formatNumber(area)}"
            }
            'п', 's' -> {
                val area = value
                val leg = sqrt(2.0 * area)
                val hypotenuse = 2.0 * sqrt(area)
                "площадь S = ${formatNumber(area)}; катет a = √(2S) = ${formatNumber(leg)}; гипотенуза c = 2√S = ${formatNumber(hypotenuse)}"
            }
            else -> "Ошибка: введите первую букву элемента: к (катет), г (гипотенуза) или п (площадь)"
        }
    }

    /** Вариант 5. Классификация латинской строчной буквы. */
    fun lowercaseLetterClass(letter: Char): String = when {
        letter !in 'a'..'z' -> "Ошибка: символ не является латинской строчной буквой"
        letter in "aeiou" -> "Это гласные буквы"
        else -> "Возможно, это согласные буквы"
    }

    /** Вариант 6. Время года по номеру. */
    fun seasonByNumber(number: Int): String = when (number) {
        1 -> "Зима"
        2 -> "Весна"
        3 -> "Лето"
        4 -> "Осень"
        else -> "Ошибка: введите число от 1 до 4"
    }

    /** Вариант 7. Классификация латинской прописной буквы. */
    fun uppercaseLetterClass(letter: Char): String = when {
        letter !in 'A'..'Z' -> "Ошибка: символ не является латинской прописной буквой"
        letter in "LMKD" -> "Это согласные буквы"
        else -> "Возможно, это гласные буквы"
    }

    /** Вариант 8. Сообщение по возрасту. */
    fun ageMessage(age: Int): String = when {
        age <= 20 -> "Вы слишком молоды!"
        age == 30 || age == 40 || age == 50 || age == 60 -> "Поздравляем с повышением!"
        age == 65 -> "Преподносим вам золотые часы!"
        age > 65 -> "Вы слишком стары!"
        else -> "Продолжайте накапливать опыт!"
    }

    /** Вариант 9. Цифра, спецсимвол или непредусмотренный вариант. */
    fun charType(letter: Char): String = when {
        letter.isDigit() -> "Это цифра!"
        letter in "&#<" -> "Это спец символ!"
        else -> "Непредусмотренный вариант!"
    }

    /** Вариант 0. Среднее арифметическое (a) или геометрическое (g) трёх чисел. */
    fun meanBySymbol(a: Double, b: Double, c: Double, symbol: Char): String = when (symbol) {
        'a' -> "Среднее арифметическое = ${formatNumber((a + b + c) / 3.0)}"
        'g' -> {
            val product = a * b * c
            if (product < 0.0) {
                "Ошибка: геометрическое среднее не определено для отрицательного произведения"
            } else {
                val geometric = cbrt(product)
                "Среднее геометрическое = ${formatNumber(geometric)}"
            }
        }
        else -> "Ошибка: символ должен быть a или g"
    }

}
