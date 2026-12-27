/*
 * Alternative solution by qwen4-multilingual (LeetCode 258. add-digits).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d767c94cdffeZkYGl6Pr1C7ChG (LC258 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 258 "Add Digits": по ненулевому числу num многократно
    // складывать его цифры, пока не останется одна цифра, вернуть её.
    //
    // Идея — цифровой корень (digital root). Ключевой факт арифметики:
    // число сравнимо со своей суммой цифр по модулю 9, т.е. num ≡ сумма
    // цифр (mod 9). Поэтому многократное суммирование цифр не меняет
    // остаток по 9, и результат — это просто цифровой корень:
    //   0 -> 0, иначе 1 + (num - 1) % 9.
    //
    // Сложность: O(1) время, O(1) память (без цикла и деления "в лоб").
    public int addDigits(int num) {
        return num == 0 ? 0 : 1 + (num - 1) % 9;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме: использован известный приём — цифровой корень через сравнимость по модулю 9 (число ≡ сумме своих цифр mod 9). Формула `num == 0 ? 0 : 1 + (num - 1) % 9` корректна для всего диапазона `0 <= num <= 2^31-1` без переполнения. Сложность: O(1) время и O(1) память. Приёмwell-известен, не подглядывал в решения — стандартная олимпиадная математика.
 */
