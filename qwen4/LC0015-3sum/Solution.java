/*
 * Alternative solution by qwen4-multilingual (LeetCode 15. 3sum).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a9f670effe19rdUjWqDgW2FV (LC15 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // Задача: найти все уникальные тройки [a,b,c] с a+b+c == 0.
        // Идея (O(n^2)): сортируем массив; фиксируем первый элемент i,
        // для оставшейся части ищем пару с суммой -nums[i] двумя указателями
        // (левый от s, правый от e): сумма мала -> сдвигаем s вправо,
        // велика -> сдвигаем e влево, равна -> фиксируем тройку.
        // Дубликаты пропускаем: одинаковые i, а также равные соседние
        // значения s и e после каждого совпадения.
        // Сложность: время O(n^2), память O(1) сверх списка ответа (без учёта сортировки).
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            if (nums[i] > 0) break;                    // минимальный уже > 0 — дальше нет нулей
            if (i > 0 && nums[i] == nums[i - 1]) continue; // пропуск дубликата i
            int s = i + 1, e = n - 1, target = -nums[i];
            while (s < e) {
                int sum = nums[s] + nums[e];
                if (sum == target) {
                    res.add(Arrays.asList(nums[i], nums[s], nums[e]));
                    while (s < e && nums[s] == nums[s + 1]) s++; // пропуск дубликатов
                    while (s < e && nums[e] == nums[e - 1]) e--;
                    s++;
                    e--;
                } else if (sum < target) {
                    s++;
                } else {
                    e--;
                }
            }
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическая схема «сортировка + два указателя» для 3Sum — фиксируем один элемент, для остатка ищем пару с нужной суммой двумя указателями, пропуская дубликаты на каждом уровне.
 * Сложность: время O(n²) (n ≤ 3000 — укладывается), доп. память O(1) без учёта сортировки и ответа.
 * Использована известная стандартная техника из разбора LeetCode 15, без подглядываний в код решения.
 */
