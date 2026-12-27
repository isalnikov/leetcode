/**
 * LeetCode 345 — Reverse Vowels of a String (Easy).
 * https://leetcode.com/problems/reverse-vowels-of-a-string/
 * Accepted (Java). Arbiter: выбран кандидат B (switch без HashSet) — оба корректны.
 */
package com.isalnikov.leetcode.deepseek;

public class ReverseVowelsOfAString {

    /**
     * Задача: развернуть только гласные (a,e,i,o,u в обоих регистрах).
     *
     * Инсайт: два указателя; обмен только гласных; проверка через switch.
     *
     * Время O(n), память O(n) под char[].
     */
    public String reverseVowels(String s) {
        char[] a = s.toCharArray();
        int l = 0, r = a.length - 1;
        while (l < r) {
            if (!isVowel(a[l])) l++;
            else if (!isVowel(a[r])) r--;
            else { char t = a[l]; a[l] = a[r]; a[r] = t; l++; r--; }
        }
        return new String(a);
    }

    private boolean isVowel(char c) {
        switch (c) {
            case 'a': case 'e': case 'i': case 'o': case 'u':
            case 'A': case 'E': case 'I': case 'O': case 'U':
                return true;
            default: return false;
        }
    }
}
