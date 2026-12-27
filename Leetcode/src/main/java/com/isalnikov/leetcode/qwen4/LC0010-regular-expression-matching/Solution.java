/*
 * Alternative solution by qwen4-multilingual (LeetCode 10. regular-expression-matching).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7aa34d33ffe52EIpEzavCiH2J (LC10 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: проверить, покрывает ли паттерн p всю строку s.
    // '.' — любой один символ; '*' — ноль или более копий ПРЕДЫДУЩЕГО элемента.
    //
    // Идея ДП: dp[i][j] — верно ли, что s[0..i) полностью совпадает с p[0..j).
    //   1) Пустая s (i=0): подходит только паттерн вида "x*y*z*" —
    //      dp[0][j] = (p[j-1]=='*' && dp[0][j-2]).
    //   2) Если p[j-1] == '*': элемент p[j-2] применяется 0 или более раз:
    //      - пропуск "X*" целиком:            dp[i][j-2];
    //      - съесть один символ s[i-1] (если X совпадает с s[i-1] или X=='.'):
    //                                         dp[i-1][j]  (звёздочка "продолжается").
    //   3) Обычный символ: dp[i][j] = (p[j-1]=='.' || p[j-1]==s[i-1]) && dp[i-1][j-1].
    //
    // Сложность: время O(m*n), память O(m*n), где m=|s|, n=|p|.
    public boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        // База: пустая строка и паттерн-хвост ".*.*..."
        for (int j = 2; j <= n; j++) {
            if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 2];
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char pc = p.charAt(j - 1);
                if (pc == '*') {
                    // Ноль копий: пропускаем "X*"; либо одна копия: совпадение X с s[i-1]
                    boolean matchPrev = i >= 1 && (p.charAt(j - 2) == '.' || p.charAt(j - 2) == s.charAt(i - 1));
                    dp[i][j] = dp[i][j - 2] || (matchPrev && dp[i - 1][j]);
                } else {
                    dp[i][j] = (pc == '.' || pc == s.charAt(i - 1)) && dp[i - 1][j - 1];
                }
            }
        }
        return dp[m][n];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классическое ДП по двум измерениям: `dp[i][j]` — совпадение префиксов `s[0..i)` и `p[0..j)`.
 * - Ключевой инсайт: символ перед `'*'` либо «съедается» по одному (переход `dp[i-1][j]`), либо пара `X*` отбрасывается целиком (`dp[i][j-2]`).
 * - База для пустой строки обрабатывается отдельно: подходят только хвосты вида `x*y*`.
 * - Сложность: время O(m·n), память O(m·n) при m, n ≤ 20 — с запасом.
 * - técnica известная (стандартное ДП из лекций по алгоритмам), без подглядывания; код написан самостоятельно.
 */
