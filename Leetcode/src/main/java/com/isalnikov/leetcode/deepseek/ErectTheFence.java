/**
 * LeetCode 587 — Erect the Fence (Hard).
 * https://leetcode.com/problems/erect-the-fence/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 2200 случайных наборов (в т.ч. с дубликатами) против brute force — 0 расхождений.
 *
 * ЧТО: все точки на границе выпуклой оболочки + коллинеарные на рёбрах.
 *
 * ПОЧЕМУ: монотонная цепь Эндрю (сортировка по x,y; lower + upper);
 * строгое cross < 0 снимает только правые повороты → коллинеарные граничные
 * точки сохраняются. Cross в long; дедупликация Set<Long> (x<<32 | y).
 *
 * КАК: lower/upper циклы с while cross<0; объединение с дедупликацией.
 *
 * МИНИ-ПРИМЕР [[1,1],[2,2],[2,0],[2,4],[3,3],[4,2]] → 5 точек
 *   ([2,2] внутри; [3,3] на ребре (2,4)-(4,2)); [[1,2],[2,2],[4,2]] → все 3.
 *
 * Время O(n log n), память O(n).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class ErectTheFence {

    /**
     * Задача: граница выпуклой оболочки (включая коллинеарные точки рёбер).
     */
    public int[][] outerTrees(int[][] trees) {
        if (trees == null || trees.length == 0) {
            return new int[0][];
        }

        Arrays.sort(trees, (a, b) -> a[0] != b[0]
                ? Integer.compare(a[0], b[0])
                : Integer.compare(a[1], b[1]));

        List<int[]> pts = new ArrayList<>();
        for (int[] p : trees) {
            int m = pts.size();
            if (m == 0 || pts.get(m - 1)[0] != p[0] || pts.get(m - 1)[1] != p[1]) {
                pts.add(p);
            }
        }

        List<int[]> lower = new ArrayList<>();
        for (int[] p : pts) {
            while (lower.size() >= 2
                    && cross(lower.get(lower.size() - 2), lower.get(lower.size() - 1), p) < 0) {
                lower.remove(lower.size() - 1);
            }
            lower.add(p);
        }

        List<int[]> upper = new ArrayList<>();
        for (int i = pts.size() - 1; i >= 0; i--) {
            int[] p = pts.get(i);
            while (upper.size() >= 2
                    && cross(upper.get(upper.size() - 2), upper.get(upper.size() - 1), p) < 0) {
                upper.remove(upper.size() - 1);
            }
            upper.add(p);
        }

        Set<Long> seen = new LinkedHashSet<>();
        List<int[]> answer = new ArrayList<>();
        for (int[] p : lower) addIfNew(p, seen, answer);
        for (int[] p : upper) addIfNew(p, seen, answer);

        return answer.toArray(new int[answer.size()][]);
    }

    private void addIfNew(int[] p, Set<Long> seen, List<int[]> answer) {
        long key = (((long) p[0]) << 32) ^ (p[1] & 0xffffffffL);
        if (seen.add(key)) answer.add(p);
    }

    private long cross(int[] o, int[] a, int[] b) {
        return ((long) a[0] - o[0]) * ((long) b[1] - o[1])
             - ((long) a[1] - o[1]) * ((long) b[0] - o[0]);
    }
}
