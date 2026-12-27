/**
 * LeetCode 118 — Pascal's Triangle (Easy).
 * https://leetcode.com/problems/pascals-triangle/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class PascalsTriangle {

    /**
     * Задача: первые numRows строк треугольника Паскаля (края = 1, внутренние —
     * сумма двух соседних чисел предыдущей строки).
     *
     * Время O(numRows^2), память O(numRows^2) под вывод.
     */
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>(i + 1);
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) row.add(1);
                else { List<Integer> prev = triangle.get(i - 1); row.add(prev.get(j - 1) + prev.get(j)); }
            }
            triangle.add(row);
        }
        return triangle;
    }
}
