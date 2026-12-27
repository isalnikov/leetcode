/*
 * Alternative solution by qwen4-multilingual (LeetCode 287. find-the-duplicate-number).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d578b7bd7ffe7P9xy7SXHQpfSA (LC287 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 287: в массиве из n+1 чисел, каждое в [1, n], ровно одно дубликат.
    // Найти его без изменения массива и за O(1) доп. памяти.
    //
    // Идея (алгоритм Флойда, «черепаха и заяц»):
    // Массив — это связный список: из узла i можно перейти в nums[i].
    // Так как есть дубликат, из двух разных индексов ведёт ребро в одно и то же
    // значение => в списке есть цикл, и вход цикла — это и есть дубликат.
    //
    // Сложность: время O(n), память O(1).
    public int findDuplicate(int[] nums) {
        // Фаза 1: ищем точку встречи черепахи и зайца внутри цикла.
        int slow = nums[0];
        int fast = nums[0];
        do {
            slow = nums[slow];          // шаг на 1
            fast = nums[nums[fast]];    // шаг на 2
        } while (slow != fast);

        // Фаза 2: ищем вход в цикл.
        // Ставим черепаху в начало (индекс 0) и двигаем обоих на 1 шаг:
        // они встретятся ровно во входе цикла = в дубликате.
        slow = 0;
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Классический алгоритм Флойда (подход Флойда поиска цикла в связном списке) — известная техника, не подглядывал.
 * Массив трактуется какlinked-список `i -> nums[i]`; дубликат = вход цикла.
 * Фаза 1: встреча черепахи и зайца внутри цикла; фаза 2: сброс `slow = 0` и совместное движение на 1 шаг даёт вход цикла.
 * Время O(n), память O(1), массив не изменяется.
 */
