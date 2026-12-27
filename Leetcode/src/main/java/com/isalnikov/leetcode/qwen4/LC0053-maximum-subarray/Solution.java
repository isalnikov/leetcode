/*
 * Alternative solution by qwen4-multilingual (LeetCode 53. maximum-subarray).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a475abfffeOwYSyFENpsVc3w (LC53 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 53: найти максимальную сумму непрерывного подмассива.
    //
    // Идея (алгоритм Кадане): для каждого позиции i храним cur — максимальную
    // сумму подмассива, оканчивающегося в i. Если cur + nums[i] < nums[i],
    // то накапливать невыгодно — начинаем заново с текущего элемента:
    //   cur = max(nums[i], cur + nums[i])
    // Ответ — максимум всех cur:
    //   best = max(best, cur)
    //
    // Сложность: время O(n) — один проход; память O(1) — две переменные.
    public int maxSubArray(int[] nums) {
        int cur = nums[0]; // лучшая сумма, оканчивающаяся в текущем элементе
        int best = nums[0]; // глобальный максимум
        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);
            best = Math.max(best, cur);
        }
        return best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический алгоритм Кадане: динамическое программирование с состоянием «лучший подмассив, оканчивающийся в i».
 * - Время O(n), память O(1) — оптимально, меньше по времени невозможно (нужно прочитать весь ввод).
 * - Técnica известная (стандартная задача), без подглядываний; решение написано «по памяти».
 */
