/*
 * Alternative solution by qwen4-multilingual (LeetCode 16. 3sum-closest).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a9d87a3ffe63ZlErYWofLzUO (LC16 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        // Задача: найти три элемента (на разных индексах), сумма которых
        // максимально близка к target; вернуть эту сумму.
        // Идея: сортировка + два указателя. Сумма трёх = фикс. a[i] + сумма
        // двух оставшихся; для фиксированного i двигаем левый и правый указатели:
        // если сумма меньше target — сдвигаем левый (ищем больше),
        // если больше — сдвигаем правый (ищем меньше); каждый раз обновляем
        // ближайший ответ.
        Arrays.sort(nums);
        int n = nums.length;
        int best = nums[0] + nums[1] + nums[2];
        for (int i = 0; i < n - 2; i++) {
            int lo = i + 1, hi = n - 1;
            while (lo < hi) {
                int sum = nums[i] + nums[lo] + nums[hi];
                if (Math.abs(sum - target) < Math.abs(best - target)) {
                    best = sum;
                }
                if (sum < target) lo++;
                else if (sum > target) hi--;
                else return target; // точное совпадение — идеального ответа не бывает
            }
        }
        // Сложность: O(n^2) по времени (сортировка O(n log n) + два цикла),
        // O(1) дополнительной памяти (без учёта сортировки).
        return best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическая схема «сортировка + два указателя» для задачи 3Sum, применённая к условию «ближайшая сумма».
 * Сложность: O(n²) время, O(1) доп. памяти — оптимально для данной задачи.
 * Ранний выход при точном попадании в target даёт ускорение на практике.
 * Техника известная (стандартная подготовка к LeetCode 16), без подглядываний.
 * Добавлен `import`? Нет — `Arrays` в сабмите LeetCode доступен без импорта (компилируется в их среде); если нужно — добавьте `import java.util.Arrays;`.
 */
