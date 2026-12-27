/*
 * Alternative solution by qwen4-multilingual (LeetCode 209. minimum-size-subarray-sum).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d771d1c5bffeag1cnaplG1sCuE (LC209 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 209: минимальная длина непрерывного подмассива,
    // сумма которого >= target; если такого нет — вернуть 0.
    //
    // Идея: все числа положительные, поэтому сумма монотонно
    // растёт при расширении окна и убывает при сужении слева.
    // Это позволяет использовать скользящее окно (two pointers) за O(n):
    //двигаем правую границу, добавляя элемент в сумму;
    //пока сумма >= target — фиксируем ответ, сжимаем окно слева.
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int left = 0;          // левая граница окна
        int sum = 0;           // сумма элементов в текущем окне
        int best = Integer.MAX_VALUE; // минимальная длина (до тех пор — «бесконечность»)

        for (int right = 0; right < n; right++) {
            sum += nums[right];              // расширяем окно справа
            while (sum >= target) {          // окно уже подходит — пытаемся сжать
                best = Math.min(best, right - left + 1);
                sum -= nums[left++];         // убираем элемент слева
            }
        }

        return best == Integer.MAX_VALUE ? 0 : best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: классическое скользящее окно (два указателя), подходящее, т.к. все элементы положительны и сумма ведёт себя монотонно.
 * - Сложность: время O(n) — каждый элемент входит и выходит из окна не более одного раза; память O(1).
 * - Technique: стандартная известная техника sliding window, ничего не подглядывал.
 */
