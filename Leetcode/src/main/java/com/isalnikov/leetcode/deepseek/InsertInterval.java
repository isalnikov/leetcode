/**
 * LeetCode 57 — Insert Interval (Medium).
 * https://leetcode.com/problems/insert-interval/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class InsertInterval {

    /**
     * Задача: вставить newInterval в отсортированный непересекающийся список
     * и слить пересечения.
     *
     * Инсайт: три фазы за один проход — копируем левые (конец < newStart), слияние
     * перекрытий в newInterval (newStart=min, newEnd=max), затем правые.
     *
     * Время O(n), память O(n).
     */
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        int i = 0, n = intervals.length;
        while (i < n && intervals[i][1] < newInterval[0]) res.add(intervals[i++]);
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        res.add(newInterval);
        while (i < n) res.add(intervals[i++]);
        return res.toArray(new int[res.size()][]);
    }
}
