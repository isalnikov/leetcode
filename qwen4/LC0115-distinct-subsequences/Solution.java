/*
 * Alternative solution by qwen4-multilingual (LeetCode 115. distinct-subsequences).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7823a941ffeb8ZCMKAybPvjwh (LC115 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int numDistinct(String s, String t) {
        // Задача 115: сколько различных подпоследовательностей s равно t.
        // Идея: dp[j] — число способов получить t[0..j) по уже пройденным символам s.
        // Обходим s; для каждого символа обновляем dp[j] справа налево (j = m..1):
        // если s[i] == t[j-1], то dp[j] += dp[j-1] (символ s[i] использован как t[j-1]).
        // Обратный порядок j гарантирует, что dp[j-1] берётся из предыдущей итерации
        // (каждый символ s используется максимум один раз).
        // Итог: O(n*m) время, O(m) память.
        int n = s.length(), m = t.length();
        if (n < m) return 0;
        int[] dp = new int[m + 1];
        dp[0] = 1; // пустая подпоследовательность — один способ
        for (int i = 0; i < n; i++) {
            for (int j = m; j >= 1; j--) {
                if (s.charAt(i) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }
        return dp[m];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическая одномерная задача о подсчёте подпоследовательностей (знаковая динамика из книги по алгоритмам, техника известна, не подглядывал). dp[0]=1 — база; при совпадении символов добавляем числа способов без текущего символа s[i] к числу способов с ним. Идём по j справа налево, чтобы каждый символ s использовался не более одного раза. Сложность: O(n·m) время (до 10^6 операций при длине 1000), O(m) память.
 */
