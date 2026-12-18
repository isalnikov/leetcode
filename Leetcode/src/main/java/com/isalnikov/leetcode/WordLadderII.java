/**
 * LeetCode 126 — Word Ladder II (Hard).
 * https://leetcode.com/problems/word-ladder-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode;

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
     * Задача: все кратчайшие цепочки преобразований beginWord → endWord.
     *
     * Инсайт: BFS уровня за уровнем строит граф кратчайших путей (dist + neighbors),
     * затем DFS-бэктрекинг собирает все пути по этому графу.
     *
     * BFS O(N·L·26); DFS — по размеру вывода.
     */
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> res = new ArrayList<>();
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) return res;
        Map<String, Integer> dist = new HashMap<>();
        Map<String, List<String>> neighbors = new HashMap<>();
        bfs(beginWord, endWord, wordSet, dist, neighbors);
        if (!dist.containsKey(endWord)) return res;
        List<String> path = new ArrayList<>();
        path.add(beginWord);
        dfs(beginWord, endWord, neighbors, path, res);
        return res;
    }

    private void bfs(String begin, String end, Set<String> wordSet,
                     Map<String, Integer> dist, Map<String, List<String>> neighbors) {
        dist.put(begin, 0);
        Deque<String> queue = new ArrayDeque<>();
        queue.add(begin);
        boolean found = false;
        while (!queue.isEmpty() && !found) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                String word = queue.poll();
                int d = dist.get(word);
                char[] chars = word.toCharArray();
                for (int j = 0; j < chars.length; j++) {
                    char old = chars[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == old) continue;
                        chars[j] = c;
                        String next = new String(chars);
                        if (wordSet.contains(next)) {
                            if (!dist.containsKey(next)) {
                                dist.put(next, d + 1);
                                neighbors.computeIfAbsent(word, k -> new ArrayList<>()).add(next);
                                if (next.equals(end)) found = true;
                                queue.add(next);
                            } else if (dist.get(next) == d + 1) {
                                neighbors.computeIfAbsent(word, k -> new ArrayList<>()).add(next);
                            }
                        }
                    }
                    chars[j] = old;
                }
            }
        }
    }

    private void dfs(String word, String end, Map<String, List<String>> neighbors,
                     List<String> path, List<List<String>> res) {
        if (word.equals(end)) { res.add(new ArrayList<>(path)); return; }
        List<String> nexts = neighbors.get(word);
        if (nexts == null) return;
        for (String next : nexts) { path.add(next); dfs(next, end, neighbors, path, res); path.remove(path.size() - 1); }
    }
}
