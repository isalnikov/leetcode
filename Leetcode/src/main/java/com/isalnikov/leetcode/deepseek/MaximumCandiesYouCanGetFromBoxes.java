/**
 * LeetCode 1298 — Maximum Candies You Can Get from Boxes (Hard).
 * https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример 16 + 20 000 случайных сравнений с brute-force.
 *
 * ЧТО: коробки: status (1 открыта/0 заперта), candies, keys, containedBoxes,
 * initialBoxes; открываем доступные, собираем конфеты; максимум конфет.
 *
 * ПОЧЕМУ: обход доступности; открыть доступную коробку всегда выгодно;
 * hasBox/hasKey/opened + tryOpen; каждая коробка/ключ/вложенная один раз
 * → O(n + keys + contained).
 *
 * МИНИ-ПРИМЕР: status=[1,0,1,0], candies=[7,5,4,100], keys=[[],[],[1],[]],
 * containedBoxes=[[1,2],[3],[],[]], initialBoxes=[0]: 0 (+7) → 1,2; 2 (+4) →
 * ключ 1; 1 (+5) → 3 (заперта без ключа) → 16.
 * Сложность: O(n + sum keys + sum contained) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Queue;

public class MaximumCandiesYouCanGetFromBoxes {

    private int tryOpen(int box, int[] status, int[] candies,
                        boolean[] hasBox, boolean[] hasKey,
                        boolean[] opened, Queue<Integer> queue) {
        if (!hasBox[box] || opened[box] || (status[box] == 0 && !hasKey[box])) {
            return 0;
        }
        opened[box] = true;
        queue.offer(box);
        return candies[box];
    }

    /**
     * BFS по доступным коробкам.
     */
    public int maxCandies(int[] status, int[] candies, int[][] keys, int[][] containedBoxes, int[] initialBoxes) {
        int n = status.length;
        boolean[] hasBox = new boolean[n];
        boolean[] hasKey = new boolean[n];
        boolean[] opened = new boolean[n];
        Queue<Integer> queue = new ArrayDeque<>();

        for (int box : initialBoxes) {
            hasBox[box] = true;
        }

        int total = 0;
        for (int box : initialBoxes) {
            total += tryOpen(box, status, candies, hasBox, hasKey, opened, queue);
        }

        while (!queue.isEmpty()) {
            int box = queue.poll();

            for (int key : keys[box]) {
                if (!hasKey[key]) {
                    hasKey[key] = true;
                    total += tryOpen(key, status, candies, hasBox, hasKey, opened, queue);
                }
            }

            for (int inner : containedBoxes[box]) {
                if (!hasBox[inner]) {
                    hasBox[inner] = true;
                    total += tryOpen(inner, status, candies, hasBox, hasKey, opened, queue);
                }
            }
        }

        return total;
    }
}
