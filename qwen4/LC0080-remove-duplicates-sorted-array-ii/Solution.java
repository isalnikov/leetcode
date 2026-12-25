/*
 * Alternative solution by qwen4-multilingual (LeetCode 80. remove-duplicates-sorted-array-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a1c0055ffepBIxGU1QfPVH3S (LC80 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int removeDuplicates(int[] nums) {
        // Задача 80: отсортированный массив, каждое значение встречается
        // не более 2 раз. Удаляем дубликаты на месте (O(1) памяти).
        //
        // Идея: write — индекс следующей позиции записи.
        // Записываем nums[i], пока в записи меньше 2 элементов
        // (write < 2) или текущий элемент отличается от(nums[write-2]):
        // если равны — третий дубликат пропускаем.
        //
        // Сложность: время O(n), память O(1).
        int write = 0;
        for (int x : nums) {
            if (write < 2 || x != nums[write - 2]) {
                nums[write++] = x;
            }
        }
        return write;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: двух указателей — читаем массив целиком, пишем по индексу `write` только допустимые элементы (не больше двух одинаковых подряд). Условие `x != nums[write-2]` гарантирует, что третий дубликат отсекается. Сложность: O(n) по времени, O(1) дополнительной памяти — оптимально для задачи. Это стандартная известная техника (two-pointer / write-index), без подглядываний; реализую «с нуля».
 */
