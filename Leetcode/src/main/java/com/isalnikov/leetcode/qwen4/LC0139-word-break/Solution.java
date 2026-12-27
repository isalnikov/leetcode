/*
 * Alternative solution by qwen4-multilingual (LeetCode 139. word-break).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d783bd7e7ffeSidwo99KuDjRzc (LC139 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Word Break (LC 139): можно ли разрезать строку s на слова из словаря (слова можно переиспользовать).
    // Идея: dp[i] — префикс s[0..i) разбивается на слова; dp[0] = true.
    // dp[i] = OR по j < i: (s[j..i) ∈ словарь && dp[j]).
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                // если префикс до j разбит и s[j..i) — слово, то и префикс до i разбивается
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break; // дальше искать не обязательно
                }
            }
        }
        return dp[n];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический DP по префиксам: `dp[i]` = «префикс длины i разбиваем», переход по всем j с проверкой подстроки через HashSet.
 * - Сложность: время O(n²·L) (n=300, подстроки короче максимальной длины слова в словаре), память O(n + |словарь|).
 * - Применена известная техника (классическое решение LC 139), без подглядывания — стандартный шаблон с `break` для раннего выхода.
 */
