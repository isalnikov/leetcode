/**
 * LeetCode 125 — Valid Palindrome (Easy).
 * https://leetcode.com/problems/valid-palindrome/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ValidPalindrome {

    /**
     * Задача: палиндром ли фраза после приведения к нижнему регистру и удаления не-букв/цифр.
     *
     * Инсайт (два указателя): с обоих концов, пропуская не-алфавитно-цифровые,
     * сравнивая символы в нижнем регистре.
     *
     * Время O(n), память O(1).
     */
    public boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) i++;
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) j--;
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) return false;
            i++; j--;
        }
        return true;
    }
}
