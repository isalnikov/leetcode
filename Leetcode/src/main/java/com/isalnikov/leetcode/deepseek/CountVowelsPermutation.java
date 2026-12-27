/**
 * LeetCode 1220 — Count Vowels Permutation (Hard).
 * https://leetcode.com/problems/count-vowels-permutation/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 5, 10, 68 + брутфорс всех 5^k строк для n<=10.
 *
 * ЧТО: число строк длины n над {a,e,i,o,u} с переходами a→e; e→a,i;
 * i→a,e,o,u; o→i,u; u→a; mod 1e9+7.
 *
 * ПОЧЕМУ: DP по последней гласной (5 счётчиков): newA=e, newE=a+i,
 * newI=a+e+o+u, newO=i+u, newU=a; база все 1; ответ сумма; long, мод.
 *
 * МИНИ-ПРИМЕР: n=1 → 5; n=2 → [1,2,4,2,1] → 10; n=5 → 68.
 * Сложность: O(n) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class CountVowelsPermutation {

    /**
     * DP из пяти состояний (последняя гласная).
     */
    public int countVowelPermutation(int n) {
        final long MOD = 1_000_000_007L;
        long a = 1, e = 1, i = 1, o = 1, u = 1;

        for (int len = 2; len <= n; len++) {
            long newA = e;
            long newE = (a + i) % MOD;
            long newI = (a + e + o + u) % MOD;
            long newO = (i + u) % MOD;
            long newU = a;

            a = newA;
            e = newE;
            i = newI;
            o = newO;
            u = newU;
        }

        return (int) ((a + e + i + o + u) % MOD);
    }
}
