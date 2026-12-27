/*
 * Alternative solution by qwen4-multilingual (LeetCode 88. merge-sorted-array).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a09710bffeIyoHGR4jXtW7V8 (LC88 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // Задача: слить отсортированный nums2 (n элементов) в отсортированный
        // nums1 (первые m — данные, последние n — заглушки 0) in place.
        //
        // Идея: идём с конца. Пустые места в конце nums1 — идеальное буферное
        // пространство: пишем туда максимальный из nums1[i] и nums2[j],
        // не затирая ещё нужные значения.
        //
        // Сложность: время O(m+n), память O(1).
        int i = m - 1;      // указатель на хвост nums1
        int j = n - 1;      // указатель на хвост nums2
        int k = m + n - 1;  // позиция записи с конца

        while (j >= 0) { // когда nums2 кончился — остальное уже на месте
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический слив с конца: три указателя (i, j, k), на каждом шаге в позицию k пишется больший из элементов — O(1) дополнительной памяти, т.к. хвост nums1 — это готовый буфер. Условие цикла — только `j >= 0`, что автоматически обрабатывает случаи с пустыми nums2/nums1. Técnica известная (стандартный two-pointer merge), без подглядываний.
 */
