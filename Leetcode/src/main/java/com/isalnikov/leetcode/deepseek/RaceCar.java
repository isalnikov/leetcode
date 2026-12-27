/**
 * LeetCode 818 — Race Car (Hard).
 * https://leetcode.com/problems/race-car/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2 и 5 + сверка с BFS по (pos,speed) для всех target=1..10000.
 *
 * ЧТО: старт (0,+1); A: pos+=speed, speed*=2; R: speed = (speed>0 ? -1 : 1),
 * позиция не меняется. Минимум инструкций до target (1..10^4).
 *
 * ПОЧЕМУ: DP dp[t] = минимум инструкций до t. k=bit_length(t), full=2^k-1;
 * если t==full → k; иначе два случая первого разворота:
 *  перелёт: k+1+dp[full-t]; недолёт (k-1 раз A, R, j раз A, R):
 *  k+j+1+dp[t-half+2^j] для j=0..k-2. Аргументы меньше t.
 *
 * МИНИ-ПРИМЕР: target=3 → "AA" → 2; target=6 → "AAARA":
 *   (0,1)→(1,2)→(3,4)→(7,8)→R(7,-1)→A(6,-2) → 5.
 * Сложность: O(target log target), память O(target).
 */
package com.isalnikov.leetcode.deepseek;

public class RaceCar {

    /**
     * Одномерное DP по достижимой позиции.
     */
    public int racecar(int target) {
        int[] dp = new int[target + 1];
        for (int t = 1; t <= target; t++) {
            int k = 32 - Integer.numberOfLeadingZeros(t); // bit_length(t)
            int full = (1 << k) - 1;
            if (t == full) {
                dp[t] = k;
                continue;
            }
            int best = k + 1 + dp[full - t];
            int half = 1 << (k - 1);
            for (int j = 0; j < k - 1; j++) {
                int rem = t - half + (1 << j);
                best = Math.min(best, k + j + 1 + dp[rem]);
            }
            dp[t] = best;
        }
        return dp[target];
    }
}
