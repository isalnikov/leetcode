/**
 * LeetCode 218 — The Skyline Problem (Hard).
 * https://leetcode.com/problems/the-skyline-problem/
 * Accepted (Java). Арбитр: local-deepseek (sweep-line + max-heap, проверен).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class TheSkylineProblem {

    /**
     * Задача: ключевые точки силуэта [x, height] по зданиям [left, right, height].
     *
     * Инсайт (sweep-line + max-heap): события старт/конец; ленивое удаление;
     * ключевая точка при смене максимума.
     *
     * Время O(n log n), память O(n).
     */
    public List<List<Integer>> getSkyline(int[][] buildings) {
        int n = buildings.length;
        int[][] events = new int[2 * n][3];
        int k = 0;
        for (int[] b : buildings) {
            events[k++] = new int[]{b[0], b[2], 0};
            events[k++] = new int[]{b[1], b[2], 1};
        }
        Arrays.sort(events, (a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            if (a[2] != b[2]) return Integer.compare(a[2], b[2]);
            if (a[2] == 0) return Integer.compare(b[1], a[1]);
            return Integer.compare(a[1], b[1]);
        });
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        heap.add(0);
        Map<Integer, Integer> lazyDel = new HashMap<>();
        List<List<Integer>> res = new ArrayList<>();
        int prev = 0;
        for (int[] e : events) {
            int x = e[0], h = e[1];
            if (e[2] == 0) heap.add(h);
            else lazyDel.merge(h, 1, Integer::sum);
            while (!heap.isEmpty() && lazyDel.getOrDefault(heap.peek(), 0) > 0) {
                int top = heap.poll();
                int c = lazyDel.get(top) - 1;
                if (c == 0) lazyDel.remove(top); else lazyDel.put(top, c);
            }
            int cur = heap.isEmpty() ? 0 : heap.peek();
            if (cur != prev) { res.add(Arrays.asList(x, cur)); prev = cur; }
        }
        return res;
    }
}
