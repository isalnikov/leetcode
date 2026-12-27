/*
 * Alternative solution by qwen4-multilingual (LeetCode 368. largest-divisible-subset).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56ce6ffbffePabaQ5Kpr0ohJB (LC368 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 368: наибольший делимый подмножество.
// Идея: сортируем nums — тогда для делимости достаточно проверять пары j < i (т.к. a < b).
// Это LIS-подобный DP: dp[i] — длина наибольшей цепи, оканчивающейся в nums[i],
// prev[i] — индекс предыдущего элемента цепи (восстановление через backtracking).
class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);                    // после сортировки делимость только j < i
        int n = nums.length;
        int[] dp = new int[n];                // dp[i] = длина цепи, оканчивающейся в i
        int[] prev = new int[n];              // prev[i] = индекс предка для восстановления
        Arrays.fill(dp, 1);                   // минимальная цепь — сам элемент
        Arrays.fill(prev, -1);
        int bestIdx = 0;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                // если nums[j] делит nums[i] и цепь через j длиннее — продлеваем
                if (nums[i] % nums[j] == 0 && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (dp[i] > dp[bestIdx]) bestIdx = i;   // запоминаем конец самой длинной цепи
        }
        // Восстановление ответа по цепочке prev от лучшего индекса
        List<Integer> res = new ArrayList<>();
        int idx = bestIdx;
        while (idx >= 0) {
            res.add(nums[idx]);
            idx = prev[idx];
        }
        Collections.reverse(res);
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический DP как для задачи «наибольшая возрастающая подпоследовательность», только условие `dp[j]+1 > dp[i]` дополняется проверкой `nums[i] % nums[j] == 0`. Сортировка гарантирует, что делитель всегда стоит раньше делимого, поэтому достаточно одного прохода пар j < i. Сложность: время O(n²), память O(n). Восстановление ответа — по массиву `prev` с разворотом. Приёмwell-известный, без подглядываний; реализация точная по ТЗ.
 */
