/**
 * LeetCode 139 — Word Break (Medium).
 * https://leetcode.com/problems/word-break/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreak {

    /**
     * Задача: разбивается ли строка s на слова из словаря (слова переиспользуются).
     *
     * Инсайт (ДП по префиксам): dp[i] истинно, если префикс s[0..i) сегментируется;
     * dp[i] = OR по j<i: (s[j..i) ∈ словарь && dp[j]).
     *
     * Время O(n^2), память O(n).
     */
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int i = 1; i <= n; i++)
            for (int j = 0; j < i; j++)
                if (dp[j] && dict.contains(s.substring(j, i))) { dp[i] = true; break; }
        return dp[n];
    }
}
