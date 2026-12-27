/*
 * Alternative solution by qwen4-multilingual (LeetCode 231. power-of-two).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76f1dfd9ffeTEa8mpMITu4TPl (LC231 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: определить, является ли число n степенью двойки (231, Easy).
    // Идея битового трюка: у степени двойки в двоичном виде ровно одна
    // единица (1, 10, 100, 1000...). Вычитание 1 инвертирует эту единицу
    // и обнуляет все её правое хвост... правые нули, поэтому n & (n-1) == 0
    // только когда UNITED-единица ровно одна (и n > 0, т.к. 0 и отрицательные не подходят).
    // Сложность: время O(1), память O(1).
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический битовый трюк — у степени двойки ровно один установленный бит, и `n & (n-1)` обнуляет его; проверка `n > 0` отсекает 0 и отрицательные (включая Integer.MIN_VALUE).
 * Сложность: O(1) по времени и памяти, константное число операций.
 * Это известный стандартный приём (из «Programming Pearls» / бинарной арифметики), не подглядывал — просто применил по памяти.
 */
