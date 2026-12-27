/*
 * Alternative solution by qwen4-multilingual (LeetCode 309. best-time-to-buy-and-sell-stock-with-cooldown).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d575adf40ffeUx8k9BlnYpIHnM (LC309 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 309: «Лучшее время для покупки и продажи акций с периодом восстановления (cooldown)».
// maxProfit: у нас может быть не более одной акции в руках; после ПРОДАЖИ следующий день
// — обязательный выходной (нельзя купить на следующий день после продажи).
//
// Идея: 3-состояний DP (для каждого дня):
//   hold — максимальная прибыль, завершаясь ПОКУPKON... точнее: когда мы ВЛАДЕЕМ акцией;
//   sold — когда мы ПРОДАЛИ акцию СЕГОДНЯ;
//   rest — когда мы не владеем акцией и не продавали её сегодня (свободны / отдыхаем).
//
// Переходы за один день с ценой p:
//   sold = hold + p            // продали то, что держали
//   hold = max(hold, rest - p) // держим: либо уже держали, либо купили из состояния покоя
//   rest = max(rest, prevSold) // в покой можно попасть только из ПРОШЛОГО sold:
//                              // день после продажи — это и есть cooldown, так что
//                              // купить сегодня из вчерашней продажи нельзя.
//
// Ответ: max(sold, rest) — в конце владеть акцией невыгодно (её некуда продать).
//
// Сложность: время O(n), память O(1).
class Solution {
    public int maxProfit(int[] prices) {
        int sold = 0, rest = 0;
        int hold = Integer.MIN_VALUE; // «бесконечность» — ещё не владеем ничем
        for (int p : prices) {
            int prevSold = sold;      // состояние «продал вчера» нужно до обновления
            sold = hold + p;          // продать сегодня можно лишь из состояния hold
            hold = Math.max(hold, rest - p); // купить сегодня можно лишь из rest
            rest = Math.max(rest, prevSold); // в отдых переходим только из вчерашней продажи
        }
        return Math.max(sold, rest);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме: Классический 3-состояний DP (hold/sold/rest), свёрнутый в O(1) памяти: `hold` — владение акцией, `sold` — продажа сегодня, `rest` — покой; кулдаун обеспечен тем, что `rest` обновляется только из `prevSold`. Время O(n), память O(1). Technique — известная (стандартное решение задачи 309), без подглядываний.
 */
