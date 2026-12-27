/**
 * LeetCode 1354 — Construct Target Array With Multiple Sums (Hard).
 * https://leetcode.com/problems/construct-target-array-with-multiple-sums/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры true/false/true + 54 240 малых массивов против BFS.
 *
 * ЧТО: старт [1..1]; ход: x=сумма всех, arr[i]=x; можно ли получить target.
 *
 * ПОЧЕМУ: обратный процесс; максимум x — последний изменённый, x > rest
 * (сумма остальных); x:=x-rest; пачкой k=(x-1)/rest, newVal=x-k*rest;
 * max-heap; пока max>1; n==1 → target[0]==1. O(n log n log max).
 *
 * МИНИ-ПРИМЕР: [9,3,5] → [1,3,5] → [1,3,1] → [1,1,1] → true;
 * [1,1,1,2]: max=2, rest=3 → false; [8,5] → [3,5] → [2,3] → [1,2] → [1,1] → true.
 * Сложность: O(n log n log max) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Collections;
import java.util.PriorityQueue;

public class ConstructTargetArrayWithMultipleSums {

    /**
     * Обратная симуляция с максимальной кучей и batched-вычитанием.
     */
    public boolean isPossible(int[] target) {
        int n = target.length;
        if (n == 1) {
            return target[0] == 1;
        }

        long sum = 0L;
        PriorityQueue<Long> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int value : target) {
            sum += value;
            maxHeap.offer((long) value);
        }

        while (maxHeap.peek() > 1L) {
            long x = maxHeap.poll();
            long rest = sum - x;

            if (x <= rest) {
                return false;
            }

            long k = (x - 1L) / rest;
            long newValue = x - k * rest;
            sum = rest + newValue;
            maxHeap.offer(newValue);
        }

        return true;
    }
}
