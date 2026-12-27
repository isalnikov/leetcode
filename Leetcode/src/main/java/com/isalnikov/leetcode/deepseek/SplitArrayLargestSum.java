/**
 * LeetCode 410 — Split Array Largest Sum (Hard).
 * https://leetcode.com/problems/split-array-largest-sum/
 * Accepted (Java). Arbiter: выбран кандидат A (qwen4) — кросс-чек 19425 кейсов
 * против ДВУХ независимых эталонов (DP + полный перебор), 0 расхождений;
 * long-арифметика; развёрнутые комментарии. B (deepseek) также корректен (3005 кейсов).
 *
 * ЧТО: разрезать nums на k непустых непрерывных частей, минимизировав
 * МАКСИМАЛЬную сумму частей (минимакс-разрез).
 *
 * ПОЧЕМУ: предикат P(cap)=«<=k частей с суммой<=cap» монотонен по cap →
 * бинарный поиск по ответу; границы lo=max(nums), hi=sum(nums).
 * Жадный чек оптимален: «набей часть до отказа» даёт минимальное число частей.
 *
 * КАК: while lo<hi: mid=lo+(hi-lo)/2; P(mid)→hi=mid, иначе lo=mid+1; ответ lo.
 *
 * МИНИ-ПРИМЕР [7,2,5,10,8], k=2: lo=10, hi=32.
 *   mid=21: 14 | 10+8=18 → 2 части → OK → hi=21.
 *   mid=15: 14 | 10 | 8 → 3 части → lo=16.
 *   mid=18: 14 | 18 → OK → hi=18. mid=17: 3 части → lo=18. Ответ 18.
 *
 * Время O(n·log(sum)), память O(1).
 */
package com.isalnikov.leetcode.deepseek;

public class SplitArrayLargestSum {

    /**
     * Задача: минимальный максимум сумм при разрезе на k непрерывных частей.
     */
    public int splitArray(int[] nums, int k) {
        long lo = 0;
        long hi = 0;
        for (int x : nums) {
            lo = Math.max(lo, x);
            hi += x;
        }
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (canSplit(nums, k, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    private boolean canSplit(int[] nums, int k, long cap) {
        long cur = 0;
        int parts = 1;
        for (int x : nums) {
            if (cur + x <= cap) {
                cur += x;
            } else {
                parts++;
                cur = x; // x <= cap, т.к. cap >= max(nums)
            }
        }
        return parts <= k;
    }
}
