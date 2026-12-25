/*
 * Alternative solution by qwen4-multilingual (LeetCode 279. perfect-squares).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d579212feffebsy0LtuIu25Ftl (LC279 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 279: найти минимальное количество точных квадратов (1,4,9,16,...),
    // в сумме дающих n.
    //
    // Идея (классическая DP, аналог «монеток с бесконечным запасом»):
    // dp[i] — минимальное число слагаемых-квадратов, дающих сумму i.
    // dp[0] = 0; для каждого i перебираем все j*j <= i:
    // dp[i] = min(dp[i], dp[i - j*j] + 1).
    //
    // Сложность: время O(n * sqrt(n)), память O(n).
    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            dp[i] = Integer.MAX_VALUE;
            for (int j = 1; j * j <= i; j++) {
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }
        return dp[n];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: нисходящая/восходящая динамическая программировка по аналогии с задачей о монетах — `dp[i] = min(dp[i - j*j]) + 1` для всех `j*j <= i`.
 * - Сложность: время O(n·√n) при n ≤ 10⁴ (быстро), память O(n).
 * - Использована известная стандартная техника DP, без подглядывания; альтернатива — теорема Лежандра (три квадратa) с проверкой через деление на 4 и mod 8, но DP универсальнее и достаточно эффективен.
 */
