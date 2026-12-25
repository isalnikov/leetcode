/*
 * Alternative solution by qwen4-multilingual (LeetCode 128. longest-consecutive-sequence).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d784f0d51ffe59Y6gDcyz8Uz7b (LC128 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {
        // Задача 128: найти длину самой длинной последовательности
        // подряд идущих чисел в несортированном массиве (дубликаты возможны).
        //
        // Идея: кладём все числа в HashSet (O(1) поиск).
        // Ключевой инсайт: последовательность начинается с x, у которого
        // x-1 НЕ лежит в множестве. Таких «начал» мало, и каждую идём
        // только вверх (x, x+1, x+2, ...), пока следующий элемент есть в set.
        // Каждый элемент обходится максимум один раз → O(n), а не O(n²) как
        // при наивном «для каждого ищем цепочку».
        Set<Integer> set = new HashSet<>();
        for (int x : nums) set.add(x);

        int best = 0;
        for (int x : set) {
            if (!set.contains(x - 1)) { // x — начало последовательности
                int len = 1;
                while (set.contains(x + len)) len++;
                best = Math.max(best, len);
            }
        }
        // Сложность: время O(n), память O(n).
        return best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: все числа в HashSet, ищем только «начала» последовательностей (x-1 отсутствует в set) и идём вверх по цепочке.
 * Каждый элемент посещается максимум один раз, поэтому время O(n), память O(n).
 * Это известный стандартный приём (one-pass scan over set starts) — классическое решение задачи, без подсказок и списывания.
 */
