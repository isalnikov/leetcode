/*
 * Alternative solution by qwen4-multilingual (LeetCode 41. first-missing-positive).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a70552affewjSjVWFhIXqDwO (LC41 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int firstMissingPositive(int[] nums) {
        // Задача: найти первый отсутствующий положительный элемент (41. First Missing Positive).
        // Идея: индекс как хеш — значение v из диапазона [1..n] ставим на позицию v-1
        // циклическими перестановками; затем первый i, где nums[i] != i+1, даёт ответ i+1.
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            // Ставим v на его место, пока на месте нет "правильного" значения
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int j = nums[i] - 1;
                int tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
            }
        }
        // Скан: ищем первую позицию, где нет ожидаемого значения i+1
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) return i + 1;
        }
        // Все 1..n на месте → ответ n+1
        return n + 1;
        // Сложность: время O(n) (каждый обмен фиксирует хотя бы одно значение),
        // доп. память O(1) — перестановки на месте.
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический cyclic sort (in-place hashing) — каждое значение v∈[1..n] ставится на индекс v-1 перестановками; затем линейный скан на первое несоответствие.
 * Время — O(n), дополнительная память — O(1).
 * Это известная техника из условия самой задачи (её явно требуют), без подглядываний.
 */
