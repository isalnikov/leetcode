/**
 * LeetCode 135 — Candy (Hard).
 * https://leetcode.com/problems/candy/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class Candy {

    /**
     * Задача: минимум конфет (каждому ≥1; у ребёнка с рейтингом выше соседа — больше).
     *
     * Инсайт (два жадных прохода): слева направо и справа налево; итог = max по каждому
     * ребёнку — оба ограничения выполнены, сумма минимальна.
     *
     * Время O(n), память O(n).
     */
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        Arrays.fill(candies, 1);
        for (int i = 1; i < n; i++)
            if (ratings[i] > ratings[i - 1]) candies[i] = candies[i - 1] + 1;
        for (int i = n - 2; i >= 0; i--)
            if (ratings[i] > ratings[i + 1]) candies[i] = Math.max(candies[i], candies[i + 1] + 1);
        int total = 0;
        for (int c : candies) total += c;
        return total;
    }
}
