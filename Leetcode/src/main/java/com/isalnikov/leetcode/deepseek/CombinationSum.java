/**
 * LeetCode 39 — Combination Sum (Medium).
 * https://leetcode.com/problems/combination-sum/
 * Accepted (Java). Арбитр: qwen4 (сортировка + ранний break).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum {

    /**
     * Задача: все уникальные комбинации из candidates с суммой target;
     * каждый кандидат можно брать неограниченно.
     *
     * Инсайт (бэктрекинг): берём элемент и остаёмся на том же индексе i
     * (разрешаем повтор), либо идём вперёд (убирает дубликаты-перестановки).
     * После сортировки c[i] > remain даёт ранний break.
     *
     * Время ~O(N^(T/M+1)), память O(T/M) на стек рекурсии.
     */
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(int[] c, int remain, int start,
                           List<Integer> path, List<List<Integer>> res) {
        if (remain == 0) { res.add(new ArrayList<>(path)); return; }
        for (int i = start; i < c.length; i++) {
            if (c[i] > remain) break;                         // отсортировано — дальше больше
            path.add(c[i]);
            backtrack(c, remain - c[i], i, path, res);        // i (не i+1): повтор разрешён
            path.remove(path.size() - 1);
        }
    }
}
