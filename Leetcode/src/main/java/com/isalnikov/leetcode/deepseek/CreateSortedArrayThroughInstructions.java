/**
 * LeetCode 1649 — Create Sorted Array through Instructions (Hard).
 * https://leetcode.com/problems/create-sorted-array-through-instructions/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1, 3, 4 + 10 000 случайных тестов n<=200 против наивной симуляции.
 *
 * ЧТО: instructions n<=1e5; цена вставки x = min(#строго меньших, #строго
 * больших) (равные не учитываются); сумма по модулю 1e9+7.
 *
 * ПОЧЕМУ: координатная компрессия + Фенвик: less=sum(idx-1), leq=sum(idx),
 * greater=total-leq; cost+=min(less,greater); add(idx,1); O(n log n).
 *
 * МИНИ-ПРИМЕР: [1,5,6,2] → 1; [1,2,3,6,5,4] → 3; [1,3,3,3,2,4,2,1,2] → 4.
 * Сложность: O(n log n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class CreateSortedArrayThroughInstructions {

    public int createSortedArray(int[] instructions) {
        final int MOD = 1_000_000_007;
        int n = instructions.length;
        int[] sorted = instructions.clone();
        Arrays.sort(sorted);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }
        int[] bit = new int[m + 1];
        int total = 0;
        long ans = 0;
        for (int x : instructions) {
            int idx = Arrays.binarySearch(sorted, 0, m, x) + 1;
            int less = query(bit, idx - 1);
            int leq = query(bit, idx);
            int greater = total - leq;
            ans = (ans + Math.min(less, greater)) % MOD;
            add(bit, idx, m);
            total++;
        }
        return (int) ans;
    }

    private int query(int[] bit, int i) {
        int sum = 0;
        for (; i > 0; i -= i & -i) {
            sum += bit[i];
        }
        return sum;
    }

    private void add(int[] bit, int i, int m) {
        for (; i <= m; i += i & -i) {
            bit[i]++;
        }
    }
}
