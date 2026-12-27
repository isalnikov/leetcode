/**
 * LeetCode 514 — Freedom Trail (Hard).
 * https://leetcode.com/problems/freedom-trail/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 2500 случайных тестов против brute force — 0 расхождений.
 *
 * ЧТО: кольцо ring, строка key; поворот ±1 = 1, нажатие = 1; набрать key
 * подряд за минимум операций.
 *
 * ПОЧЕМУ: после набора префикса важна только позиция кольца наверху →
 * DP по позициям; переход i→j = min(|i-j|, n-|i-j|) + 1 (нажатие).
 *
 * КАК: positions[c]; init dp[pos]=min(pos,n-pos)+1; newdp[j] = min_i
 * (dp[i] + dist(i,j) + 1); ответ = min по dp.
 *
 * МИНИ-ПРИМЕР "godding"/"gd": g{0,6}: dp[0]=1, dp[6]=2; d{2,3}:
 *   j=2: min(1+2, 2+3)+1 = 4; j=3: min(1+3, 2+2)+1 = 5 → ответ 4.
 *
 * Время O(|key|·n^2), память O(n).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FreedomTrail {

    /**
     * Задача: минимум операций (повороты + нажатия) для набора key на кольце.
     */
    public int findRotateSteps(String ring, String key) {
        int n = ring.length();
        if (key.isEmpty()) return 0;

        Map<Character, List<Integer>> positions = new HashMap<>();
        for (int i = 0; i < n; i++) {
            positions.computeIfAbsent(ring.charAt(i), c -> new ArrayList<>()).add(i);
        }

        Map<Integer, Integer> dp = new HashMap<>();
        for (int pos : positions.get(key.charAt(0))) {
            dp.put(pos, Math.min(pos, n - pos) + 1);
        }

        for (int k = 1; k < key.length(); k++) {
            Map<Integer, Integer> next = new HashMap<>();
            for (int j : positions.get(key.charAt(k))) {
                int best = Integer.MAX_VALUE;
                for (Map.Entry<Integer, Integer> e : dp.entrySet()) {
                    int i = e.getKey();
                    int d = Math.abs(i - j);
                    d = Math.min(d, n - d);
                    best = Math.min(best, e.getValue() + d + 1);
                }
                next.put(j, best);
            }
            dp = next;
        }

        int answer = Integer.MAX_VALUE;
        for (int cost : dp.values()) {
            answer = Math.min(answer, cost);
        }
        return answer;
    }
}
