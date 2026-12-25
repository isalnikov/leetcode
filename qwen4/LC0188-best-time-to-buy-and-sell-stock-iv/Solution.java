/*
 * Alternative solution by qwen4-multilingual (LeetCode 188. best-time-to-buy-and-sell-stock-iv).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77865c5bffeebyJUO3pqz1xjD (LC188 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 188: "Лучшее время для покупки и продажи акции IV".
// Разрешено совершить не более k сделок (без пересечения:
// нельзя купить, пока предыдущая сделка не закрыта).
// Найти максимальную суммарную прибыль.
//
// Идея:
// 1) Если k >= n/2, каждое возрастание можно захватить:
//    это неограниченное число сделок — жадно суммируем
//    положительные разницы цен (классическая задача 122).
// 2) Иначе — классический DP с сделками:
//    buy[j]  — макс. баланс, если сейчас открыта j-я покупка;
//    sell[j] — макс. баланс после закрытия j сделок.
//    buy[j]  = max(buy[j],  sell[j-1] - p)
//    sell[j] = max(sell[j], buy[j]  + p)
//    Обновляем в этом порядке, чтобы одна цена не
//    закрывала и открывала сделку дважды (покупка
//    на той же цене — тривиально допустимо).
//
// Сложность: время O(n * min(k, n/2)), память O(k).
class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        if (n < 2 || k <= 0) return 0;

        // Если сделок не меньше, чем полминимума — хватает жадности.
        if (k >= n / 2) {
            int profit = 0;
            for (int i = 1; i < n; i++) {
                if (prices[i] > prices[i - 1]) {
                    profit += prices[i] - prices[i - 1];
                }
            }
            return profit;
        }

        // DP: buy[j] — лучший баланс при открытой j-й покупке,
        // sell[j] — лучший баланс после j закрытых сделок.
        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        // buy[j] держим «очень отрицательным», sell[j] = 0.
        for (int j = 1; j <= k; j++) {
            buy[j] = Integer.MIN_VALUE / 2;
        }

        for (int p : prices) {
            for (int j = 1; j <= k; j++) {
                buy[j] = Math.max(buy[j], sell[j - 1] - p);
                sell[j] = Math.max(sell[j], buy[j] + p);
            }
        }
        return sell[k];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: при k ≥ n/2 задача сводится к жадному суммированию положительных приращений (лимит сделок невязък); иначе — DP по состояниям «куплено/продано для каждой из k сделок» с обновлением за O(k) на цену.
 * Сложность: время O(n·min(k, n/2)), память O(k) — оптимально для стандартного решения.
 * Использована известная техника (задача 122 + классический «k-slägar» DP), без подглядываний.
 */
