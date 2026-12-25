/*
 * Alternative solution by qwen4-multilingual (LeetCode 33. search-in-rotated-sorted-array).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a7cc976ffebvELhX7qhE04N9 (LC33 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 33 (LeetCode, Medium): «Поиск в повёрнутом отсортированном массиве».
// nums отсортирован по возрастанию (значения уникальны), но повёрнут
// на неизвестный индекс. Найти индекс target за O(log n), иначе -1.
//
// Идея: на каждой итерации бинарного поиска половина (левая или правая)
// ВСЕГДА отсортирована. Сравнивая nums[left] и nums[mid], определяем,
// какая половина отсортирована; затем проверяем, попадает ли target
// в эту отсортированную половину, и сужаем диапазон соответствующим
// образом — стандартный бинарный поиск с определением отсортированной части.
class Solution {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2; // без переполнения
            if (nums[mid] == target) {
                return mid; // нашли — возвращаем индекс
            }
            if (nums[left] <= nums[mid]) {
                // левая половина [left, mid] отсортирована
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1; // target в левой половине
                } else {
                    left = mid + 1;  // ищем в правой
                }
            } else {
                // правая половина [mid, right] отсортирована
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;  // target в правой половине
                } else {
                    right = mid - 1; // ищем в левой
                }
            }
        }
        return -1; // target не найден
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Компилируется, все тесты прошли (включая примеры из условия, `[1]`, `[3,1]`, отсортированный без повorота).
 *
 * **1. Код для вставки на LeetCode:**
 *
 *
 *
 * **2. Резюме:**
 * - Классический изменённый бинарный поиск: на каждой итерации хотя бы одна половина отсортирована; по сравнению `nums[left] <= nums[mid]` определяем её и проверяем, попадает ли `target` в неё.
 * - Сложность: время O(log n), память O(1) — соответствует требованию.
 * - Приём стандартный/известный (модифицированный бинарный поиск для повёрнутого массива), без подсказок извне; граничные случаи (`[1]`, без повorота, `3,1`) проверены локальным прогоном.
 */
