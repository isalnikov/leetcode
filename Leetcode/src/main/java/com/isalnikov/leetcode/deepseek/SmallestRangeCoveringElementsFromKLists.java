/**
 * LeetCode 632 — Smallest Range Covering Elements from K Lists (Hard).
 * https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * brute 5000 random; k=3500, 98000 элементов — 99 мс.
 *
 * ЧТО: минимальный отрезок [a,b], содержащий хотя бы одно число из каждого
 * из k отсортированных списков; tie → меньший a.
 *
 * ПОЧЕМУ: min-heap k-way merge: в куче по одному текущему элементу каждого
 * списка; кандидат [v (min-heap.top), currentMax]; сдвигаем минимальный к
 * следующему в его списке (рост v только уменьшает длину); список кончился —
 * стоп. O(N log k), память O(k).
 *
 * МИНИ-ПРИМЕР [[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]:
 *   {0,4,5} max=5 → [0,5] → ... → {20,22,24} → [20,24] → pop 20 стоп → [20,24].
 */
package com.isalnikov.leetcode.deepseek;

import java.util.List;
import java.util.PriorityQueue;

public class SmallestRangeCoveringElementsFromKLists {

    /**
     * Задача: минимальный диапазон, покрывающий все k списков.
     */
    public int[] smallestRange(List<List<Integer>> nums) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0]));
        int currentMax = Integer.MIN_VALUE;
        for (int listIdx = 0; listIdx < nums.size(); listIdx++) {
            int first = nums.get(listIdx).get(0);
            minHeap.offer(new int[]{first, listIdx, 0});
            currentMax = Math.max(currentMax, first);
        }

        long bestLen = Long.MAX_VALUE;
        int bestLeft = 0;
        int bestRight = 0;

        while (!minHeap.isEmpty()) {
            int[] cur = minHeap.poll();
            int v = cur[0];
            int listIdx = cur[1];
            int elemIdx = cur[2];

            long len = (long) currentMax - v;
            if (len < bestLen || (len == bestLen && v < bestLeft)) {
                bestLen = len;
                bestLeft = v;
                bestRight = currentMax;
            }

            if (elemIdx + 1 == nums.get(listIdx).size()) {
                break;
            }

            int nextVal = nums.get(listIdx).get(elemIdx + 1);
            minHeap.offer(new int[]{nextVal, listIdx, elemIdx + 1});
            currentMax = Math.max(currentMax, nextVal);
        }

        return new int[]{bestLeft, bestRight};
    }
}
