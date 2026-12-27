/**
 * LeetCode 699 — Falling Squares (Hard).
 * https://leetcode.com/problems/falling-squares/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 5000 random против координатной симуляции — 0 расхождений; n=1000 — 27 мс.
 *
 * ЧТО: квадраты падают в [left, left+side); после каждого — максимальная
 * высота на поле.
 *
 * ПОЧЕМУ: новый квадрат опирается на max высот пересекающихся блоков
 * (seg.l < right && seg.r > left — полуинтервалы); старые блоки не меняются.
 * h = base + side; globalMax = max(globalMax, h). O(n^2), память O(n).
 *
 * МИНИ-ПРИМЕР [[1,2],[2,3],[6,1]] → [2,5,5]:
 *   [1,3): h=2; [2,5) пересекает [1,3) → base=2, h=5; [6,7): h=1, max=5.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class FallingSquares {

    /**
     * Задача: максимальная высота после каждого падения квадрата.
     */
    public List<Integer> fallingSquares(int[][] positions) {
        List<int[]> segs = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        int globalMax = 0;

        for (int[] p : positions) {
            int left = p[0];
            int side = p[1];
            int right = left + side;
            int base = 0;

            for (int[] seg : segs) {
                if (seg[0] < right && seg[1] > left) {
                    base = Math.max(base, seg[2]);
                }
            }

            int h = base + side;
            segs.add(new int[]{left, right, h});
            globalMax = Math.max(globalMax, h);
            ans.add(globalMax);
        }

        return ans;
    }
}
