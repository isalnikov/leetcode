/**
 * LeetCode 126 — Word Ladder II (Hard).
 * https://leetcode.com/problems/word-ladder-ii/
 * Accepted (Java). Арбитр: local-deepseek (корректный DFS от endWord; у другого баг направления).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WordLadderII {

    /**
     * Задача: все кратчайшие цепочки замены одной буквы beginWord→endWord.
     *
     * Инсайт: BFS по уровням строит граф родителей (слово → предки); стоп на уровне endWord;
     * затем DFS от endWord к beginWord собирает все пути.
     *
     * Время O(N·L²), память O(N·L).
     */
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> res = new ArrayList<>();
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return res;
        Map<String, List<String>> parents = new HashMap<>();
        Set<String> visited = new HashSet<>();
        Set<String> currentLevel = new HashSet<>();
        currentLevel.add(beginWord);
        visited.add(beginWord);
        boolean found = false;
        while (!currentLevel.isEmpty() && !found) {
            Set<String> nextLevel = new HashSet<>();
            for (String word : currentLevel) {
                char[] chars = word.toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    char old = chars[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == old) continue;
                        chars[i] = c;
                        String next = new String(chars);
                        if (dict.contains(next) && !visited.contains(next)) {
                            if (next.equals(endWord)) found = true;
                            nextLevel.add(next);
                            parents.computeIfAbsent(next, k -> new ArrayList<>()).add(word);
                        }
                    }
                    chars[i] = old;
                }
            }
            visited.addAll(nextLevel);
            currentLevel = nextLevel;
        }
        if (!found) return res;
        Deque<String> path = new ArrayDeque<>();
        dfs(endWord, beginWord, parents, path, res);
        return res;
    }

    private void dfs(String word, String beginWord, Map<String, List<String>> parents,
                     Deque<String> path, List<List<String>> res) {
        path.addFirst(word);
        if (word.equals(beginWord)) {
            res.add(new ArrayList<>(path));
        } else {
            List<String> ps = parents.get(word);
            if (ps != null) {
                for (String p : ps) dfs(p, beginWord, parents, path, res);
            }
        }
        path.removeFirst();
    }
}
