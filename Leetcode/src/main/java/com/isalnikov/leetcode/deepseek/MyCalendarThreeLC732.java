/**
 * LeetCode 732 — My Calendar III (Hard, интерактивная).
 * https://leetcode.com/problems/my-calendar-iii/
 * Accepted (Java). Arbiter: выбран A (qwen4) — первым завершил;
 * 30000 brute-force операций — 0 расхождений.
 *
 * ЧТО: брони [start,end); после каждой — макс. число одновременных.
 *
 * ПОЧЕМУ: метод разностей: +1 в start, -1 в end; префиксная сумма дельт =
 * активные брони; максимум префикса — ответ. Полуинтервал: конец не пересекается
 * со следующим стартом (в одной точке дельты суммируются).
 *
 * КАК: TreeMap<точка,дельта>; merge(s,+1); merge(e,-1); скан values с
 * накоплением running и max. O(n) на book (<=400 вызовов).
 *
 * МИНИ-ПРИМЕР: (10,20)->1; (50,60)->1; (10,40)->2; (5,15)->3; (5,10)->3; (25,55)->3.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Map;
import java.util.TreeMap;

public class MyCalendarThreeLC732 {

    /**
     * Задача: максимальное число одновременных броней после каждой.
     */
    public static class MyCalendarThree {
        private TreeMap<Integer, Integer> delta;

        public MyCalendarThree() {
            delta = new TreeMap<>();
        }

        public int book(int startTime, int endTime) {
            delta.merge(startTime, 1, Integer::sum);
            delta.merge(endTime, -1, Integer::sum);

            int running = 0;
            int max = 0;
            for (Map.Entry<Integer, Integer> entry : delta.entrySet()) {
                running += entry.getValue();
                if (running > max) {
                    max = running;
                }
            }
            return max;
        }
    }
}
