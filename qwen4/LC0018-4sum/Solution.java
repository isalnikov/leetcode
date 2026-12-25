/*
 * Alternative solution by qwen4-multilingual (LeetCode 18. 4sum).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a99a347fferzMqxCpDIo9JUS (LC18 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// LeetCode 18 — «4Sum»: найти все уникальные четвёрки индексов, сумма которых равна target.
// Идея: сортировка + два вложенных цикла (фиксируем первые два числа) + два указателя
// для оставшихся двух. Дубликаты на каждом уровне пропускаем, чтобы ответ был без повторов.
// long используется, т.к. сумма четырёх чисел (до 4 * 1e9) не помещается в int.
// Сложность: время O(n^3), память O(1) без учёта выхода.
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < n - 3; i++) {
            // пропуск дубликатов первого числа
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int j = i + 1; j < n - 2; j++) {
                // пропуск дубликатов второго числа
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        res.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        // пропуск дубликатов третьего и четвёртого чисел
                        while (left < right && nums[left] == nums[left + 1]) left++;
                        while (left < right && nums[right] == nums[right - 1]) right--;
                        left++;
                        right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический паттерн «сортировка + два вложенных цикла + два указателя» (как в задаче про 3Sum), дубликаты отсекаются на всех четырёх уровнях. Сложность — O(n³) по времени, O(1) дополнительной памяти. Сумма считается в `long`, чтобы избежать переполнения при 4 × 1e9. Никаких подглядываний — стандартная техника для 4Sum.
 */
