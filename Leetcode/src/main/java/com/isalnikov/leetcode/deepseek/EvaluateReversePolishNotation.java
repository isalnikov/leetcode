/**
 * LeetCode 150 — Evaluate Reverse Polish Notation (Medium).
 * https://leetcode.com/problems/evaluate-reverse-polish-notation/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class EvaluateReversePolishNotation {

    /**
     * Задача: вычислить значение RPN-выражения (деление усекает к нулю).
     *
     * Инсайт (стек): числа → в стек; оператор → снять b,a → a op b → в стек;
     * в конце один элемент — ответ.
     *
     * Время O(n), память O(n).
     */
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String t : tokens) {
            switch (t) {
                case "+" -> stack.push(stack.pop() + stack.pop());
                case "-" -> { int b = stack.pop(), a = stack.pop(); stack.push(a - b); }
                case "*" -> stack.push(stack.pop() * stack.pop());
                case "/" -> { int b = stack.pop(), a = stack.pop(); stack.push(a / b); }
                default -> stack.push(Integer.parseInt(t));
            }
        }
        return stack.pop();
    }
}
