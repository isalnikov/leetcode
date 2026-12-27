/**
 * LeetCode 726 — Number of Atoms (Hard).
 * https://leetcode.com/problems/number-of-atoms/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * все примеры и доп. кейсы прошли.
 *
 * ЧТО: хим. формула → атомы по алфавиту с количеством (единицу не пишем).
 *
 * ПОЧЕМУ: стек TreeMap-ов (контексты): '(' → push; ')' → множитель (по умолч. 1),
 * pop, умножение и слияние в родителя; атом = Заглавная + строчные + число →
 * merge в верхнюю карту; TreeMap сортирует по алфавиту.
 *
 * КАК: один проход по строке; вывод: имя + count если > 1.
 *
 * МИНИ-ПРИМЕР "K4(ON(SO3)2)2": K4; '('; O,N; '('; SO3; ')'*2 → S2O6 → O7N1S2;
 *   ')'*2 → K4N2O14S4.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.TreeMap;

public class NumberOfAtoms {

    /**
     * Задача: подсчёт атомов в химической формуле.
     */
    public String countOfAtoms(String formula) {
        Deque<TreeMap<String, Integer>> stack = new ArrayDeque<>();
        stack.push(new TreeMap<>());
        int n = formula.length();
        int i = 0;

        while (i < n) {
            char c = formula.charAt(i);

            if (c == '(') {
                stack.push(new TreeMap<>());
                i++;
            } else if (c == ')') {
                i++;
                int start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    i++;
                }
                int multiplier = (start == i) ? 1 : Integer.parseInt(formula.substring(start, i));

                TreeMap<String, Integer> current = stack.pop();
                TreeMap<String, Integer> parent = stack.peek();
                for (Map.Entry<String, Integer> entry : current.entrySet()) {
                    parent.merge(entry.getKey(), entry.getValue() * multiplier, Integer::sum);
                }
            } else {
                int start = i;
                i++;
                while (i < n && Character.isLowerCase(formula.charAt(i))) {
                    i++;
                }
                String atom = formula.substring(start, i);

                int countStart = i;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    i++;
                }
                int count = (countStart == i) ? 1 : Integer.parseInt(formula.substring(countStart, i));

                stack.peek().merge(atom, count, Integer::sum);
            }
        }

        StringBuilder result = new StringBuilder();
        for (Map.Entry<String, Integer> entry : stack.pop().entrySet()) {
            result.append(entry.getKey());
            if (entry.getValue() > 1) {
                result.append(entry.getValue());
            }
        }
        return result.toString();
    }
}
