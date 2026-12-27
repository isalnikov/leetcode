/**
 * LeetCode 216 — Combination Sum III (Medium).
 * https://leetcode.com/problems/combination-sum-iii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class CombinationSumIII {

    /**
     * Задача: все комбинации k различных чисел 1..9 с суммой n.
     *
     * Инсайт (бэктрекинг по возрастанию): числа строго возрастают → без дублей;
     * отсечение i > остатка суммы.
     *
     * Время O(C(9,k)), память O(k).
     */
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(1, k, n, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(int start, int k, int n, List<Integer> cur, List<List<Integer>> res) {
        if (k == 0) {
            if (n == 0) res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = start; i <= 9; i++) {
            if (i > n) break;
            cur.add(i);
            backtrack(i + 1, k - 1, n - i, cur, res);
            cur.remove(cur.size() - 1);
        }
    }
}
