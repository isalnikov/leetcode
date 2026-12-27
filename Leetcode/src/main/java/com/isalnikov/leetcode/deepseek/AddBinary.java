/**
 * LeetCode 67 — Add Binary (Easy).
 * https://leetcode.com/problems/add-binary/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class AddBinary {

    /**
     * Задача: сложить две двоичные строки.
     *
     * Инсайт: поразрядное сложение с конца двумя указателями и переносом carry;
     * текущий бит = sum & 1, carry = sum >> 1; результат разворачиваем.
     *
     * Время O(n+m), память O(n+m).
     */
    public String addBinary(String a, String b) {
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        StringBuilder sb = new StringBuilder();
        while (i >= 0 || j >= 0 || carry != 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            sb.append(sum & 1);
            carry = sum >> 1;
        }
        return sb.reverse().toString();
    }
}
