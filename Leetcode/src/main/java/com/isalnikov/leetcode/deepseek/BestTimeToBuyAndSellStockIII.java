/**
 * LeetCode 123 — Best Time to Buy and Sell Stock III (Hard).
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class BestTimeToBuyAndSellStockIII {

    /**
     * Задача: не более двух непересекающихся сделок; максимизировать прибыль.
     *
     * Инсайт (DP из 4 состояний): buy1/sell1 (первая сделка), buy2/sell2 (вторая),
     * обновляются за один проход; ответ — sell2.
     *
     * Время O(n), память O(1).
     */
    public int maxProfit(int[] prices) {
        int buy1 = -prices[0], sell1 = 0, buy2 = -prices[0], sell2 = 0;
        for (int i = 1; i < prices.length; i++) {
            int p = prices[i];
            buy1  = Math.max(buy1, -p);
            sell1 = Math.max(sell1, buy1 + p);
            buy2  = Math.max(buy2, sell1 - p);
            sell2 = Math.max(sell2, buy2 + p);
        }
        return sell2;
    }
}
