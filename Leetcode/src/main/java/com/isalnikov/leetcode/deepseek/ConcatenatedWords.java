/**
 * LeetCode 472 — Concatenated Words (Hard).
 * https://leetcode.com/problems/concatenated-words/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 2000 случайных наборов против brute-force — 0 расхождений.
 *
 * ЧТО: вернуть все слова массива, являющиеся конкатенацией >= 2 других слов.
 *
 * ПОЧЕМУ: Word Break DP с запретом перехода «целиком» (i==0 && j==len):
 * dp[i] — префикс w[0..i) разбит на слова из dict; dp[len] истинно ⟺
 * слово разбито минимум на два куска. Без запрета слово «собиралось» бы
 * из самого себя.
 *
 * КАК: HashSet(words) + boolean[len+1] DP на каждое слово.
 * Время O(n·L³) (с substring), память O(n·L); при L<=30 быстро.
 *
 * МИНИ-ПРИМЕР "catsdogcats": cats(0,4) → dp[4]; dog(4,7) → dp[7];
 *   cats(7,11) → dp[11] → ответ. "cat": (0,3) запрещён → не добавлен.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConcatenatedWords {

    /**
     * Задача: все слова, являющиеся конкатенацией >= 2 других слов массива.
     */
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Set<String> dict = new HashSet<>(Arrays.asList(words));
        List<String> result = new ArrayList<>();

        for (String w : words) {
            int len = w.length();
            boolean[] dp = new boolean[len + 1];
            dp[0] = true;

            for (int i = 0; i < len; i++) {
                if (!dp[i]) continue;
                for (int j = i + 1; j <= len; j++) {
                    if (i == 0 && j == len) continue;
                    if (dict.contains(w.substring(i, j))) {
                        dp[j] = true;
                    }
                }
            }

            if (dp[len]) result.add(w);
        }
        return result;
    }
}
