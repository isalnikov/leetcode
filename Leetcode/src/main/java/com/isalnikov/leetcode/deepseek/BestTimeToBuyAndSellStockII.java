/**
 * LeetCode 122 — Best Time to Buy and Sell Stock II (Medium).
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class BestTimeToBuyAndSellStockII {

    /**
     * Задача: неограниченно сделок, но не более одной акции; максимизировать прибыль.
     *
     * Инсайт (жадность): любой рост раскладывается в сумму соседних приростов —
     * суммируем все положительные разницы prices[i] - prices[i-1].
     *
     * Время O(n), память O(1).
     */
    public int maxProfit(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            int diff = prices[i] - prices[i - 1];
            if (diff > 0) profit += diff;
        }
        return profit;
    }
}
