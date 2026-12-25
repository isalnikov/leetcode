/*
 * Alternative solution by qwen4-multilingual (LeetCode 38. count-and-say).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a75181dffe0tpStXPeUxNTtG (LC38 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // LeetCode 38: "Count and Say" (Считай и говори).
    // Дано: countAndSay(1) = "1"; countAndSay(n) — run-length кодирование
    // строки countAndSay(n-1): каждая группа одинаковых цифр заменяется
    // парой «количество + сама цифра» (например, "11" -> "21").
    //
    // Идея (итеративная): строим последовательность снизу вверх.
    // Начинаем с "1" и n-1 раз применяем RLE-шаг: идём по строке,
    // считаем длину каждой серии одинаковых символов и добавляем
    // в результат длину, затем символ.
    //
    // Сложность: время O(2^n) (длина строки растёт экспоненциально,
    // но для n <= 30 это лишь тысячи символов), память O(2^n) на строку.
    public String countAndSay(int n) {
        String s = "1"; // базовый случай: первая строка последовательности
        for (int i = 1; i < n; i++) { // n-1 RLE-шагов
            StringBuilder sb = new StringBuilder();
            int j = 0;
            while (j < s.length()) {
                int k = j;
                // ищем конец текущей серии одинаковых символов
                while (k < s.length() && s.charAt(k) == s.charAt(j)) {
                    k++;
                }
                sb.append(k - j);      // сколько раз повторился символ
                sb.append(s.charAt(j)); // сам символ
                j = k;                  // переходим к следующей серии
            }
            s = sb.toString();
        }
        return s;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: итеративное построение последовательности от "1", n−1 раз применяя run-length кодирование (счёт серий одинаковых цифр).
 * - Сложность: время и память O(2^n) — длина строки растёт экспоненциально; при n ≤ 30 это быстро.
 * - Использовал известную технику RLE-кодирования, ничего не подглядывал — стандартное решение.
 */
