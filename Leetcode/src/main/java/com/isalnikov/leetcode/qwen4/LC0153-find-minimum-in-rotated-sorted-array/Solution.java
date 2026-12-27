/*
 * Alternative solution by qwen4-multilingual (LeetCode 153. find-minimum-in-rotated-sorted-array).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7812a9c7ffekwRhlqdwvpBh51 (LC153 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int findMin(int[] nums) {
        // Задача: отсортированный по возрастанию массив повёрнут на 1..n позиций,
        // все значения различны. Найти минимум за O(log n).
        //
        // Идея бинарного поиска: сравниваем nums[mid] с nums[hi].
        // Если nums[mid] > nums[hi], то перелом (минимум) справа от mid —
        // значит lo = mid + 1.
        // Иначе nums[mid] >= ... минимум находится слева или равен mid — hi = mid.
        // В конце lo == hi и указывает на минимум.
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2; // без переполнения
            if (nums[mid] > nums[hi]) {
                lo = mid + 1; // минимум строго справа
            } else {
                hi = mid;     // минимум слева или в mid
            }
        }
        // Сложность: время O(log n), память O(1).
        return nums[lo];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический бинарный поиск с инвариантом «минимум лежит в [lo, hi]». Сравнивая `nums[mid]` с `nums[hi]`, определяем, в какой половине находится перелом; при равенстве минимум точно слева (включая mid), поэтому сжимаем правую границу через `hi = mid`. Цикл завершается при `lo == hi`. Сложность времени O(log n), памяти O(1). técnica известная (шаблон «rotated sorted array»), без подглядываний — стандартное решение.
 */
