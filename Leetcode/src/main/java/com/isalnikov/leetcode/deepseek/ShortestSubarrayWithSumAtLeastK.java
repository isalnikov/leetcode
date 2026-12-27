/**
 * LeetCode 862 — Shortest Subarray with Sum at Least K (Hard).
 * https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 1, -1, 3 + 20 000 случайных массивов против O(n^2).
 *
 * ЧТО: nums (с отрицательными), k; длина кратчайшего непустого подмассива
 * с суммой >= k или -1.
 *
 * ПОЧЕМУ: сумма [i..j-1] = pref[j]-pref[i]; минимизируем j-i при
 * pref[j]-pref[i] >= k. Монотонный deque индексов с возрастающими pref:
 * пока front даёт >= k — обновляем ans и удаляем front; с back удаляем
 * pref >= pref[j] (хуже по позиции и сумме). Отрицательные ломают окно.
 *
 * МИНИ-ПРИМЕР: [2,-1,2], k=3: pref=[0,2,1,3]; j=3: 3-0>=3 → ans=3.
 *   [1,2], k=4: все разности < 4 → -1.
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class ShortestSubarrayWithSumAtLeastK {

    /**
     * Префиксные суммы long[] + монотонный deque.
     */
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        Deque<Integer> dq = new ArrayDeque<>();
        int ans = n + 1;
        for (int j = 0; j <= n; j++) {
            while (!dq.isEmpty() && prefix[j] - prefix[dq.peekFirst()] >= k) {
                ans = Math.min(ans, j - dq.pollFirst());
            }
            while (!dq.isEmpty() && prefix[dq.peekLast()] >= prefix[j]) {
                dq.pollLast();
            }
            dq.offerLast(j);
        }
        return ans <= n ? ans : -1;
    }
}
