/**
 * LeetCode 757 — Set Intersection Size At Least Two (Hard).
 * https://leetcode.com/problems/set-intersection-size-at-least-two/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 5 и 3 + брутфорс 20 000 случайных наборов (n<=7, координаты 0..5).
 *
 * ЧТО: дан массив отрезков [start, end]; нужно выбрать минимальное множество
 * целых чисел так, чтобы каждый отрезок содержал хотя бы две выбранные точки.
 *
 * ПОЧЕМУ жадность: сортируем по правому концу e (при равенстве — по началу s
 * по убыванию: короткий отрезок строже). Точки кладём максимально вправо
 * (e и e-1), чтобы покрывать будущие отрезки. Храним только две самые правые
 * выбранные точки p1 >= p2: все предыдущие левее и уже не помогут.
 *
 * КАК: cnt = (p1 >= s) + (p2 >= s): 0 → ans+=2, p2=e-1, p1=e;
 *   1 → ans+=1, p2=p1, p1=e; 2 → ничего.
 *
 * МИНИ-ПРИМЕР 1: [[1,3],[3,7],[8,9]] → 5 ({2,3,7,8,9}).
 * МИНИ-ПРИМЕР 2: [[1,3],[1,4],[2,5],[3,5]] → 3 ({2,3,5}).
 * Сложность: O(n log n) время, O(1) доп. памяти.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class SetIntersectionSizeAtLeastTwo {

    /**
     * Минимальный размер множества, пересекающего каждый отрезок минимум по 2 точкам.
     */
    public int intersectionSizeTwo(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(b[0], a[0]));

        int ans = 0;
        int p1 = -1; // самая правая выбранная точка
        int p2 = -1; // вторая по величине выбранная точка

        for (int[] in : intervals) {
            int s = in[0];
            int e = in[1];
            int cnt = (p1 >= s ? 1 : 0) + (p2 >= s ? 1 : 0);
            if (cnt == 0) {
                ans += 2;
                p2 = e - 1;
                p1 = e;
            } else if (cnt == 1) {
                ans += 1;
                p2 = p1;
                p1 = e;
            }
        }
        return ans;
    }
}
