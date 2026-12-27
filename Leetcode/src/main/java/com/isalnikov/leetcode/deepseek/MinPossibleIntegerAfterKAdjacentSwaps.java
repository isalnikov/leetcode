/**
 * LeetCode 1505 — Minimum Possible Integer After at Most K Adjacent Swaps On Digits (Hard).
 * https://leetcode.com/problems/minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры "1342", "010", "36789" + 9740 BFS-тестов n<=6 против брутфорса.
 *
 * ЧТО: строка цифр n<=3e4, k<=1e9; <=k соседних обменов; лексикографически
 * минимальная строка (ведущие нули допустимы).
 *
 * ПОЧЕМУ: жадно выбираем минимальную доступную цифру d; цена переноса =
 * число активных позиций левее p; очереди позиций по цифрам + Fenwick;
 * O(n*10*log n).
 *
 * МИНИ-ПРИМЕР: "4321", k=4 → "1342"; "100", k=1 → "010"; "36789", k=1000 →
 * "36789".
 * Сложность: O(n*10*log n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;

public class MinPossibleIntegerAfterKAdjacentSwaps {

    /**
     * Жадный выбор цифры с Fenwick-деревом активных позиций.
     */
    public String minInteger(String num, int k) {
        int n = num.length();
        ArrayDeque<Integer>[] pos = new ArrayDeque[10];
        for (int d = 0; d < 10; d++) pos[d] = new ArrayDeque<>();
        for (int i = 0; i < n; i++) pos[num.charAt(i) - '0'].addLast(i);

        int[] bit = new int[n + 1];
        for (int i = 1; i <= n; i++) bit[i] = i & -i;

        StringBuilder ans = new StringBuilder(n);
        for (int step = 0; step < n; step++) {
            for (int d = 0; d < 10; d++) {
                if (pos[d].isEmpty()) continue;
                int p = pos[d].peekFirst();
                int cost = prefixSum(bit, p + 1) - 1;
                if (cost <= k) {
                    ans.append((char) ('0' + d));
                    k -= cost;
                    add(bit, p + 1, -1);
                    pos[d].pollFirst();
                    break;
                }
            }
        }
        return ans.toString();
    }

    private int prefixSum(int[] bit, int i) {
        int s = 0;
        for (; i > 0; i -= i & -i) s += bit[i];
        return s;
    }

    private void add(int[] bit, int i, int delta) {
        for (int n = bit.length - 1; i <= n; i += i & -i) bit[i] += delta;
    }
}
