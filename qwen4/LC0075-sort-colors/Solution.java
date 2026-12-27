/*
 * Alternative solution by qwen4-multilingual (LeetCode 75. sort-colors).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a240c15ffeK32tVKS3yTEBmo (LC75 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 75: отсортировать массив из 0, 1 и 2 на месте,
    // в идеале за один проход, без сортировки из библиотеки.
    //
    // Идея (алгоритм «флагов Нидерландов», Дейкстра): три указателя
    //   lo — граница нулей:   [0, lo)      — все нули
    //   i  — текущий элемент
    //   hi — граница двоек:   (hi, n-1]    — все двойки
    //   [lo, i) — единицы.
    // Если nums[i]==0 — меняем с nums[lo], расширяем зону нулей, i++ (после
    // обмена с nums[lo] там гарантированно 1, поэтому можно не сдвигать i).
    // Если nums[i]==1 — просто идём дальше.
    // Если nums[i]==2 — меняем с nums[hi], hi--, i НЕ сдвигаем: пришедший
    // из зоны [i, hi) элемент ещё не исследован.
    //
    // Сложность: время O(n) — один проход; память O(1).
    public void sortColors(int[] nums) {
        int lo = 0;          // граница нулей
        int i = 0;           // текущий элемент
        int hi = nums.length - 1; // граница двоек
        while (i <= hi) {
            if (nums[i] == 0) {
                swap(nums, lo++, i++);
            } else if (nums[i] == 2) {
                swap(nums, i, hi--);
            } else {
                i++;
            }
        }
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический алгоритм «флагов Нидерландов» с тремя указателями (lo/mid/hi) — известная техника Дейкстры, не подглядывал.
 * Массив проходится ровно один раз: нули обмениваются влево, двойки — вправо, единица остаётся на месте.
 * Сложность: время O(n), дополнительная память O(1), без использования библиотечной сортировки.
 */
