/**
 * LeetCode 149 — Max Points on a Line (Hard).
 * https://leetcode.com/problems/max-points-on-a-line/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class MaxPointsOnALine {

    /**
     * Задача: максимум точек, лежащих на одной прямой.
     *
     * Инсайт: якорь + наклон (dx/g, dy/g через gcd, знак нормирован) в HashMap;
     * дубликаты считаются отдельно.
     *
     * Время O(n^2), память O(n).
     */
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) return n;
        int best = 0;
        for (int i = 0; i < n; i++) {
            Map<String, Integer> slope = new HashMap<>();
            int dup = 1, localMax = 0;
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                if (dx == 0 && dy == 0) { dup++; continue; }
                int g = gcd(Math.abs(dx), Math.abs(dy));
                int nx = dx / g, ny = dy / g;
                if (nx < 0 || (nx == 0 && ny < 0)) { nx = -nx; ny = -ny; }
                String key = nx + "," + ny;
                int c = slope.getOrDefault(key, 0) + 1;
                slope.put(key, c);
                if (c > localMax) localMax = c;
            }
            best = Math.max(best, dup + localMax);
        }
        return best;
    }

    private int gcd(int a, int b) { while (b != 0) { int t = a % b; a = b; b = t; } return a; }
}
