/**
 * LeetCode 1425 — Constrained Subsequence Sum (Hard).
 * https://leetcode.com/problems/constrained-subsequence-sum/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 37, -1, 23 + 5000 случайных тестов n<=100 против O(n^2) DP.
 *
 * ЧТО: nums n<=1e5, k; максимум суммы непустой подпоследовательности, где
 * расстояние между соседними выбранными индексами <= k.
 *
 * ПОЧЕМУ: dp[i] = nums[i] + max(0, max dp[j] по окну [i-k,i-1]); монотонная
 * дека индексов с убывающими dp; ответ max dp[i]; O(n).
 *
 * МИНИ-ПРИМЕР: [10,2,-10,5,20], k=2 → dp=[10,12,2,17,37] → 37;
 * [-1,-2,-3], k=1 → -1; [10,-2,-10,-5,20], k=2 → 23.
 * Сложность: O(n) время и память.
 */
package com.isalnikov.leetcode.deepseek;

public class ConstrainedSubsequenceSum {

    /**
     * DP с монотонной декой на окне размера k.
     */
    public int constrainedSubsetSum(int[] nums, int k) {
        int n = nums.length;
        int[] dp = new int[n];
        int[] deque = new int[n];
        int head = 0, tail = 0;
        int answer = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            while (head < tail && deque[head] < i - k) {
                head++;
            }
            int best = (head == tail) ? 0 : Math.max(0, dp[deque[head]]);
            dp[i] = nums[i] + best;
            answer = Math.max(answer, dp[i]);

            while (head < tail && dp[deque[tail - 1]] <= dp[i]) {
                tail--;
            }
            deque[tail++] = i;
        }

        return answer;
    }
}
