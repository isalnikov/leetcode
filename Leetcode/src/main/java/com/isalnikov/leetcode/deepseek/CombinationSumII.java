/**
 * LeetCode 40 — Combination Sum II (Medium).
 * https://leetcode.com/problems/combination-sum-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSumII {

    /**
     * Задача: уникальные комбинации с суммой target; каждое число — не более раза.
     *
     * Инсайт: сортировка ставит дубликаты рядом; в бэктрекинге идём с i+1 (число
     * один раз) и пропускаем дубликаты одного уровня через (i>start && c[i]==c[i-1]).
     * break при c[i] > remain отсекает бесперспективные ветки.
     *
     * Время O(2^n), память O(n) на стек.
     */
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, target, 0, new ArrayList<>(), res);
        return res;
    }

    private void backtrack(int[] c, int remain, int start, List<Integer> cur, List<List<Integer>> res) {
        if (remain == 0) { res.add(new ArrayList<>(cur)); return; }
        for (int i = start; i < c.length; i++) {
            if (c[i] > remain) break;
            if (i > start && c[i] == c[i - 1]) continue;       // пропуск дубля уровня
            cur.add(c[i]);
            backtrack(c, remain - c[i], i + 1, cur, res);      // i+1: число один раз
            cur.remove(cur.size() - 1);
        }
    }
}
