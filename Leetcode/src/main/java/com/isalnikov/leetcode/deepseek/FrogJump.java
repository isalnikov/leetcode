/**
 * LeetCode 403 — Frog Jump (Hard).
 * https://leetcode.com/problems/frog-jump/
 * Accepted (Java). Arbiter: выбран кандидат A (qwen4) — явная long-защита от
 * переполнения + развёрнутые комментарии; оба верифицированы brute-force
 * (3006 и 3000 случайных кейсов, 0 расхождений).
 *
 * ЧТО: лягушка на камне 0; первый прыжок длины 1; с камня, достигнутого
 * длиной k, следующий прыжок ∈ {k-1, k, k+1} (>=1). Добраться до последнего камня?
 *
 * ПОЧЕМУ: жадность не работает — состояние должно быть парой «(камень i, длина k)»,
 * т.к. допустимые продолжения зависят от k. Позиции до 2^31-1 с огромными
 * разрывами → HashMap «позиция→индекс», не массив по координате.
 *
 * КАК: dp[i] = множество длин прыжков, достигающих камня i; dp[0]={0};
 * из каждого k пробуем nk∈{k-1,k,k+1}; переходы только вперёд → один проход.
 *
 * МИНИ-ПРИМЕР [0,1,3,5,6,8,12,17] → TRUE:
 *   dp[0]={0} →(1) dp[1]={1} →(2) dp[2]={2} →(2) dp[3]={2},(3) dp[4]={3}
 *   →(1) dp[4]={1,3},(3) dp[5]={3} →(4, только k=3) dp[6]={4} →(5) dp[7]={5}.
 *   Контрпример [0,1,4] → FALSE (из камня 1 поз 2,3 пусты).
 *
 * Время O(n^2), память O(n^2) в худшем случае.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FrogJump {

    /**
     * Задача: может ли лягушка допрыгнуть до последнего камня
     * (прыжки k-1/k/k+1, первый = 1).
     */
    public boolean canCross(int[] stones) {
        int n = stones.length;
        if (n == 0) return false;
        if (n > 1 && stones[1] != 1) return false;

        Map<Integer, Integer> indexOf = new HashMap<>();
        for (int i = 0; i < n; i++) {
            indexOf.put(stones[i], i);
        }

        @SuppressWarnings("unchecked")
        Set<Integer>[] dp = new Set[n];
        dp[0] = new HashSet<>();
        dp[0].add(0);

        for (int i = 0; i < n; i++) {
            if (dp[i] == null) continue;
            for (int k : dp[i]) {
                for (int nk = k - 1; nk <= k + 1; nk++) {
                    if (nk <= 0) continue;
                    long target = (long) stones[i] + nk;
                    if (target > Integer.MAX_VALUE) continue;
                    Integer j = indexOf.get((int) target);
                    if (j != null) {
                        if (dp[j] == null) dp[j] = new HashSet<>();
                        dp[j].add(nk);
                    }
                }
            }
        }

        return dp[n - 1] != null && !dp[n - 1].isEmpty();
    }
}
