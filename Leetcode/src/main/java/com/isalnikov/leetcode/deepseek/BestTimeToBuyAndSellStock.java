/**
 * LeetCode 121 — Best Time to Buy and Sell Stock (Easy).
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class BestTimeToBuyAndSellStock {

    /**
     * Задача: максимизировать прибыль (купить один раз, продать в более поздний день).
     *
     * Инсайт: один проход — держим минимум цены; прибыль = price - min.
     *
     * Время O(n), память O(1).
     */
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE, best = 0;
        for (int price : prices) {
            if (price < minPrice) minPrice = price;
            else best = Math.max(best, price - minPrice);
        }
        return best;
    }
}
