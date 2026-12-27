/**
 * LeetCode 56 — Merge Intervals (Medium).
 * https://leetcode.com/problems/merge-intervals/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {

    /**
     * Задача: слить все пересекающиеся интервалы.
     *
     * Инсайт: сортировка по началу делает пересекающимися только соседей; один проход,
     * если cur.start <= last.end — тянем last.end = max(last.end, cur.end), иначе новый.
     *
     * Время O(n log n), память O(n).
     */
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> res = new ArrayList<>();
        for (int[] cur : intervals) {
            if (res.isEmpty() || cur[0] > res.get(res.size() - 1)[1]) {
                res.add(new int[]{cur[0], cur[1]});
            } else {
                int[] last = res.get(res.size() - 1);
                last[1] = Math.max(last[1], cur[1]);
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}
