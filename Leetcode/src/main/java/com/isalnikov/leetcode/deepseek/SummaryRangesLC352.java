/**
 * LeetCode 352 — Data Stream as Disjoint Intervals (Hard, интерактивная).
 * https://leetcode.com/problems/data-stream-as-disjoint-intervals/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Map;
import java.util.TreeMap;

public class SummaryRangesLC352 {

    /**
     * Задача: храним поток как непересекающиеся интервалы [start,end].
     *
     * Инсайт: TreeMap(start→end); новое число касается только соседей
     * floor (конец == v-1) и higher (начало == v+1) → слияние за O(log n).
     */
    public static class SummaryRanges {
        private final TreeMap<Integer, Integer> t = new TreeMap<>();

        public void addNum(int value) {
            Map.Entry<Integer, Integer> e = t.floorEntry(value);
            if (e != null && e.getValue() >= value) return; // уже покрыто
            Map.Entry<Integer, Integer> h = t.higherEntry(value);
            int lo = value, hi = value;
            if (h != null && h.getKey() == value + 1) { hi = h.getValue(); t.remove(h.getKey()); }
            if (e != null && e.getValue() == value - 1) { lo = e.getKey(); t.remove(e.getKey()); }
            t.put(lo, hi);
        }

        public int[][] getIntervals() {
            int[][] res = new int[t.size()][2];
            int i = 0;
            for (Map.Entry<Integer, Integer> e : t.entrySet()) { res[i][0] = e.getKey(); res[i][1] = e.getValue(); i++; }
            return res;
        }
    }
}
