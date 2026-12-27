/**
 * LeetCode 22 — Generate Parentheses (Medium).
 * https://leetcode.com/problems/generate-parentheses/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {

    /**
     * Задача: сгенерировать все правильные скобочные последовательности из n пар.
     *
     * Инсайт (бэктрекинг): '(' добавляем только при open < n; ')' — только при
     * close < open. Правила отсекают невалидные префиксы на лету, поэтому все
     * построенные строки корректны без пост-фильтрации.
     *
     * Время O(C_n * n) (C_n — число Каталана), память O(n) на стек (+ вывод).
     */
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack(res, new StringBuilder(), 0, 0, n);
        return res;
    }

    private void backtrack(List<String> res, StringBuilder sb, int open, int close, int n) {
        if (sb.length() == 2 * n) { res.add(sb.toString()); return; }
        if (open < n) {
            sb.append('('); backtrack(res, sb, open + 1, close, n); sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(')'); backtrack(res, sb, open, close + 1, n); sb.deleteCharAt(sb.length() - 1);
        }
    }
}
