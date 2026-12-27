/**
 * LeetCode 306 — Additive Number (Medium).
 * https://leetcode.com/problems/additive-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class AdditiveNumber {

    /**
     * Задача: разбить строку цифр на аддитивную последовательность (>=3 чисел,
     * каждое = сумма двух предыдущих; без ведущих нулей кроме "0").
     *
     * Инсайт: перебор первых двух (суффиксы без ведущих нулей) + жадная проверка
     * строковым сложением (числа до 200 цифр).
     *
     * Время O(n³), память O(n).
     */
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        for (int i = 1; i < n; i++) {
            if (i > 1 && num.charAt(0) == '0') break;
            for (int j = i + 1; j < n; j++) {
                if (j - i > 1 && num.charAt(i) == '0') break;
                String prev2 = num.substring(0, i);
                String prev1 = num.substring(i, j);
                int pos = j;
                while (pos < n) {
                    String next = add(prev2, prev1);
                    if (pos + next.length() > n || !num.regionMatches(pos, next, 0, next.length())) break;
                    pos += next.length();
                    prev2 = prev1;
                    prev1 = next;
                    if (pos == n) return true;
                }
            }
        }
        return false;
    }

    private String add(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            sb.append(sum % 10);
            carry = sum / 10;
        }
        return sb.reverse().toString();
    }
}
