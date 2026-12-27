/**
 * LeetCode 906 — Super Palindromes (Hard).
 * https://leetcode.com/problems/super-palindromes/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * пример 4 + брутфорс для всех R до 1e6 (без расхождений), [1,1e18] → 70.
 *
 * ЧТО: суперпалиндром — x палиндром и sqrt(x) палиндром; count в [left,right]
 * (до 1e18, строки).
 *
 * ПОЧЕМУ: x=p^2<=1e18 → p<=1e9; палиндромов-корней ~1.1e5 — генерируем
 * из половинки half=1..99999 (чётный/нечётный палиндром), p<=1e9, sq=p*p
 * (long без переполнения); если sq в [L,R] и палиндром → +1.
 *
 * МИНИ-ПРИМЕР: "4".."1000": 2→4, 3→9, 11→121, 22→484 → 4.
 * Сложность: O(1e5 * digits) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class SuperPalindromes {

    /**
     * Перебор палиндромных корней p <= 1e9.
     */
    public int superpalindromesInRange(String left, String right) {
        long L = Long.parseLong(left);
        long R = Long.parseLong(right);
        int count = 0;
        for (long half = 1; half <= 100000; half++) {
            count += check(build(half, true), L, R);
            count += check(build(half, false), L, R);
        }
        return count;
    }

    private long build(long half, boolean even) {
        String s = Long.toString(half);
        StringBuilder sb = new StringBuilder(s);
        if (even) {
            sb.append(new StringBuilder(s).reverse());
        } else {
            sb.append(new StringBuilder(s.substring(0, s.length() - 1)).reverse());
        }
        return Long.parseLong(sb.toString());
    }

    private int check(long p, long L, long R) {
        if (p <= 0 || p > 1_000_000_000L) return 0;
        long sq = p * p;
        return (sq >= L && sq <= R && isPalindrome(sq)) ? 1 : 0;
    }

    private boolean isPalindrome(long x) {
        String s = Long.toString(x);
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
}
