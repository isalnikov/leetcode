/**
 * LeetCode 65 — Valid Number (Hard).
 * https://leetcode.com/problems/valid-number/
 * Accepted (Java). Арбитр: qwen4 (явный digitAfterE).
 */
package com.isalnikov.leetcode.deepseek;

public class ValidNumber {

    /**
     * Задача: проверить, является ли строка s корректной записью числа.
     *
     * Инсайт (однопроходный DFA на флажках): знак только в начале/после 'e';
     * одна точка и только в мантиссе; 'e' один и лишь после цифр; после 'e'
     * обязательна хотя бы одна цифра. Без регулярных выражений.
     *
     * Время O(n), память O(1).
     */
    public boolean isNumber(String s) {
        boolean hasDigit = false, hasDot = false, hasE = false, digitAfterE = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                if (hasE) digitAfterE = true; else hasDigit = true;
            } else if (c == '+' || c == '-') {
                if (i != 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') return false;
            } else if (c == '.') {
                if (hasDot || hasE) return false;
                hasDot = true;
            } else if (c == 'e' || c == 'E') {
                if (hasE || !hasDigit) return false;
                hasE = true;
            } else {
                return false;
            }
        }
        return hasDigit && (!hasE || digitAfterE);
    }
}
