/**
 * LeetCode 736 — Parse Lisp Expression (Hard).
 * https://leetcode.com/problems/parse-lisp-expression/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * все 4 примера + 10 доп. тестов — PASS.
 *
 * ЧТО: вычислить Lisp-выражение (числа, переменные, add/mult/let со скоупами).
 *
 * ПОЧЕМУ: рекурсивный разбор подстроки [start,end) + стек скоупов; let создаёт
 * новый скоуп; переменная ищется от внутреннего к внешнему; splitTopLevel
 * режет аргументы по глубине скобок.
 *
 * КАК: eval: '(' → add/mult/let; иначе число или поиск переменной.
 *
 * МИНИ-ПРИМЕР "(let x 2 (mult x (let x 3 y 4 (add x y))))" → 14;
 *   "(let x 1 y 2 x (add x y) (add x y))" → 5.
 *
 * Время O(n^2) в худшем, память O(n).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParseLispExpression {

    /**
     * Задача: вычислить Lisp-подобное выражение.
     */
    public int evaluate(String expression) {
        List<Map<String, Integer>> scopes = new ArrayList<>();
        scopes.add(new HashMap<>());
        return eval(expression, 0, expression.length(), scopes);
    }

    private int eval(String s, int start, int end, List<Map<String, Integer>> scopes) {
        while (start < end && s.charAt(start) == ' ') start++;
        while (start < end && s.charAt(end - 1) == ' ') end--;

        if (s.charAt(start) != '(') {
            String token = s.substring(start, end);
            if (isNumber(token)) {
                return Integer.parseInt(token);
            }
            for (int i = scopes.size() - 1; i >= 0; i--) {
                Integer value = scopes.get(i).get(token);
                if (value != null) {
                    return value;
                }
            }
            throw new IllegalArgumentException("Unknown variable: " + token);
        }

        List<int[]> args = splitTopLevel(s, start + 1, end - 1);
        String op = s.substring(args.get(0)[0], args.get(0)[1]);

        if (op.equals("add")) {
            int a = eval(s, args.get(1)[0], args.get(1)[1], scopes);
            int b = eval(s, args.get(2)[0], args.get(2)[1], scopes);
            return a + b;
        }

        if (op.equals("mult")) {
            int a = eval(s, args.get(1)[0], args.get(1)[1], scopes);
            int b = eval(s, args.get(2)[0], args.get(2)[1], scopes);
            return a * b;
        }

        scopes.add(new HashMap<>());
        int last = args.size() - 1;
        for (int i = 1; i < last; i += 2) {
            String var = s.substring(args.get(i)[0], args.get(i)[1]);
            int value = eval(s, args.get(i + 1)[0], args.get(i + 1)[1], scopes);
            scopes.get(scopes.size() - 1).put(var, value);
        }
        int result = eval(s, args.get(last)[0], args.get(last)[1], scopes);
        scopes.remove(scopes.size() - 1);
        return result;
    }

    private List<int[]> splitTopLevel(String s, int start, int end) {
        List<int[]> parts = new ArrayList<>();
        int i = start;
        while (i < end) {
            while (i < end && s.charAt(i) == ' ') i++;
            if (i >= end) break;
            int j = i;
            if (s.charAt(i) == '(') {
                int depth = 0;
                do {
                    char c = s.charAt(j);
                    if (c == '(') {
                        depth++;
                    } else if (c == ')') {
                        depth--;
                    }
                    j++;
                } while (j < end && depth > 0);
            } else {
                while (j < end && s.charAt(j) != ' ' && s.charAt(j) != '(' && s.charAt(j) != ')') {
                    j++;
                }
            }
            parts.add(new int[]{i, j});
            i = j;
        }
        return parts;
    }

    private boolean isNumber(String token) {
        char c = token.charAt(0);
        return c == '-' || (c >= '0' && c <= '9');
    }
}
