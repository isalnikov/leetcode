/**
 * LeetCode 1569 — Number of Ways to Reorder Array to Get Same BST (Hard).
 * https://leetcode.com/problems/number-of-ways-to-reorder-array-to-get-same-bst/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1, 5, 0 + 10 000 случайных перестановок n<=8 против брутфорса.
 *
 * ЧТО: nums — перестановка 1..n; число других перестановок, дающих то же BST,
 * mod 1e9+7.
 *
 * ПОЧЕМУ: корень — первый элемент; делим на left/right; перестановка групп
 * C(l+r,l), рекурсия; ответ (ways-1); биномы по Паскалю; O(n^2).
 *
 * МИНИ-ПРИМЕР: [2,1,3] → 1; [3,4,5,1,2] → 5; [1,2,3] → 0.
 * Сложность: O(n^2) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class ReorderArraySameBST {

    private static final int MOD = 1_000_000_007;
    private int[][] comb;

    /**
     * Рекурсивная комбинаторика по поддеревьям.
     */
    public int numOfWays(int[] nums) {
        int n = nums.length;
        comb = new int[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            comb[i][0] = comb[i][i] = 1;
            for (int j = 1; j < i; j++) {
                comb[i][j] = (comb[i - 1][j - 1] + comb[i - 1][j]) % MOD;
            }
        }
        List<Integer> all = new ArrayList<>(n);
        for (int x : nums) {
            all.add(x);
        }
        return (ways(all) - 1 + MOD) % MOD;
    }

    private int ways(List<Integer> seq) {
        if (seq.isEmpty()) {
            return 1;
        }
        int root = seq.get(0);
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        for (int i = 1; i < seq.size(); i++) {
            int x = seq.get(i);
            if (x < root) {
                left.add(x);
            } else {
                right.add(x);
            }
        }
        int l = left.size();
        int r = right.size();
        long res = comb[l + r][l];
        res = res * ways(left) % MOD;
        res = res * ways(right) % MOD;
        return (int) res;
    }
}
