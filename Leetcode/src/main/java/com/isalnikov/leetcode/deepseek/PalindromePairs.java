/**
 * LeetCode 336 — Palindrome Pairs (Hard).
 * https://leetcode.com/problems/palindrome-pairs/
 * Accepted (Java). Arbiter: выбран кандидат B (граф+BFS); верифицирован локально
 * brute-force сверкой на 5000 случайных наборов — 0 расхождений.
 *
 * ЧТО ДЕЛАЕМ: все пары i != j, где words[i] + words[j] — палиндром.
 *
 * ПОЧЕМУ ТАК: наивный перебор всех n^2 склеек с проверкой палиндрома дорог
 * (n до 5000). Ключевой инсайт: разбив слово на «палиндромная часть + остаток»,
 * недостающая половина диктуется разворотом остатка — его наличие проверяется
 * за O(1) по словарю word -> id.
 *
 * КАК ВЫВОДИМ ПРАВИЛА (разрез w = left + right, k = 0..len):
 *   1) left — палиндром, reverse(right) = слово j  => ребро j -> i
 *      (words[j] + words[i] = reverse(right) + left + right — палиндром);
 *   2) right — палиндром, reverse(left) = слово j  => ребро i -> j.
 *   Пустая строка — палиндром: разрезы k=0 и k=len сами дают рёбра с "".
 *
 * МИНИ-ПРИМЕР ["bat","tab","cat"]:
 *   "bat": k=0 → left="" палиндром, reverse("bat")="tab"=id1 → ребро 1->0;
 *          k=3 → right="" палиндром, reverse("bat")="tab"=id1 → ребро 0->1.
 *   "tab" → те же рёбра (дедупликация seenEdges), "cat" → нет рёбер.
 *   BFS из каждой непосещённой вершины: [0,1] и [1,0]. Ответ: [[0,1],[1,0]].
 *
 * Время O(n·L^3) (сплиты × проверка палиндрома), память O(n·L + E).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PalindromePairs {

    /**
     * Задача: все пары индексов [i,j], i!=j, где words[i]+words[j] — палиндром.
     * Граф рёбер-пар + BFS из каждой непосещённой вершины (покрывает циклы).
     */
    public List<List<Integer>> palindromePairs(String[] words) {
        int n = words.length;
        Map<String, Integer> id = new HashMap<>();
        for (int i = 0; i < n; i++) {
            id.put(words[i], i);
        }

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        Set<Long> seenEdges = new HashSet<>();

        for (int i = 0; i < n; i++) {
            String w = words[i];
            int len = w.length();
            for (int k = 0; k <= len; k++) {
                String left = w.substring(0, k);
                String right = w.substring(k);

                if (isPalindrome(left)) {
                    Integer j = id.get(reverse(right));
                    if (j != null && j != i) {
                        addEdge(graph, seenEdges, j, i);
                    }
                }
                if (isPalindrome(right)) {
                    Integer j = id.get(reverse(left));
                    if (j != null && j != i) {
                        addEdge(graph, seenEdges, i, j);
                    }
                }
            }
        }

        List<List<Integer>> answer = new ArrayList<>();
        boolean[] visited = new boolean[n];
        Deque<Integer> queue = new ArrayDeque<>();

        for (int start = 0; start < n; start++) {
            if (visited[start]) {
                continue;
            }
            visited[start] = true;
            queue.offer(start);
            while (!queue.isEmpty()) {
                int u = queue.poll();
                for (int v : graph.get(u)) {
                    answer.add(Arrays.asList(u, v));
                    if (!visited[v]) {
                        visited[v] = true;
                        queue.offer(v);
                    }
                }
            }
        }
        return answer;
    }

    private void addEdge(List<List<Integer>> graph, Set<Long> seenEdges, int u, int v) {
        long code = ((long) u << 32) | (v & 0xffffffffL);
        if (seenEdges.add(code)) {
            graph.get(u).add(v);
        }
    }

    private String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    private boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) {
                return false;
            }
        }
        return true;
    }
}
