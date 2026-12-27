/**
 * LeetCode 986 — Interval List Intersections (Medium).
 * https://leetcode.com/problems/interval-list-intersections/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class IntervalListIntersections {

    /**
     * Задача: пересечение двух отсортированных списков интервалов.
     *
     * Инсайт (два указателя): [max(начал), min(концов)]; сдвигаем того, чей
     * интервал кончается раньше.
     *
     * Время O(m+n), память O(1) сверх вывода.
     */
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> res = new ArrayList<>();
        int i = 0, j = 0;
        while (i < firstList.length && j < secondList.length) {
            int lo = Math.max(firstList[i][0], secondList[j][0]);
            int hi = Math.min(firstList[i][1], secondList[j][1]);
            if (lo <= hi) res.add(new int[]{lo, hi});
            if (firstList[i][1] < secondList[j][1]) i++; else j++;
        }
        return res.toArray(new int[res.size()][]);
    }
}
