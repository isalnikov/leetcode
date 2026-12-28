/**
 * LeetCode 1687 — Delivering Boxes from Storage to Ports (Hard).
 * https://leetcode.com/problems/delivering-boxes-from-storage-to-ports/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры (4; 6 при официальном maxWeight=6) + 10 000 случайных тестов n<=30
 * против O(n^2) DP.
 *
 * ЧТО: boxes[i]=[port,weight] доставляем по порядку; рейс — непрерывная партия
 * с ограничениями maxBoxes/maxWeight; выезд + смены порта + возврат; минимум рейсов.
 *
 * ПОЧЕМУ: changes[k] — смены порта на boxes[0..k]; стоимость партии j..i-1 =
 * 2 + changes[i-1] - changes[j]; dp[i] = changes[i-1] + 2 + min_j(dp[j] -
 * changes[j]) по скользящему окну допустимых j; монотонная deque; O(n).
 *
 * МИНИ-ПРИМЕР: [[1,1],[2,1],[1,1]], maxBoxes=3, maxWeight=3 → 4.
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class DeliveringBoxesFromStorageToPorts {

    public int boxDelivering(int[][] boxes, int portsCount, int maxBoxes, int maxWeight) {
        int n = boxes.length;
        int[] changes = new int[n];
        long[] prefW = new long[n + 1];

        for (int i = 1; i < n; i++) {
            changes[i] = changes[i - 1] + (boxes[i][0] != boxes[i - 1][0] ? 1 : 0);
        }
        for (int i = 0; i < n; i++) {
            prefW[i + 1] = prefW[i] + boxes[i][1];
        }

        int[] dp = new int[n + 1];
        int[] dq = new int[n + 1];
        int head = 0, tail = 0;
        int left = 0;

        for (int i = 1; i <= n; i++) {
            int j = i - 1;
            long valueJ = (long) dp[j] - changes[j];

            while (tail > head &&
                   (long) dp[dq[tail - 1]] - changes[dq[tail - 1]] >= valueJ) {
                tail--;
            }
            dq[tail++] = j;

            left = Math.max(left, i - maxBoxes);
            while (prefW[i] - prefW[left] > maxWeight) {
                left++;
            }
            while (head < tail && dq[head] < left) {
                head++;
            }

            dp[i] = changes[i - 1] + 2 + dp[dq[head]] - changes[dq[head]];
        }

        return dp[n];
    }
}
