/*
 * Alternative solution by qwen4-multilingual (LeetCode 122. best-time-to-buy-and-sell-stock-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7859d6e0ffemy86pPIVuqDvG3 (LC122 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // "Лучшее время для покупки и продажи акций II" (LeetCode 122).
    // Можно совершить любое число сделок, но держать не более одной акции.
    //
    // Жадная идея: любая восходящая последовательность цен
    // a < b < c ... раскладывается в сумму всех парных приростов:
    // (b - a) + (c - b) = (c - a). Значит, достаточно просуммировать
    // ВСЕ положительные разницы prices[i] - prices[i-1]: каждая такая
    // пара — «купил вчера, продал сегодня» — даёт максимум, а отрицательные
    // просто пропускаем.
    //
    // Сложность: время O(n), память O(1).
    public int maxProfit(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            int diff = prices[i] - prices[i - 1];
            if (diff > 0) {
                profit += diff;
            }
        }
        return profit;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический greedy — сумма всех положительных разностей соседних цен, так как любой рост a→c эквивалентен сумме (b−a)+(c−b).
 * Сложность: время O(n), память O(1) — оптимально, меньше нельзя.
 * Это известная техника (sum of positive diffs), без подглядываний — стандартное решение задачи 122.
 */
