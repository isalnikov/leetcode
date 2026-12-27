/**
 * LeetCode 335 — Self Crossing (Hard).
 * https://leetcode.com/problems/self-crossing/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SelfCrossing {

    /**
     * Задача: пересекает ли путь сам себя (поворот всегда в одну сторону).
     *
     * Инсайт: канонические 3 случая геометрии на каждом отрезке i>=3:
     * 1) d[i]>=d[i-2] && d[i-1]<=d[i-3]; 2) d[i-1]==d[i-3] && d[i]+d[i-4]>=d[i-2];
     * 3) спираль: d[i-2]>=d[i-4] && d[i-3]>=d[i-5] && d[i-1]<=d[i-3] && d[i]+d[i-4]>=d[i-2].
     *
     * Время O(n), память O(1).
     */
    public boolean isSelfCrossing(int[] d) {
        int n = d.length;
        for (int i = 3; i < n; i++) {
            if (d[i] >= d[i - 2] && d[i - 1] <= d[i - 3]) return true;
            if (i >= 4 && d[i - 1] == d[i - 3] && d[i] + d[i - 4] >= d[i - 2]) return true;
            if (i >= 5 && d[i - 2] >= d[i - 4] && d[i - 3] >= d[i - 5] && d[i - 1] <= d[i - 3] && d[i] + d[i - 4] >= d[i - 2]) return true;
        }
        return false;
    }
}
