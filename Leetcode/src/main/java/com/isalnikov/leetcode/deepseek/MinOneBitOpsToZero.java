/**
 * LeetCode 1611 — Minimum One Bit Operations to Make Integers Zero (Hard).
 * https://leetcode.com/problems/minimum-one-bit-operations-to-make-integers-zero/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2, 4, 14 + BFS всех n<=1000 без расхождений.
 *
 * ЧТО: n<=1e9; операции: бит0; бит i>=1 если бит i-1=1 и младшие нули;
 * минимум операций до 0.
 *
 * ПОЧЕМУ: переходы = обход двоично-отражённого кода Грея; f(n) = обратное
 * преобразование Грея = n ^ (n>>1) ^ (n>>2) ^ ...; O(log n).
 *
 * МИНИ-ПРИМЕР: n=3 → 2; n=6 → 4; n=9 → 14.
 * Сложность: O(log n) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class MinOneBitOpsToZero {

    /**
     * XOR всех правых сдвигов n.
     */
    public int minimumOneBitOperations(int n) {
        int result = 0;
        while (n > 0) {
            result ^= n;
            n >>= 1;
        }
        return result;
    }
}
