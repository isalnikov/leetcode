/**
 * LeetCode 372 — Super Pow (Medium).
 * https://leetcode.com/problems/super-pow/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SuperPow {

    /**
     * Задача: a^(число из цифр b) % 1337.
     *
     * Инсайт: по цифрам слева направо: res = powMod(res,10) * powMod(a,d) % 1337.
     *
     * Время O(len(b)), память O(1).
     */
    public int superPow(int a, int[] b) {
        int res = 1;
        int base = a % 1337;
        for (int d : b) {
            res = (int) ((long) powMod(res, 10) * powMod(base, d) % 1337);
        }
        return res;
    }

    private int powMod(int base, int exp) {
        long r = 1;
        long x = base % 1337;
        while (exp > 0) {
            if ((exp & 1) == 1) r = r * x % 1337;
            x = x * x % 1337;
            exp >>= 1;
        }
        return (int) r;
    }
}
