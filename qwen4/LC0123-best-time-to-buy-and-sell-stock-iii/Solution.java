/*
 * Alternative solution by qwen4-multilingual (LeetCode 123. best-time-to-buy-and-sell-stock-iii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d785863aaffeqZXPuOxtHp3WVD (LC123 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 123: «Лучшее время для покупки и продажи акций III».
    // Разрешено совершить НЕ БОЛЕЕ ДВУХ сделок (без пересечения),
    // максимизировать прибыль.
    //
    // Идея (4 состояния DP):
    //   buy1  — лучшая прибыль после первой покупки (расход);
    //   sell1 — лучшая прибыль после первой продажи;
    //   buy2  — прибыль после покупки второй акции (с учётом первой сделки);
    //   sell2 — итоговая лучшая прибыль после двух сделок.
    //
    // Ключевой инсайт: обновляя sell1 ПЕРЕД buy2, разрешаем «бесплатную»
    // нулевую вторую сделку (покупка и продажа в один день), поэтому две
    // последовательные сделки корректно покрывают и одну сделку, и ноль.
    public int maxProfit(int[] prices) {
        int buy1 = Integer.MIN_VALUE; // купили 1-ю
        int sell1 = 0;                // продали 1-ю
        int buy2 = Integer.MIN_VALUE; // купили 2-ю
        int sell2 = 0;                // продали 2-ю
        for (int p : prices) {
            buy1 = Math.max(buy1, -p);
            sell1 = Math.max(sell1, buy1 + p);
            buy2 = Math.max(buy2, sell1 - p);
            sell2 = Math.max(sell2, buy2 + p);
        }
        return sell2;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический 4-состояний DP за один проход: buy1/sell1 — первая сделка, buy2/sell2 — вторая, с обновлением sell1 до buy2 это корректно покрывает 0 и 1 сделку. Сложность: время O(n), память O(1). Это известная техника (стандартное решение LeetCode 123), без подглядывания — методично выведено из рекуррентных соотношений.
 */
