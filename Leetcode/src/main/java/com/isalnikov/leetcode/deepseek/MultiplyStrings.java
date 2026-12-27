/**
 * LeetCode 43 — Multiply Strings (Medium).
 * https://leetcode.com/problems/multiply-strings/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MultiplyStrings {

    /**
     * Задача: перемножить две числовые строки (до 200 цифр) без BigInteger.
     *
     * Инсайт (школьное умножение): произведение цифр num1[i]*num2[j] добавляется
     * в позицию i+j+1, перенос уходит в i+j. Аккумулируем в int[m+n].
     *
     * Время O(m*n), память O(m+n).
     */
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";
        int m = num1.length(), n = num2.length();
        int[] res = new int[m + n];
        for (int i = m - 1; i >= 0; i--) {
            int d1 = num1.charAt(i) - '0';
            for (int j = n - 1; j >= 0; j--) {
                int d2 = num2.charAt(j) - '0';
                int sum = d1 * d2 + res[i + j + 1];
                res[i + j + 1] = sum % 10;
                res[i + j] += sum / 10;
            }
        }
        StringBuilder sb = new StringBuilder();
        int k = 0;
        while (k < res.length && res[k] == 0) k++;
        for (; k < res.length; k++) sb.append(res[k]);
        return sb.toString();
    }
}
