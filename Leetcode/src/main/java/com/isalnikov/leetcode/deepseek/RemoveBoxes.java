/**
 * LeetCode 546 — Remove Boxes (Hard).
 * https://leetcode.com/problems/remove-boxes/
 * Accepted (Java). Arbiter: выбран A (qwen4) — первым завершил;
 * brute-force 1200 массивов (n<=8, colors 0..3) — 0 расхождений.
 *
 * ЧТО: удалять группы k>=1 подряд одинаковых коробок за k*k очков; максимум.
 *
 * ПОЧЕМУ: интервальный DP f(l, r, k): k одинаковых «приклеено» справа к b[r].
 *   Варианты: 1) удалить правый блок сейчас: (k+1)^2 + f(l, r-1, 0);
 *   2) присоединить к i<r с b[i]==b[r], удалив середину первой:
 *   f(l, i, k+1) + f(i+1, r-1, 0). Хвост одинаковых сворачиваем (r--, k++).
 *   k^2 выпукло → копить выгодно (1+4=5 < 9=3^2).
 *
 * КАК: мемо dp[l][r][k] (0 = не вычислено), O(n^4)/O(n^3), n<=100.
 *
 * МИНИ-ПРИМЕР [1,1,1]: сворачиваем r=0,k=2 → (2+1)^2 = 9.
 *   [1,3,2,2,2,3,4,3,1] → 23.
 */
package com.isalnikov.leetcode.deepseek;

public class RemoveBoxes {

    /**
     * Задача: максимум очков удаления групп одинаковых коробок (k^2).
     */
    public int removeBoxes(int[] boxes) {
        int n = boxes.length;
        int[][][] dp = new int[n][n][n]; // 0 = состояние не вычислено
        return f(boxes, dp, 0, n - 1, 0);
    }

    private int f(int[] b, int[][][] dp, int l, int r, int k) {
        if (l > r) return 0;
        if (dp[l][r][k] != 0) return dp[l][r][k];

        while (r > l && b[r] == b[r - 1]) {
            r--;
            k++;
        }

        int res = (k + 1) * (k + 1) + f(b, dp, l, r - 1, 0);

        for (int i = l; i < r; i++) {
            if (b[i] == b[r]) {
                res = Math.max(res, f(b, dp, l, i, k + 1) + f(b, dp, i + 1, r - 1, 0));
            }
        }

        dp[l][r][k] = res;
        return res;
    }
}
