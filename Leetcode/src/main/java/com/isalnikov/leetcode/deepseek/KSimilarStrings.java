/**
 * LeetCode 854 — K-Similar Strings (Hard).
 * https://leetcode.com/problems/k-similar-strings/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1 и 2 + 1400 случайных тестов n<=7 против полного BFS.
 *
 * ЧТО: s1, s2 — анаграммы (n<=20, a..f); минимальное k — число обменов
 * двух позиций в s1, превращающих её в s2.
 *
 * ПОЧЕМУ: BFS по строкам-состояниям; фиксируем первое несовпадение i и
 * меняем cur[i] с j>i, где cur[j]==s2[i] и cur[j]!=s2[j] (не портим верную
 * позицию). Любой оптимальный путь можно переупорядочить под такое ветвление.
 * visited отсекает повторы; уровень BFS = число обменов.
 *
 * МИНИ-ПРИМЕР: "abc"→"bca": i=0 (a≠b), j=1 → "bac"; i=1 (a≠c), j=2 →
 *   "bca" → 2. "ab"→"ba" → 1.
 * Сложность: O(P * n^2) время, O(P * n) память, P — достижимые перестановки.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class KSimilarStrings {

    /**
     * Поуровневый BFS с фиксацией первого несовпадения.
     */
    public int kSimilarity(String s1, String s2) {
        if (s1.equals(s2)) {
            return 0;
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.offer(s1);
        visited.add(s1);

        int swaps = 0;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int level = 0; level < levelSize; level++) {
                String cur = queue.poll();

                int i = 0;
                while (i < cur.length() && cur.charAt(i) == s2.charAt(i)) {
                    i++;
                }

                for (int j = i + 1; j < cur.length(); j++) {
                    if (cur.charAt(j) == s2.charAt(i) && cur.charAt(j) != s2.charAt(j)) {
                        String next = swap(cur, i, j);

                        if (next.equals(s2)) {
                            return swaps + 1;
                        }

                        if (visited.add(next)) {
                            queue.offer(next);
                        }
                    }
                }
            }

            swaps++;
        }

        return -1;
    }

    private String swap(String s, int i, int j) {
        char[] chars = s.toCharArray();
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
        return new String(chars);
    }
}
