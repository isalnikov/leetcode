/**
 * LeetCode 227 — Basic Calculator II (Medium).
 * https://leetcode.com/problems/basic-calculator-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class BasicCalculatorII {

    /**
     * Задача: вычислить выражение с +, -, *, / (без скобок); приоритет * //.
     *
     * Инсайт (стек + отложенный оператор): + / - кладут слагаемое (со знаком) в стек;
     * * / сразу сворачивают верхушку стека с текущим числом.
     *
     * Время O(n), память O(n).
     */
    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int num = 0;
        char op = '+';
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) num = num * 10 + (c - '0');
            if ((!Character.isDigit(c) && c != ' ') || i == s.length() - 1) {
                switch (op) {
                    case '+': stack.push(num); break;
                    case '-': stack.push(-num); break;
                    case '*': stack.push(stack.pop() * num); break;
                    case '/': stack.push(stack.pop() / num); break;
                }
                op = c;
                num = 0;
            }
        }
        int res = 0;
        for (int v : stack) res += v;
        return res;
    }
}
