/**
 * LeetCode 124 — Best Time to Buy and Sell Stock IV (Hard).
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode;

import java.util.Arrays;

public class BestTimeToBuyAndSellStockIV {

    /**
     * Задача: не более k непересекающихся сделок; максимизировать прибыль.
     *
     * Инсайт: если k >= n/2 — жадно суммируем все положительные разницы; иначе
     * DP с массивами buy[0..k]/sell[0..k] (buy[j]=max(buy[j],sell[j-1]-p),
     * sell[j]=max(sell[j],buy[j]+p)); ответ — sell[k].
     *
     * Время O(n*k), память O(k).
     */
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        if (n < 2) return 0;
        if (k >= n / 2) {
            int profit = 0;
            for (int i = 1; i < n; i++) if (prices[i] > prices[i - 1]) profit += prices[i] - prices[i - 1];
            return profit;
        }
        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE / 2);
        for (int p : prices) {
            for (int j = 1; j <= k; j++) {
                buy[j] = Math.max(buy[j], sell[j - 1] - p);
                sell[j] = Math.max(sell[j], buy[j] + p);
            }
        }
        return sell[k];
    }
}
