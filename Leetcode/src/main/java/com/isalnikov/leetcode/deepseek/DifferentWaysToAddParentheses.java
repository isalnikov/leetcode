/**
 * LeetCode 241 — Different Ways to Add Parentheses (Medium).
 * https://leetcode.com/problems/different-ways-to-add-parentheses/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DifferentWaysToAddParentheses {

    private Map<String, List<Integer>> memo = new HashMap<>();

    /**
     * Задача: все результаты расстановки скобок в выражении +,-,*.
     *
     * Инсайт (D&C + мемоизация): режем по каждому оператору, комбинируем все пары;
     * кэш по подстроке убирает повторные вычисления.
     *
     * Время O(C(n)) (числа Каталана), память O(n²) подзадач.
     */
    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> cached = memo.get(expression);
        if (cached != null) return cached;
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < expression.length(); i++) {
            char op = expression.charAt(i);
            if (op == '+' || op == '-' || op == '*') {
                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));
                for (int a : left) {
                    for (int b : right) {
                        if (op == '+') result.add(a + b);
                        else if (op == '-') result.add(a - b);
                        else result.add(a * b);
                    }
                }
            }
        }
        if (result.isEmpty()) result.add(Integer.parseInt(expression));
        memo.put(expression, result);
        return result;
    }
}
