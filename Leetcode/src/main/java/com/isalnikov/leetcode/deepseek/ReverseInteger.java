/**
 * LeetCode 7 — Reverse Integer (Medium).
 * https://leetcode.com/problems/reverse-integer/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ReverseInteger {

    /**
     * Задача: развернуть цифры 32-битного числа x; при переполнении вернуть 0.
     * Ограничение: НЕЛЬЗЯ хранить 64-битные числа (long запрещён).
     *
     * Инсайт: переполнение ловим ЗАРАНЕЕ — перед `rev*10 + digit` сравниваем rev
     * с порогом Integer.MAX_VALUE/10 (и MIN_VALUE/10) плюс младшую цифру.
     * Знак digit совпадает со знаком x, поэтому один аккумулятор работает и для
     * отрицательных, включая Integer.MIN_VALUE.
     *
     * Время O(log10|x|) (≤10 итераций), память O(1).
     */
    public int reverse(int x) {
        int rev = 0;
        while (x != 0) {
            int digit = x % 10;   // знак digit совпадает со знаком x
            x /= 10;
            if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && digit > 7)) return 0;
            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && digit < -8)) return 0;
            rev = rev * 10 + digit;
        }
        return rev;
    }
}
