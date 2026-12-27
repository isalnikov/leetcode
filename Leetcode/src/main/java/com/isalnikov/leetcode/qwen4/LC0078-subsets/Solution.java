/*
 * Alternative solution by qwen4-multilingual (LeetCode 78. subsets).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a1f2d36ffeRX7NuFcn9CWZCH (LC78 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 78: подмножества (булеан) массива различных чисел.
// Идея битовой маски: каждое подмножество ↔ число от 0 до 2^n-1;
// i-й бит маски = взят ли nums[i]. Все маски дают все 2^n подмножеств
// без дубликатов, т.к. элементы различны.
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>(1 << n);
        // Перебираем все маски: бит i включаем nums[i], если он установлен.
        for (int mask = 0; mask < (1 << n); mask++) {
            List<Integer> subset = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    subset.add(nums[i]);
                }
            }
            res.add(subset);
        }
        // Сложность: время O(n * 2^n), память O(n * 2^n) (вывод).
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический битовый перебор: для каждой маски 0..2ⁿ−1 добавляем элемент, если его бит установлен. Время и память O(n·2ⁿ), что оптимально — нужно вывести 2ⁿ подмножеств. Это известная стандартная техника (полный перебор битов), без подглядываний; альтернатива — итеративное расширение или рекурсия, но маски короче и без рекурсии.
 */
