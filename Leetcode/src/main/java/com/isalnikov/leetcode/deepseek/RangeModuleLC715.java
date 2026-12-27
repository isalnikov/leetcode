/**
 * LeetCode 715 — Range Module (Hard, интерактивная).
 * https://leetcode.com/problems/range-module/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 5000 случайных операций против boolean-модели — PASS.
 *
 * ЧТО: множество полуинтервалов [l,r): addRange / queryRange / removeRange.
 *
 * ПОЧЕМУ: TreeMap максимальных непересекающихся интервалов (start→end):
 * add сливает floor + ceiling-цикл (<= right для соседних); query —
 * floorEntry(left).end >= right; remove — разрез с сохранением левого/правого
 * остатков. O(log n) амортизированно на интервал.
 *
 * МИНИ-ПРИМЕР: add [10,20), [15,25) → [10,25); query(10,25) true;
 * query(10,26) false; remove(14,16) → [10,14),[16,25); query(13,17) false.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Map;
import java.util.TreeMap;

public class RangeModuleLC715 {

    /**
     * Задача: addRange/queryRange/removeRange над полуинтервалами.
     */
    public static class RangeModule {
        private final TreeMap<Integer, Integer> intervals;

        public RangeModule() {
            intervals = new TreeMap<>();
        }

        public void addRange(int left, int right) {
            Map.Entry<Integer, Integer> prev = intervals.floorEntry(left);
            if (prev != null && prev.getValue() >= left) {
                left = prev.getKey();
                right = Math.max(right, prev.getValue());
                intervals.remove(prev.getKey());
            }

            Map.Entry<Integer, Integer> next = intervals.ceilingEntry(left);
            while (next != null && next.getKey() <= right) {
                right = Math.max(right, next.getValue());
                intervals.remove(next.getKey());
                next = intervals.ceilingEntry(left);
            }
            intervals.put(left, right);
        }

        public boolean queryRange(int left, int right) {
            Map.Entry<Integer, Integer> e = intervals.floorEntry(left);
            return e != null && e.getValue() >= right;
        }

        public void removeRange(int left, int right) {
            Map.Entry<Integer, Integer> entry = intervals.floorEntry(left);
            if (entry == null || entry.getValue() <= left) {
                entry = intervals.ceilingEntry(left);
            }

            while (entry != null && entry.getKey() < right) {
                int start = entry.getKey();
                int end = entry.getValue();
                intervals.remove(start);

                if (start < left) {
                    intervals.put(start, left);
                }
                if (end > right) {
                    intervals.put(right, end);
                    break;
                }
                entry = intervals.ceilingEntry(left);
            }
        }
    }
}
