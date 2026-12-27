/**
 * LeetCode 391 — Perfect Rectangle (Hard).
 * https://leetcode.com/problems/perfect-rectangle/
 * Accepted (Java). Arbiter: оба корректны (ничья) → выбран B.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class PerfectRectangle {

    /**
     * Задача: замостить ли ОДИН прямоугольник без наложений и дыр.
     *
     * Инсайт: 4 угла рамки — кратность 1 (ровно такие — ones==4), остальные — 2;
     * сумма площадей == площадь рамки (ловит дыры/наложения).
     *
     * Время O(N) в среднем, память O(N).
     */
    public boolean isRectangleCover(int[][] rectangles) {
        if (rectangles == null || rectangles.length == 0) return false;
        Map<String, Integer> cnt = new HashMap<>();
        long area = 0;
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        for (int[] r : rectangles) {
            int x1 = r[0], y1 = r[1], x2 = r[2], y2 = r[3];
            area += (long) (x2 - x1) * (y2 - y1);
            minX = Math.min(minX, x1); minY = Math.min(minY, y1);
            maxX = Math.max(maxX, x2); maxY = Math.max(maxY, y2);
            add(cnt, x1, y1); add(cnt, x1, y2); add(cnt, x2, y1); add(cnt, x2, y2);
        }
        String[] corners = { minX+","+minY, minX+","+maxY, maxX+","+minY, maxX+","+maxY };
        for (String c : corners) {
            Integer v = cnt.get(c);
            if (v == null || v != 1) return false;
        }
        int ones = 0;
        for (int v : cnt.values()) {
            if (v != 1 && v != 2) return false;
            if (v == 1) ones++;
        }
        if (ones != 4) return false;
        long total = (long) (maxX - minX) * (maxY - minY);
        return area == total;
    }

    private void add(Map<String, Integer> m, int x, int y) {
        m.merge(x + "," + y, 1, Integer::sum);
    }
}
