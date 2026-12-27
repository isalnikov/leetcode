/**
 * LeetCode 710 — Random Pick with Blacklist (Hard, интерактивная).
 * https://leetcode.com/problems/random-pick-with-blacklist/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * sampling-тесты равномерности и валидности — OK.
 *
 * ЧТО: равномерный выбор из [0,n) \ blacklist за O(1) в среднем.
 *
 * ПОЧЕМУ: разрешённых m = n - |blacklist|; сжимаем до [0,m): чёрные b<m
 * заменяем на свободные >=m (map); pick = rnd.nextInt(m) → map.getOrDefault(r, r).
 * O(B) init, O(1) pick, память O(B).
 *
 * МИНИ-ПРИМЕР n=7, blacklist=[2,3,5]: m=4; map {2:4, 3:6}; выбор из {0,1,4,6}.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class RandomPickWithBlacklistLC710 {

    /**
     * Задача: равномерная выборка из [0,n) без blacklist.
     */
    public static class Solution {
        private final int m;
        private final Map<Integer, Integer> map = new HashMap<>();
        private final Random rnd = new Random();

        public Solution(int n, int[] blacklist) {
            m = n - blacklist.length;
            Set<Integer> black = new HashSet<>();
            for (int b : blacklist) {
                black.add(b);
            }
            int pointer = m;
            for (int b : blacklist) {
                if (b < m) {
                    while (black.contains(pointer)) {
                        pointer++;
                    }
                    map.put(b, pointer);
                    pointer++;
                }
            }
        }

        public int pick() {
            int r = rnd.nextInt(m);
            return map.getOrDefault(r, r);
        }
    }
}
