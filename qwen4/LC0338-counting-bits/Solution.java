/*
 * Alternative solution by qwen4-multilingual (LeetCode 338. counting-bits).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56e71344ffeOvxzU4FPojs5Oe (LC338 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int[] countBits(int n) {
        // Задача: для каждого i от 0 до n вернуть число единиц в двоичной записи i.
        // Битовое DP: i >> 1 — это i без последней единицы, а (i & 1) — сама последняя.
        // Т.е. ans[i] = ans[i/2] + последняя_бит; уже посчитанные половины переиспользуются.
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            ans[i] = ans[i >> 1] + (i & 1);
        }
        return ans;
        // Сложность: время O(n), память O(1) сверх выходного массива.
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: битовое DP — число единиц i равно количеству единиц в i>>1 плюс младший бит i&1.
 * Это известная стандартная техника для 338, не подглядывал.
 * Время O(n), дополнительная память O(1).
 */
