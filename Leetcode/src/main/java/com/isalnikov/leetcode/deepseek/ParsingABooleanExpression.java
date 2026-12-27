/**
 * LeetCode 1106 — Parsing A Boolean Expression (Hard).
 * https://leetcode.com/problems/parsing-a-boolean-expression/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры true/true/false/false + 20 000 случайных тестов против рекурсивного
 * эталона, вложенность 20000 — 0.7 мс.
 *
 * ЧТО: вычислить выражение с 't','f','!()','&(...)','|(...)'; длина <= 2e4.
 *
 * ПОЧЕМУ: стек вместо рекурсии (глубина 2e4 → StackOverflow); на ')' собираем
 * значения до '(' (hasTrue/hasFalse), достаём оператор, применяем: '!' — !hasTrue,
 * '&' — !hasFalse, '|' — hasTrue; результат 't'/'f' обратно в стек.
 *
 * МИНИ-ПРИМЕР: "!(f)" → t → true; "|(&(t,f,t),!(t))": & → f, ! → f, |(f,f) → false.
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class ParsingABooleanExpression {

    /**
     * Итеративное вычисление выражения на стеке.
     */
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == ',') {
                continue;
            }
            if (c == 't' || c == 'f' || c == '!' || c == '&' || c == '|' || c == '(') {
                stack.push(c);
                continue;
            }
            boolean hasTrue = false;
            boolean hasFalse = false;
            while (stack.peek() != '(') {
                char value = stack.pop();
                if (value == 't') {
                    hasTrue = true;
                } else {
                    hasFalse = true;
                }
            }
            stack.pop();
            char op = stack.pop();
            boolean result;
            if (op == '!') {
                result = !hasTrue;
            } else if (op == '&') {
                result = !hasFalse;
            } else {
                result = hasTrue;
            }
            stack.push(result ? 't' : 'f');
        }
        return stack.peek() == 't';
    }
}
