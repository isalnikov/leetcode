/**
 * LeetCode 299 — Bulls and Cows (Medium).
 * https://leetcode.com/problems/bulls-and-cows/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class BullsAndCows {

    /**
     * Задача: "xAyB" — быки (совпадение позиций) и коровы (общие цифры не на месте).
     *
     * Инсайт: быки прямым проходом; коровы = sum(min(cs[d],cg[d])) - быки.
     *
     * Время O(n), память O(1).
     */
    public String getHint(String secret, String guess) {
        int bulls = 0;
        int[] cs = new int[10], cg = new int[10];
        int n = secret.length();
        for (int i = 0; i < n; i++) {
            char s = secret.charAt(i), g = guess.charAt(i);
            if (s == g) bulls++;
            cs[s - '0']++;
            cg[g - '0']++;
        }
        int totalCommon = 0;
        for (int d = 0; d < 10; d++) totalCommon += Math.min(cs[d], cg[d]);
        int cows = totalCommon - bulls;
        return bulls + "A" + cows + "B";
    }
}
