/**
 * LeetCode 753 — Cracking the Safe (Hard).
 * https://leetcode.com/problems/cracking-the-safe/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * все k^n паролей как подстроки, длина k^n+n-1, 13/13 тестов.
 *
 * ЧТО: длина пароля n, алфавит k цифр (0..k-1). Нужна ОДНА строка, содержащая
 * КАЖДЫЙ из k^n возможных n-длинных паролей как НЕПРЕРЫВНУЮ подстроку.
 * Минимальная длина = k^n + n - 1 (последовательность де Брёйна B(k,n)).
 *
 * ПОЧЕМУ: граф де Брёйна: вершины = (n-1)-строки, рёбра = n-строки; n-строка
 * "abcd" — ребро "abc"→"bcd" с меткой последней цифры. Строка, содержащая все
 * n-строки = ЭЙЛЕРОВ ПУТЬ (каждое ребро раз). У каждой вершины in==out==k →
 * эйлеров цикл существует. Hierholzer: DFS от "0"*(n-1); post-order добавляет
 * метку ребра; в конце дописываем старт "0"*(n-1) (замыкание цикла).
 *
 * КАК: dfs(node): for i=0..k-1: next=node+i; if visited.add(next):
 *   dfs(next.substring(1)); sb.append((char)('0'+i)); затем sb.append(start).
 *
 * МИНИ-ПРИМЕР n=2,k=2: dfs("0"): "00"→dfs("0"): "01"→dfs("1"): "10"→dfs("0");
 *   "11"→dfs("1"); возвраты: append '0' ("10"), '1' ("11"), '1' ("01"),
 *   '0' ("00") → "00110" (все 00,01,11,10; длина 5 = 2^2+2-1).
 * Сложность: O(k^n) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashSet;
import java.util.Set;

public class CrackingTheSafe {

    /**
     * Строит последовательность де Брёйна через эйлеров цикл (Hierholzer, post-order DFS).
     */
    public String crackSafe(int n, int k) {
        StringBuilder sb = new StringBuilder();
        Set<String> visited = new HashSet<>();
        String start = "0".repeat(n - 1);
        dfs(start, k, visited, sb);
        sb.append(start);
        return sb.toString();
    }

    private void dfs(String node, int k, Set<String> visited, StringBuilder sb) {
        for (int i = 0; i < k; i++) {
            String next = node + i;
            if (visited.add(next)) {
                dfs(next.substring(1), k, visited, sb);
                sb.append((char) ('0' + i));
            }
        }
    }
}
