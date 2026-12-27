/**
 * LeetCode 765 — Couples Holding Hands (Hard).
 * https://leetcode.com/problems/couples-holding-hands/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [0,2,1,3]→1, [3,2,0,1]→0 + BFS-брутфорс всех перестановок n<=4.
 *
 * ЧТО: 2n мест, n пар; пара c — люди 2c и 2c+1. Минимум обменов любых двух
 * людей, чтобы каждая пара сидела рядом (места 2i, 2i+1).
 *
 * ПОЧЕМУ жадность: идём по парам мест слева направо. Если в i сидит a,
 * партнёр = a^1 обязан быть в i+1; если нет — находим его правее и одним
 * обменом ставим на i+1. Текущая пара зафиксирована; оптимальность — партнёра
 * всё равно надо ставить рядом с a, и один обмен решает пару, не портя левые.
 *
 * КАК: for i += 2: partner = row[i]^1; если row[i+1] != partner, ищем j, swap.
 *
 * МИНИ-ПРИМЕР: [0,2,1,3] → i=0: партнёр 0 это 1, он на j=2, swap(1,2) →
 *   [0,1,2,3], ans=1; i=2: 2 и 3 рядом. Итог 1.
 * Сложность: O(n^2) время, O(1) доп. памяти.
 */
package com.isalnikov.leetcode.deepseek;

public class CouplesHoldingHands {

    /**
     * Минимальное число обменов, чтобы все пары сидели рядом.
     */
    public int minSwapsCouples(int[] row) {
        int ans = 0;
        for (int i = 0; i < row.length; i += 2) {
            int a = row[i];
            int partner = a ^ 1;
            if (row[i + 1] == partner) {
                continue;
            }
            int j = i + 2;
            while (row[j] != partner) {
                j++;
            }
            int tmp = row[i + 1];
            row[i + 1] = row[j];
            row[j] = tmp;
            ans++;
        }
        return ans;
    }
}
