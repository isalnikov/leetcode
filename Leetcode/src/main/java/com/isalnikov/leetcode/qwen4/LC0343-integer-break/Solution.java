/*
 * Alternative solution by qwen4-multilingual (LeetCode 343. integer-break).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56e2e2dbffeEQicsKIvHRDU4g (LC343 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int integerBreak(int n) {
        // Задача 343: разложить n минимум на два слагаемых
        // и вернуть максимальное произведение этих слагаемых.
        //
        // DP: dp[i] — максимальное произведение для разложения i
        // (в т.ч. без разложения, если i само лучше как часть).
        // Для каждого i перебираем первое слагаемое j (1..i-1),
        // остаток i-j можно оставить как есть (i-j) или разложить дальше (dp[i-j]).
        // Отсюда множители: max(j, dp[j]) * max(i-j, dp[i-j]).
        int[] dp = new int[n + 1];
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            for (int j = 1; j < i; j++) {
                dp[i] = Math.max(dp[i], Math.max(j, dp[j]) * Math.max(i - j, dp[i - j]));
            }
        }
        return dp[n];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический DP — для каждого i перебираем первое слагаемое j, а для каждой части берём max(часть, dp[часть]), т.е. «оставить как есть или дробить дальше». Сложность: время O(n²), память O(n) — при n ≤ 58 мгновенно и гарантированно верно. Приём стандартный,known technique (классическая задача на динамическое программирование), без подглядываний — просто перебор всех разбиений через рекурренту.
 */
