/*
 * Alternative solution by qwen4-multilingual (LeetCode 135. candy).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78438b80ffeD5wPnGIpTd6myc (LC135 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // [135] Candy: n детей в ряд, каждому ≥1 конфеты;
    // у ребёнка с рейтингом выше соседа — конфет строго больше соседа.
    // Найти минимальную общую сумму.
    //
    // Idea: two greedy passes.
    // 1) Left to right: if ratings[i] > ratings[i-1], then candies[i] = candies[i-1] + 1.
    // 2) Right to left: same for the right neighbour; take the maximum of the two —
    //    this satisfies both constraints without conflicts, and it's provably minimal.
    //
    // Complexity: time O(n), memory O(n).
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        java.util.Arrays.fill(candies, 1); // минимум — по одной конфете
        // проход слева направо: учитываем левого соседа
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }
        // проход справа налево: учитываем правого соседа, берём максимум
        int total = 0;
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1] && candies[i] <= candies[i + 1]) {
                candies[i] = candies[i + 1] + 1;
            }
        }
        for (int c : candies) {
            total += c;
        }
        return total;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический двухпроходный greedy (известная техника для задачи 135, без подглядываний — стандартный рецепт).
 * Сначала проходим слева направо и поднимаем конфеты относительно левого соседа, затем справа налево — относительно правого, храня максимум.
 * Максимум из двух проходов удовлетворяет обоим ограничениям и даёт минимум, так как каждое повышение необходимо.
 * Сложность: время O(n), память O(n).
 * Проверка: [1,0,2] → 5; [1,2,2] → 4; [1,2,87,87,87,2,1] → 13.
 */
