/*
 * Alternative solution by qwen4-multilingual (LeetCode 121. best-time-to-buy-and-sell-stock).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d785b493fffeBlgH2OzUYgdbUP (LC121 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int maxProfit(int[] prices) {
        // Задача: купить один раз и продать в ПОЗДНЕЙший день, максимизировав прибыль.
        // Идея: одним проходом храним минимальную цену, купленную до текущего дня,
        // и для каждой цены считаем прибыль price - min.
        // Сложность: время O(n), память O(1).
        int minPrice = Integer.MAX_VALUE;
        int profit = 0;
        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price; // обновляем минимум — лучший "день покупки"
            } else {
                profit = Math.max(profit, price - minPrice); // продажа сегодня
            }
        }
        return profit;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: один проход с отслеживанием минимальной цены до текущего дня; для каждой цены проверяется прибыль при продаже сегодня.
 * Сложность: O(n) по времени, O(1) по памяти — оптимально для данной задачи.
 * Это классический стандартный приём (Kadane-подобный «минимум префикса»), без подглядываний — известное решение задачи.
 */
