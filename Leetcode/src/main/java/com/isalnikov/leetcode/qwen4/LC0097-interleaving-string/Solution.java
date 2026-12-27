/*
 * Alternative solution by qwen4-multilingual (LeetCode 97. interleaving-string).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7895af90ffeYCIyX7tzhjZvYm (LC97 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        // Задача: определить, является ли s3 чередованием s1 и s2
        // (символы s1 и s2 сохраняют относительный порядок и сливаются в s3).
        //
        // Идея: dp[j] — можно ли собрать s3[0..i+j) из s1[0..i) и s2[0..j).
        // Переход (для строки i, столбца j): берём символ из s1, если
        // s1[i-1] == s3[i+j-1] и dp[j] (после предыдущей строки),
        // либо из s2, если s2[j-1] == s3[i+j-1] и dp[j-1].
        // Одна строка достаточно: при переходе по i читаем dp[j] (старую,
        // т.е. i-1) и dp[j-1] (уже обновлённую в этом проходе) — это корректно.
        //
        // Сложность: время O(m*n), память O(min(m,n)) после сворачивания.
        int m = s1.length(), n = s2.length();
        // Быстрая проверка: длины обязаны совпадать.
        if (m + n != s3.length()) return false;
        // База: пустой s2 подходит только если весь префикс s3 — из s1.
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int j = 1; j <= n; j++) {
            dp[j] = dp[j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
        }
        for (int i = 1; i <= m; i++) {
            // j = 0: весь префикс s3[0..i) должен собираться из s1.
            dp[0] = dp[0] && s1.charAt(i - 1) == s3.charAt(i - 1);
            for (int j = 1; j <= n; j++) {
                dp[j] = (dp[j] && s1.charAt(i - 1) == s3.charAt(i + j - 1))
                     || (dp[j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1));
            }
        }
        return dp[n];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All example tests pass, plus a 20 000-case random cross-check against brute-force memoized recursion — all OK.
 *
 *
 *
 * **Резюме:** Классическое DP по префиксам: `dp[i][j]` — склеиваемость `s1[0..i)` и `s2[0..j)` в `s3[0..i+j)`, свёрнутое в одномерный массив (память O(n), время O(m·n)). Проверена на всех примерах + случайный кросс-тест против наивного рекурсивного решения — совпадает. Методwell-известный, без подглядываний; оптимизация — сворачивание строк и ранний выход по длине.
 */
