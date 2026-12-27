/**
 * LeetCode 679 — 24 Game (Hard).
 * https://leetcode.com/problems/24-game/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * все 4 примера + известные кейсы; 1000 random — 58 мс.
 *
 * ЧТО: 4 карты (1..9); можно ли, используя каждую ровно раз с +,-,*,/, скобками,
 * получить 24.
 *
 * ПОЧЕМУ: выражение = дерево: на каждом шаге выбираем пару и заменяем одним
 * из 6 результатов (a+b, a-b, b-a, a*b, a/b, b/a; деление на 0 отсекаем);
 * рекурсия до 1 числа; сравнение через epsilon 1e-6.
 *
 * МИНИ-ПРИМЕР [4,1,8,7] → true: (8-4)*(7-1) = 4*6 = 24.
 */
package com.isalnikov.leetcode.deepseek;

public class _24Game {

    /**
     * Задача: можно ли получить 24 из 4 карт (ровно одна каждая).
     */
    public boolean judgePoint24(int[] cards) {
        double[] nums = new double[cards.length];
        for (int i = 0; i < cards.length; i++) {
            nums[i] = cards[i];
        }
        return solve(nums);
    }

    private boolean solve(double[] nums) {
        if (nums.length == 1) {
            return Math.abs(nums[0] - 24.0) < 1e-6;
        }

        int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double a = nums[i];
                double b = nums[j];

                double[] results = new double[6];
                int cnt = 0;
                results[cnt++] = a + b;
                results[cnt++] = a - b;
                results[cnt++] = b - a;
                results[cnt++] = a * b;
                if (Math.abs(b) > 1e-12) results[cnt++] = a / b;
                if (Math.abs(a) > 1e-12) results[cnt++] = b / a;

                for (int k = 0; k < cnt; k++) {
                    double[] next = new double[n - 1];
                    int idx = 0;
                    for (int t = 0; t < n; t++) {
                        if (t != i && t != j) {
                            next[idx++] = nums[t];
                        }
                    }
                    next[idx] = results[k];
                    if (solve(next)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
