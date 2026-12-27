/**
 * LeetCode 386 — Lexicographical Numbers (Medium).
 * https://leetcode.com/problems/lexicographical-numbers/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class LexicographicalNumbers {

    /**
     * Задача: числа 1..n в лексикографическом порядке.
     *
     * Инсайт (итеративный DFS по десятичному trie): глубже cur*=10; иначе
     * вверх к сиблингу (cur/=10 пока %10==9 || cur+1>n; cur++).
     *
     * Время O(n), доп. память O(1).
     */
    public List<Integer> lexicalOrder(int n) {
        List<Integer> res = new ArrayList<>(n);
        int cur = 1;
        for (int i = 0; i < n; i++) {
            res.add(cur);
            if ((long) cur * 10 <= n) {
                cur *= 10;
            } else {
                while (cur % 10 == 9 || cur + 1 > n) {
                    cur /= 10;
                }
                cur++;
            }
        }
        return res;
    }
}
