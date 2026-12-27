/**
 * LeetCode 258 — Add Digits (Easy).
 * https://leetcode.com/problems/add-digits/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class AddDigits {

    /**
     * Задача: цифровой корень (повторное суммирование цифр до одной).
     *
     * Инсайт: num ≡ сумме цифр (mod 9) → 0?0 : 1+(num-1)%9.
     *
     * Время O(1), память O(1).
     */
    public int addDigits(int num) {
        return num == 0 ? 0 : 1 + (num - 1) % 9;
    }
}
