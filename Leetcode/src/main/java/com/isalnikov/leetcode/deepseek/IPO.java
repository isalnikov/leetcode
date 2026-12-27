/**
 * LeetCode 502 — IPO (Hard).
 * https://leetcode.com/problems/ipo/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * DFS brute-force 1200 кейсов — 0 расхождений.
 *
 * ЧТО: начальный капитал w, до k проектов; проект i требует capital[i],
 * даёт прибыль profits[i] (прибавляется к w). Максимум итогового капитала.
 *
 * ПОЧЕМУ: жадность — среди доступных (capital <= w) берём max прибыль: он
 * сильнее всего растит капитал и не блокирует другие. Сортировка по capital
 * + max-heap прибылей + k итераций. O(n log n), память O(n).
 *
 * МИНИ-ПРИМЕР k=2, w=0, profits=[1,2,3], capital=[0,1,1]:
 *   доступен только проект 0 (capital=0) → прибыль 1 → w=1;
 *   доступны 1 и 2 → max 3 → w=4. Ответ 4.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class IPO {

    /**
     * Задача: максимизировать капитал после не более k проектов.
     */
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(capital[a], capital[b]));

        PriorityQueue<Integer> maxProfit = new PriorityQueue<>(Collections.reverseOrder());
        int p = 0;

        for (int step = 0; step < k; step++) {
            while (p < n && capital[order[p]] <= w) {
                maxProfit.offer(profits[order[p]]);
                p++;
            }
            if (maxProfit.isEmpty()) {
                break;
            }
            w += maxProfit.poll();
        }

        return w;
    }
}
