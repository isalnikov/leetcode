/*
 * Alternative solution by qwen4-multilingual (LeetCode 137. single-number-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d783fa266ffe1RtXkbAArVt73F (LC137 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int singleNumber(int[] nums) {
        // Задача: все элементы встречаются 3 раза, один — 1 раз.
        // Идея: считаем биты каждой позиции по модулю 3.
        // Два разряда достаточно: 'ones' — биты, учтённые 1 раз;
        // 'twos' — биты, учтённые 2 раза. Третий раз тот же бит
        // сбрасывает и из ones, и из twos (мод 3).
        // В конце в 'ones' останется единственный число, встреченное 1 раз.
        int ones = 0, twos = 0;
        for (int n : nums) {
            ones = (ones ^ n) & ~twos; // добавляем 1-й раз, кроме переполнения до 3
            twos = (twos ^ n) & ~ones; // добавляем 2-й раз, кроме переполнения до 3
        }
        // Сложность: время O(32*n), память O(1).
        return ones;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: посимвольный подсчёт битов по модулю 3 через два регистрa `ones`/`twos` с маскированием — классический известный приём (обобщение XOR на модуль 3).
 * Время: O(32·n), память: O(1).
 * Подглядываний не было; техника стандартная и самая эффективная для этой задачи.
 */
