/**
 * LeetCode 60 — Permutation Sequence (Hard).
 * https://leetcode.com/problems/permutation-sequence/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class PermutationSequence {

    /**
     * Задача: k-я (1-индексная) перестановка чисел [1..n] в лексикографическом порядке.
     *
     * Инсайт (факториальная система счисления): на позиции pos одна цифра «стоит»
     * за (pos-1)! перестановок; выбираем цифру idx = k/(pos-1)! из списка свободных,
     * затем k %= (pos-1)!.
     *
     * Время O(n^2), память O(n).
     */
    public String getPermutation(int n, int k) {
        int[] fact = new int[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) fact[i] = fact[i - 1] * i;
        List<Integer> digits = new ArrayList<>();
        for (int i = 1; i <= n; i++) digits.add(i);
        k--;
        StringBuilder sb = new StringBuilder();
        for (int pos = n; pos >= 1; pos--) {
            int block = fact[pos - 1];
            sb.append(digits.remove(k / block));
            k %= block;
        }
        return sb.toString();
    }
}
