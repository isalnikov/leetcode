/**
 * LeetCode 1601 — Maximum Number of Achievable Transfer Requests (Hard).
 * https://leetcode.com/problems/maximum-number-of-achievable-transfer-requests/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 5, 3, 4 + 10 000 случайных тестов n<=5,m<=8 против эталонного перебора.
 *
 * ЧТО: n<=20 зданий, m<=16 запросов [from,to]; максимум подмножества с нулевым
 * балансом в каждом здании.
 *
 * ПОЧЕМУ: 2^m<=65536 подмножеств; баланс net[from]--, net[to]++; все нули →
 * допустимо; отсечение cnt<=best; O(2^m*(m+n)).
 *
 * МИНИ-ПРИМЕР: n=5 [[0,1],[1,0],[0,1],[1,2],[2,0],[3,4]] → 5;
 * n=3 [[0,0],[1,2],[2,1]] → 3; n=4 [[0,3],[1,2],[2,1],[3,0]] → 4.
 * Сложность: O(2^m*(m+n)) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class AchievableTransferRequests {

    /**
     * Перебор подмножеств запросов с проверкой баланса.
     */
    public int maximumRequests(int n, int[][] requests) {
        int m = requests.length;
        int best = 0;
        int total = 1 << m;
        int[] net = new int[n];

        for (int mask = 0; mask < total; mask++) {
            int cnt = Integer.bitCount(mask);
            if (cnt <= best) continue;

            Arrays.fill(net, 0);
            for (int i = 0; i < m; i++) {
                if ((mask & (1 << i)) != 0) {
                    int from = requests[i][0];
                    int to = requests[i][1];
                    net[from]--;
                    net[to]++;
                }
            }

            boolean ok = true;
            for (int x : net) {
                if (x != 0) {
                    ok = false;
                    break;
                }
            }

            if (ok) best = cnt;
        }

        return best;
    }
}
