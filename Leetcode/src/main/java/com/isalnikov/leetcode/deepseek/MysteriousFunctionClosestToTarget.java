/**
 * LeetCode 1521 — Find a Value of a Mysterious Function Closest to Target (Hard).
 * https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2, 999999, 0 + 6000 случайных тестов n<=100 против O(n^2) брутфорса.
 *
 * ЧТО: func(l,r) = побитовое И подмассива; минимум |func - target|.
 *
 * ПОЧЕМУ: AND-ы, заканчивающиеся в r: x и (v & x) для v из prev; различных
 * значений <= ~21 (биты только сбрасываются); O(n*bits).
 *
 * МИНИ-ПРИМЕР: [9,12,3,7,15], target=5 → 2; [1000000,...], target=1 → 999999;
 * [1,2,4,8,16], target=0 → 0.
 * Сложность: O(n*bits) время, O(bits) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashSet;
import java.util.Set;

public class MysteriousFunctionClosestToTarget {

    /**
     * Множество различных AND-ов подмассивов с фиксированным правым концом.
     */
    public int closestToTarget(int[] arr, int target) {
        int ans = Integer.MAX_VALUE;
        Set<Integer> prev = new HashSet<>();

        for (int x : arr) {
            Set<Integer> cur = new HashSet<>();
            cur.add(x);
            for (int v : prev) {
                cur.add(v & x);
            }

            for (int v : cur) {
                ans = Math.min(ans, Math.abs(v - target));
            }

            prev = cur;
        }

        return ans;
    }
}
