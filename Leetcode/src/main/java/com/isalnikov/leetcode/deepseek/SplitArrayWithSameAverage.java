/**
 * LeetCode 805 — Split Array With Same Average (Hard).
 * https://leetcode.com/problems/split-array-with-same-average/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры true/false + 5000 случайных сравнений с 2^n-брутфорсом (n<=12).
 *
 * ЧТО: разбить nums на два непустых подмножества с равными средними.
 *
 * ПОЧЕМУ: для A размера k с суммой s: s/k = S/n → s = S*k/n; k<=n/2 по
 * симметрии дополнения. Перебираем k, для целого target=S*k/n ищем подмножество
 * размера k с суммой target. Meet-in-the-middle: делим на половины (<=15),
 * собираем суммы подмножеств по количеству; для k = kl+kr сверяем target-x.
 *
 * МИНИ-ПРИМЕР: [1,2,3,4,5,6,7,8]: S=36,n=8,k=2 → target=9 → {1,8} → true.
 *   [3,1]: S=4,n=2,k=1 → target=2, суммы {3},{1} ≠ 2 → false.
 * Сложность: O(2^(n/2)) память/построение, O(n^2 * 2^(n/2)) проверка.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SplitArrayWithSameAverage {

    /**
     * Meet-in-the-middle проверка существования подмножества с нужной суммой.
     */
    public boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        if (n < 2) return false;

        int total = 0;
        for (int x : nums) total += x;

        int mid = n / 2;
        List<Set<Integer>> left = buildSums(nums, 0, mid);
        List<Set<Integer>> right = buildSums(nums, mid, n);

        for (int k = 1; k <= n / 2; k++) {
            if ((long) total * k % n != 0) continue;
            int target = (int) ((long) total * k / n);

            for (int kl = 0; kl <= k; kl++) {
                int kr = k - kl;
                if (kl >= left.size() || kr >= right.size()) continue;

                Set<Integer> a = left.get(kl);
                Set<Integer> b = right.get(kr);
                if (a.size() > b.size()) {
                    Set<Integer> tmp = a;
                    a = b;
                    b = tmp;
                }
                for (int s : a) {
                    if (b.contains(target - s)) return true;
                }
            }
        }
        return false;
    }

    private List<Set<Integer>> buildSums(int[] nums, int from, int to) {
        int m = to - from;
        List<Set<Integer>> sums = new ArrayList<>();
        for (int i = 0; i <= m; i++) sums.add(new HashSet<>());
        sums.get(0).add(0);

        for (int i = from; i < to; i++) {
            int x = nums[i];
            for (int cnt = i - from; cnt >= 0; cnt--) {
                for (int s : sums.get(cnt)) {
                    sums.get(cnt + 1).add(s + x);
                }
            }
        }
        return sums;
    }
}
