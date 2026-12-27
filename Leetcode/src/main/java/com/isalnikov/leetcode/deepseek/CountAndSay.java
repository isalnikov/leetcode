/**
 * LeetCode 38 — Count and Say (Medium).
 * https://leetcode.com/problems/count-and-say/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class CountAndSay {

    /**
     * Задача: countAndSay(1)="1"; countAndSay(n) = run-length encoding
     * от countAndSay(n-1).
     *
     * Инсайт: строим итеративно от "1", n-1 раз применяя RLE — идём по строке,
     * считаем длину серии одинаковых цифр и дописываем «количество + цифра».
     *
     * Время O(n*L) суммарно, память O(L).
     */
    public String countAndSay(int n) {
        String s = "1";
        for (int step = 1; step < n; step++) {
            StringBuilder sb = new StringBuilder();
            int len = s.length();
            for (int i = 0; i < len; ) {
                char c = s.charAt(i);
                int j = i;
                while (j < len && s.charAt(j) == c) j++;
                sb.append(j - i).append(c);
                i = j;
            }
            s = sb.toString();
        }
        return s;
    }
}
