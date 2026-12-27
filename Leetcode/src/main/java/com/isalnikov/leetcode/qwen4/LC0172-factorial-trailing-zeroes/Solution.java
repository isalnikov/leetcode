/*
 * Alternative solution by qwen4-multilingual (LeetCode 172. factorial-trailing-zeroes).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d779cf092ffe2H6yLuj1tbPG5v (LC172 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 172: число нулей в конце n!.
    // Идея: нули — это пары (2,5); двоек всегда больше, чем пятёрок,
    // поэтому достаточно посчитать степень пятёрки в n!:
    // n/5 + n/25 + n/125 + ... (каждое слагаемое — числа, делящиеся
    // на 5^k; числа с несколькими пятёрками учитываются ровно столько раз).
    public int trailingZeroes(int n) {
        int count = 0;
        // Пока есть числа, делящиеся на 5^k, добавляем их количество.
        // Делим на 5, а не на 5^k, чтобы избежать переполнения при возведении в степень.
        while (n > 0) {
            n /= 5;
            count += n;
        }
        return count;
    }
    // Сложность: время O(log5 n), память O(1).
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический приём — подсчёт степени пятёрки в n! через сумму n/5 + n/25 + n/125 + ... (итеративное деление на 5). Время O(log₅ n), память O(1). Это известная техника из стандартной задачи LeetCode — ничего не подглядывал, метод хорошо известен. Замечание: в условии опечатка — для n=0 ответ 0 (0! = 1), код возвращает корректный 0.
 */
