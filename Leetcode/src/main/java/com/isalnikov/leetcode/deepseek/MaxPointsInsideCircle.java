/**
 * LeetCode 1453 — Maximum Number of Darts Inside of a Circular Dartboard (Hard).
 * https://leetcode.com/problems/maximum-number-of-darts-inside-of-a-circular-dartboard/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, 5 + 5000 случайных тестов против независимого angular sweep.
 *
 * ЧТО: n<=100 точек; круг радиуса r; максимум точек внутри/на границе.
 *
 * ПОЧЕМУ: оптимальный круг с >=2 точками можно сдвинуть до прохождения через
 * две граничные точки; для пары на расстоянии d<=2r два центра радиуса r
 * (середина ± перпендикуляр h=sqrt(r^2-d^2/4)); перебор пар и подсчёт точек
 * в r+EPS; O(n^3).
 *
 * МИНИ-ПРИМЕР: [[-2,0],[2,0],[0,2],[0,-2]], r=2 → 4; [[-3,0],[3,0],[2,6],
 * [5,4],[0,9],[7,8]], r=5 → 5 (центр (0,4), (7,8) на sqrt65>5).
 * Сложность: O(n^3) время, O(1) доп. память.
 */
package com.isalnikov.leetcode.deepseek;

public class MaxPointsInsideCircle {

    /**
     * Перебор пар точек и двух центров кругов радиуса r.
     */
    public int numPoints(int[][] darts, int r) {
        int n = darts.length;
        if (n <= 1) return n;
        final double EPS = 1e-6;
        int ans = 1;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double dx = darts[j][0] - darts[i][0];
                double dy = darts[j][1] - darts[i][1];
                double d = Math.hypot(dx, dy);
                if (d > 2.0 * r + EPS || d < EPS) continue;
                double mx = (darts[i][0] + darts[j][0]) / 2.0;
                double my = (darts[i][1] + darts[j][1]) / 2.0;
                double h = Math.sqrt(Math.max(0.0, 1.0 * r * r - d * d / 4.0));
                double px = -dy / d;
                double py = dx / d;
                for (int sign = -1; sign <= 1; sign += 2) {
                    double cx = mx + sign * px * h;
                    double cy = my + sign * py * h;
                    int cnt = 0;
                    for (int k = 0; k < n; k++) {
                        if (Math.hypot(darts[k][0] - cx, darts[k][1] - cy) <= r + EPS) {
                            cnt++;
                        }
                    }
                    ans = Math.max(ans, cnt);
                }
            }
        }
        return ans;
    }
}
