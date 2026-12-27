/**
 * LeetCode 309 — Best Time to Buy and Sell Stock with Cooldown (Medium).
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class BestTimeToBuyAndSellStockWithCooldown {

    /**
     * Задача: макс. прибыль; не более одной акции; после продажи — день отдыха.
     *
     * Инсайт (3-state DP): sold=hold+p; hold=max(hold,rest-p); rest=max(rest,prevSold).
     *
     * Время O(n), память O(1).
     */
    public int maxProfit(int[] prices) {
        int sold = 0, rest = 0;
        int hold = Integer.MIN_VALUE;
        for (int p : prices) {
            int prevSold = sold;
            sold = hold + p;
            hold = Math.max(hold, rest - p);
            rest = Math.max(rest, prevSold);
        }
        return Math.max(sold, rest);
    }
}
