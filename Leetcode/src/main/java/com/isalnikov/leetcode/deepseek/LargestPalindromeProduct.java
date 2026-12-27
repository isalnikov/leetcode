/**
 * LeetCode 479 — Largest Palindrome Product (Hard).
 * https://leetcode.com/problems/largest-palindrome-product/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * brute-force n=1..4 совпал (9, 987, 123, 597), n=5..8 → 677, 1218, 877, 475.
 *
 * ЧТО: max палиндром = произведение двух n-значных чисел (n<=8), вернуть % 1337.
 *
 * ПОЧЕМУ: 2n-значный палиндром задаётся половиной half: pal = half*10^n + reverse(half);
 * half от max-1 вниз → палиндромы убывают. Для pal перебираем i от max вниз,
 * пока i*i >= pal → pal/i тоже n-значное (pal/i <= i <= max, pal/i > 10^(n-1)).
 * Первый найденный палиндром — максимальный. long — до ~10^16.
 *
 * КАК: makePalindrome(half,n) дописывает цифры half в обратном порядке.
 *
 * МИНИ-ПРИМЕР n=2: half=98 → 9889 (нет делителей); ...; half=90 → 9009;
 *   i=99: 99*99>=9009, 9009%99==0 → 9009=99*91 → 9009%1337=987. n=1 → 9.
 */
package com.isalnikov.leetcode.deepseek;

public class LargestPalindromeProduct {

    /**
     * Задача: наибольший палиндром-произведение двух n-значных чисел mod 1337.
     */
    public int largestPalindrome(int n) {
        if (n == 1) return 9;
        int max = (int) Math.pow(10, n) - 1;
        for (int half = max - 1; half > max / 10; half--) {
            long pal = makePalindrome(half, n);
            for (int i = max; (long) i * i >= pal; i--) {
                if (pal % i == 0) return (int) (pal % 1337);
            }
        }
        return -1;
    }

    private long makePalindrome(int half, int n) {
        long pal = half;
        int t = half;
        for (int k = 0; k < n; k++) {
            pal = pal * 10 + t % 10;
            t /= 10;
        }
        return pal;
    }
}
