/**
 * LeetCode 357 — Count Numbers with Unique Digits (Medium).
 * https://leetcode.com/problems/count-numbers-with-unique-digits/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class CountNumbersWithUniqueDigits {

    /**
     * Задача: числа в [0,10^n-1] с уникальными цифрами.
     *
     * Инсайт (комбинаторика): 10 (0..9) + сумма по длинам k>=2: 9*9*8*...(11-k).
     *
     * Время O(n)<=O(10), память O(1).
     */
    public int countNumbersWithUniqueDigits(int n) {
        if (n == 0) return 1;
        int result = 10;
        int available = 9;
        int uniqueNum = 9;
        for (int i = 2; i <= n && available > 0; i++) {
            uniqueNum *= available;
            result += uniqueNum;
            available--;
        }
        return result;
    }
}
