/**
 * LeetCode 295 — Find Median from Data Stream (Hard, design).
 * https://leetcode.com/problems/find-median-from-data-stream/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Collections;
import java.util.PriorityQueue;

public class FindMedianFromDataStream {

    private final PriorityQueue<Integer> maxLow;   // нижняя половина (max-куча)
    private final PriorityQueue<Integer> minHigh;  // верхняя половина (min-куча)

    /**
     * Задача: медиана потока чисел.
     *
     * Инсайт (две кучи): maxLow | minHigh, баланс |sizes|<=1; медиана — вершина maxLow
     * (нечёт) или среднее двух вершин (чёт).
     *
     * addNum O(log n), findMedian O(1).
     */
    public FindMedianFromDataStream() {
        maxLow = new PriorityQueue<>(Collections.reverseOrder());
        minHigh = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (maxLow.isEmpty() || num <= maxLow.peek()) maxLow.offer(num);
        else minHigh.offer(num);
        if (maxLow.size() > minHigh.size() + 1) minHigh.offer(maxLow.poll());
        else if (minHigh.size() > maxLow.size()) maxLow.offer(minHigh.poll());
    }

    public double findMedian() {
        if (maxLow.size() > minHigh.size()) return (double) maxLow.peek();
        return (maxLow.peek() + minHigh.peek()) / 2.0;
    }
}
