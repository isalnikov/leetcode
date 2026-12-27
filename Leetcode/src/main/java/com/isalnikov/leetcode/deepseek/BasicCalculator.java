/**
 * LeetCode 224 — Basic Calculator (Medium).
 * https://leetcode.com/problems/basic-calculator/
 * Accepted (Java). Арбитр: local-deepseek (корректный стек; у другого кандидата баг).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class BasicCalculator {

    /**
     * Задача: вычислить выражение с '+', '-', скобками, пробелами, неотрицательными числами.
     *
     * Инсайт (стек): на '(' пушим (result, sign), сбрасываем result=0, sign=1;
     * на ')' извлекаем и приклеиваем savedResult + savedSign*result.
     *
     * Время O(n), память O(n).
     */
    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0, sign = 1, num = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                num = num * 10 + (c - '0');
            } else if (c == '+' || c == '-') {
                result += sign * num;
                num = 0;
                sign = (c == '+') ? 1 : -1;
            } else if (c == '(') {
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                result += sign * num;
                num = 0;
                int savedSign = stack.pop();
                int savedResult = stack.pop();
                result = savedResult + savedSign * result;
            }
        }
        return result + sign * num;
    }
}
