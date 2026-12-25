package com.example.first

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BranchLogicTest {

    @Test
    fun arshinToMeters_convertsThousandArshins() {
        assertEquals("711.2", BranchLogic.formatNumber(BranchLogic.arshinToMeters(1000.0)))
        assertEquals("0.7112", BranchLogic.formatNumber(BranchLogic.arshinToMeters(1.0)))
    }

    @Test
    fun dayOfWeek_returnsNamesAndError() {
        assertEquals("Понедельник", BranchLogic.dayOfWeek(1))
        assertEquals("Среда", BranchLogic.dayOfWeek(3))
        assertEquals("Воскресенье", BranchLogic.dayOfWeek(7))
        assertTrue(BranchLogic.dayOfWeek(0).startsWith("Ошибка"))
        assertTrue(BranchLogic.dayOfWeek(8).startsWith("Ошибка"))
    }

    @Test
    fun plantByLetter_isCaseInsensitive() {
        assertEquals("это Дуб", BranchLogic.plantByLetter('d'))
        assertEquals("это Дуб", BranchLogic.plantByLetter('D'))
        assertTrue(BranchLogic.plantByLetter('a').startsWith("Это не Дуб"))
    }

    @Test
    fun rhombusArea_supportsTwoMethods() {
        assertEquals("S = a · h = 5 · 4 = 20", BranchLogic.rhombusArea(1, 5.0, 4.0))
        assertEquals("S = (d1 · d2) / 2 = (6 · 8) / 2 = 24", BranchLogic.rhombusArea(2, 6.0, 8.0))
        assertTrue(BranchLogic.rhombusArea(3, 1.0, 1.0).startsWith("Ошибка"))
        assertTrue(BranchLogic.rhombusArea(1, -1.0, 1.0).startsWith("Ошибка"))
    }

    @Test
    fun triangleElements_computesOtherElements() {
        assertTrue(BranchLogic.triangleElements('к', 1.0).contains("гипотенуза c = a·√2 = 1.4142"))
        assertTrue(BranchLogic.triangleElements('г', 2.0).contains("площадь S = c²/4 = 1"))
        assertTrue(BranchLogic.triangleElements('п', 8.0).contains("катет a = √(2S) = 4"))
        assertTrue(BranchLogic.triangleElements('x', 1.0).startsWith("Ошибка"))
    }

    @Test
    fun letterClasses_handleLowercaseAndUppercase() {
        assertEquals("Это гласные буквы", BranchLogic.lowercaseLetterClass('e'))
        assertEquals("Возможно, это согласные буквы", BranchLogic.lowercaseLetterClass('b'))
        assertTrue(BranchLogic.lowercaseLetterClass('A').startsWith("Ошибка"))

        assertEquals("Это согласные буквы", BranchLogic.uppercaseLetterClass('M'))
        assertEquals("Возможно, это гласные буквы", BranchLogic.uppercaseLetterClass('A'))
        assertTrue(BranchLogic.uppercaseLetterClass('m').startsWith("Ошибка"))
    }

    @Test
    fun seasonByNumber_mapsSeasonsAndErrors() {
        assertEquals("Зима", BranchLogic.seasonByNumber(1))
        assertEquals("Весна", BranchLogic.seasonByNumber(2))
        assertEquals("Лето", BranchLogic.seasonByNumber(3))
        assertEquals("Осень", BranchLogic.seasonByNumber(4))
        assertTrue(BranchLogic.seasonByNumber(5).startsWith("Ошибка"))
    }

    @Test
    fun ageMessage_coversAllBranches() {
        assertEquals("Вы слишком молоды!", BranchLogic.ageMessage(18))
        assertEquals("Вы слишком молоды!", BranchLogic.ageMessage(20))
        assertEquals("Поздравляем с повышением!", BranchLogic.ageMessage(40))
        assertEquals("Преподносим вам золотые часы!", BranchLogic.ageMessage(65))
        assertEquals("Вы слишком стары!", BranchLogic.ageMessage(70))
        assertEquals("Продолжайте накапливать опыт!", BranchLogic.ageMessage(25))
    }

    @Test
    fun charType_classifiesCharacters() {
        assertEquals("Это цифра!", BranchLogic.charType('7'))
        assertEquals("Это спец символ!", BranchLogic.charType('&'))
        assertEquals("Это спец символ!", BranchLogic.charType('<'))
        assertEquals("Непредусмотренный вариант!", BranchLogic.charType('x'))
    }

    @Test
    fun meanBySymbol_computesArithmeticAndGeometric() {
        assertEquals("Среднее арифметическое = 2", BranchLogic.meanBySymbol(1.0, 2.0, 3.0, 'a'))
        assertEquals("Среднее геометрическое = 2.8845", BranchLogic.meanBySymbol(2.0, 3.0, 4.0, 'g'))
        assertTrue(BranchLogic.meanBySymbol(1.0, 2.0, 3.0, 'z').startsWith("Ошибка"))
    }
}
