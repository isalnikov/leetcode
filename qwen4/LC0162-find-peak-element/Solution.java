/*
 * Alternative solution by qwen4-multilingual (LeetCode 162. find-peak-element).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77b41e79ffeisy8A3Xbq7Ku7i (LC162 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int findPeakElement(int[] nums) {
        // Задача: найти индекс пика — элемента, большего обоих соседей
        // (границы считаются -∞). Вернуть ЛЮБОЙ пик.
        //
        // Идея бинарного поиска: смотрим на nums[mid] и nums[mid+1].
        // Если nums[mid] < nums[mid+1], мы на подъёме — пик гарантированно
        // справа (или сам mid+1), поэтому lo = mid + 1.
        // Иначе спуск/плато справа — пик слева либо сам mid, поэтому hi = mid.
        // Границы [-∞ ... +∞] гарантируют существование ответа в [lo, hi].
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2; // без переполнения
            if (nums[mid] < nums[mid + 1]) {
                lo = mid + 1; // пик справа от mid
            } else {
                hi = mid;     // пик при mid или левее
            }
        }
        // lo == hi — единственный оставшийся кандидат
        return lo;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Классический бинарный поиск «на подъёме/спуске»: сравниваем `nums[mid]` с `nums[mid+1]` и отбрасываем половину, где пик невозможен.
 * - Инвариант: в диапазоне `[lo, hi]` всегда есть хотя бы один пик, поэтому цикл сходится за O(log n).
 * - Память: O(1).
 * - Teknik — стандартный шаблон бинарного поиска границ (как в «Find First Bad Version» / «Peak Index in Mountain Array»), не подглядывал в решебник.
 */
