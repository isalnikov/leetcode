/**
 * LeetCode 140 — Word Break II (Hard).
 * https://leetcode.com/problems/word-break-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WordBreakII {

    /**
     * Задача: расставить пробелы в s так, чтобы все слова были из словаря; вернуть все варианты.
     *
     * Инсайт (бэктрекинг + мемоизация): кэш по индексу начала суффикса (все фразы для него);
     * пустая строка — маркер успешно собранного предложения.
     *
     * Время ~O(n^2 * K), память ~O(n * K).
     */
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        Map<Integer, List<String>> memo = new HashMap<>();
        return dfs(s, 0, dict, memo);
    }

    private List<String> dfs(String s, int start, Set<String> dict, Map<Integer, List<String>> memo) {
        if (memo.containsKey(start)) return memo.get(start);
        List<String> res = new ArrayList<>();
        if (start == s.length()) { res.add(""); return res; }
        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (!dict.contains(word)) continue;
            for (String tail : dfs(s, end, dict, memo)) res.add(tail.isEmpty() ? word : word + " " + tail);
        }
        memo.put(start, res);
        return res;
    }
}
