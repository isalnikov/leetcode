/**
 * LeetCode 793 — Preimage Size of Factorial Zeroes Function (Hard).
 * https://leetcode.com/problems/preimage-size-of-factorial-zeroes-function/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 0→5, 3→5, 5→0 + брутфорс f(x) до 100004 для всех k<=24999.
 *
 * ЧТО: f(x) = число нулей на конце x! = sum floor(x/5^i). По k (0..1e9)
 * вернуть количество x >= 0 с f(x) == k.
 *
 * ПОЧЕМУ: f(x) неубывающая ступенчатая; меняется только на кратных 5.
 * Прообраз — либо 5 подряд идущих x, либо пуст (пропуск значения из-за
 * скачка на кратном 25: f(24)=4, f(25)=6 → 5 пропущено). Бинарный поиск
 * первого x с f(x) >= k; если f(x)==k → 5, иначе 0.
 *
 * КАК: lo=0, hi=5L*(k+1), long; trailingZeroes(x) = sum floor(x/5^i).
 *
 * МИНИ-ПРИМЕР: k=0 → x=0, f=0 → 5 (0..4); k=3 → x=15, f=3 → 5 (15..19);
 *   k=5 → x=25, f=6 ≠ 5 → 0.
 * Сложность: O(log k * log_5 k) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class PreimageSizeOfFactorialZeroesFunction {

    private long trailingZeroes(long x) {
        long answer = 0;
        while (x > 0) {
            x /= 5;
            answer += x;
        }
        return answer;
    }

    /**
     * Бинарный поиск первого x с f(x) >= k.
     */
    public int preimageSizeFZF(int k) {
        long target = k;
        long lo = 0;
        long hi = 5L * (k + 1L);

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (trailingZeroes(mid) >= target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return trailingZeroes(lo) == target ? 5 : 0;
    }
}
