/**
 * LeetCode 318 — Maximum Product of Word Lengths (Medium).
 * https://leetcode.com/problems/maximum-product-of-word-lengths/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MaximumProductOfWordLengths {

    /**
     * Задача: макс. произведение длин двух слов без общих букв.
     *
     * Инсайт (26-бит маска): маска[i]&mask[j]==0 → нет общих букв; перебор пар.
     *
     * Время O(n²), память O(n).
     */
    public int maxProduct(String[] words) {
        int n = words.length;
        int[] mask = new int[n];
        for (int i = 0; i < n; i++) {
            int m = 0;
            for (int k = 0; k < words[i].length(); k++) m |= 1 << (words[i].charAt(k) - 'a');
            mask[i] = m;
        }
        int best = 0;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if ((mask[i] & mask[j]) == 0) best = Math.max(best, words[i].length() * words[j].length());
        return best;
    }
}
