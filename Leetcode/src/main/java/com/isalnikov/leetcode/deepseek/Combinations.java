/**
 * LeetCode 77 — Combinations (Medium).
 * https://leetcode.com/problems/combinations/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class Combinations {

    /**
     * Задача: все сочетания из k чисел диапазона [1, n].
     *
     * Инсайт: бэктрекинг по возрастающим числам (start = x+1 — без дубликатов);
     * отсечение i <= n - need + 1 оставляет достаточно чисел для добора.
     *
     * Время O(C(n,k) * k), память O(k).
     */
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(1, n, k, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(int start, int n, int k, List<Integer> cur, List<List<Integer>> res) {
        if (cur.size() == k) { res.add(new ArrayList<>(cur)); return; }
        int need = k - cur.size();
        for (int i = start; i <= n - need + 1; i++) {
            cur.add(i);
            backtrack(i + 1, n, k, cur, res);
            cur.remove(cur.size() - 1);
        }
    }
}
