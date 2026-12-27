/**
 * LeetCode 119 — Pascal's Triangle II (Easy).
 * https://leetcode.com/problems/pascals-triangle-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class PascalsTriangleII {

    /**
     * Задача: rowIndex-я строка треугольника Паскаля (0-индексация), память O(n).
     *
     * Инсайт: одна строка; на каждом слое добавляем 1 справа, затем обновляем справа
     * налево по правилу row[j] += row[j-1] (не затирая нужные значения).
     *
     * Время O(rowIndex^2), память O(rowIndex).
     */
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>(rowIndex + 1);
        row.add(1);
        for (int i = 1; i <= rowIndex; i++) {
            row.add(1);
            for (int j = i - 1; j >= 1; j--) row.set(j, row.get(j) + row.get(j - 1));
        }
        return row;
    }
}
