/**
 * LeetCode 857 — Minimum Cost to Hire K Workers (Hard).
 * https://leetcode.com/problems/minimum-cost-to-hire-k-workers/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 105.0 и 30.66667 + 2000 случайных тестов против перебора C(n,k).
 *
 * ЧТО: нанять ровно k; pay_i >= wage_i и pay_i пропорциональна quality[i]
 * (общий коэффициент r); минимизировать сумму pay_i.
 *
 * ПОЧЕМУ: пусть r = max wage/quality среди нанятых (на работнике i). Тогда
 * все нанятые имеют отношение <= r_i, а стоимость = r_i * sum(quality);
 * при фиксированном r выгодно брать k наименьших quality из префикса с
 * отношением <= r. Сортируем по wage/quality (кросс-умножение long),
 * max-heap держит k наименьших quality, при size==k считаем r*sumQuality.
 *
 * МИНИ-ПРИМЕР: quality=[10,20,5], wage=[70,50,30], k=2: порядок w1(2.5),
 *   w2(6), w0(7): heap {20,5} → 150; heap {10,5} → 105 → ответ 105.0.
 * Сложность: O(n log n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class MinimumCostToHireKWorkers {

    /**
     * Сортировка по wage/quality + max-heap k наименьших quality.
     */
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) -> {
            long left = (long) wage[a] * quality[b];
            long right = (long) wage[b] * quality[a];
            return Long.compare(left, right);
        });

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        long sumQuality = 0;
        double answer = Double.POSITIVE_INFINITY;

        for (int idx : order) {
            maxHeap.offer(quality[idx]);
            sumQuality += quality[idx];

            if (maxHeap.size() > k) {
                sumQuality -= maxHeap.poll();
            }

            if (maxHeap.size() == k) {
                double ratio = (double) wage[idx] / quality[idx];
                double cost = ratio * (double) sumQuality;
                if (cost < answer) {
                    answer = cost;
                }
            }
        }

        return answer;
    }
}
