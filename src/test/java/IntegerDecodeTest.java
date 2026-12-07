import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IntegerDecodeTest {

    // 1. Пустая строка
    @Test
    void testEmptyString() {
        assertThrows(NumberFormatException.class,
                () -> Integer.decode(""));
    }

    // 2. Обычное положительное число
    @Test
    void testDecimalNumber() {
        assertEquals(123, Integer.decode("123"));
    }

    // 3. Отрицательное число
    @Test
    void testNegativeNumber() {
        assertEquals(-123, Integer.decode("-123"));
    }

    // 4. Явный положительный знак
    @Test
    void testPositiveSign() {
        assertEquals(123, Integer.decode("+123"));
    }

    // 5. Шестнадцатеричная система: 0x
    @Test
    void testHexadecimalLowercase() {
        assertEquals(255, Integer.decode("0xFF"));
    }

    // 6. Шестнадцатеричная система: 0X
    @Test
    void testHexadecimalUppercase() {
        assertEquals(255, Integer.decode("0XFF"));
    }

    // 7. Шестнадцатеричная система: #
    @Test
    void testHexadecimalHash() {
        assertEquals(255, Integer.decode("#FF"));
    }

    // 8. Отрицательное шестнадцатеричное число
    @Test
    void testNegativeHexadecimal() {
        assertEquals(-255, Integer.decode("-0xFF"));
    }

    // 9. Восьмеричная система
    @Test
    void testOctalNumber() {
        assertEquals(63, Integer.decode("077"));
    }

    // 10. Ноль: ведущий ноль без дополнительных цифр
    @Test
    void testZero() {
        assertEquals(0, Integer.decode("0"));
    }

    // 11. Неправильное положение минуса
    @Test
    void testMinusInWrongPosition() {
        assertThrows(NumberFormatException.class,
                () -> Integer.decode("0x-FF"));
    }

    // 12. Неправильное положение плюса
    @Test
    void testPlusInWrongPosition() {
        assertThrows(NumberFormatException.class,
                () -> Integer.decode("0x+FF"));
    }

    // 13. Обработка минимального значения Integer
    @Test
    void testIntegerMinValue() {
        assertEquals(Integer.MIN_VALUE,
                Integer.decode("-2147483648"));
    }

    // 14. Некорректная строка: обработка исключения
    @Test
    void testInvalidNumber() {
        assertThrows(NumberFormatException.class,
                () -> Integer.decode("ABC"));
    }

    // 15. Переполнение положительного значения
    @Test
    void testOverflow() {
        assertThrows(NumberFormatException.class,
                () -> Integer.decode("2147483648"));
    }
}
