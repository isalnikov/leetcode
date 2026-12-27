/*
 * Alternative solution by qwen4-multilingual (LeetCode 154. find-minimum-in-rotated-sorted-array-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7810d548ffeqTUJ4AsEQ1jk7x (LC154 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int findMin(int[] nums) {
        // Задача 154: найти минимум в отсортированном массиве, повёрнутом
        // по кругу, где МОГУТ быть дубликаты.
        //
        // Идея (бинарный поиск с дубликатами):
        // Сравниваем nums[mid] с nums[hi]:
        //  - mid > hi  => минимум справа, отбрасываем левую половину: lo = mid + 1
        //  - mid < hi  => [lo..mid] все меньше hi, минимум здесь или левее: hi = mid
        //  - mid == hi => не можем понять, где минимум (дубликаты скрывают
        //    информацию), но nums[hi] равен nums[mid], поэтому hi-- безопасен:
        //    минимум не потеряется, просто сжимаем область поиска на 1.
        //
        // Сложность: средняя O(log n), худший случай (все элементы равны) O(n).
        // Память: O(1).
        int lo = 0, hi = nums.length - 1;
        while (lo < hi && nums[lo] == nums[hi]) lo++; // отбрасываем «плоские» края
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) {
                lo = mid + 1;
            } else if (nums[mid] < nums[hi]) {
                hi = mid;
            } else {
                hi--; // равны — информации нет, безопасно уменьшаем hi
            }
        }
        return nums[lo];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классический бинарный поиск с сравнением `nums[mid]` и `nums[hi]`; при равенстве делаем `hi--`, безопасно отбрасывая дубликат минимума.
 * - Дополнительный трюк: предварительное отбрасывание одинаковых «плоских» краёв (`nums[lo] == nums[hi]`) ускоряет худшие случаи.
 * - Сложность: в среднем O(log n), в худшем (все элементы равны) O(n), память O(1).
 * - Техника известная — стандартный паттерн для задач LeetCode 153/154, без подглядываний; код написал сам.
 */
