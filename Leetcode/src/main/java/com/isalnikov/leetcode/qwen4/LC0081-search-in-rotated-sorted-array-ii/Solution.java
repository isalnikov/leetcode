/*
 * Alternative solution by qwen4-multilingual (LeetCode 81. search-in-rotated-sorted-array-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a1a7313ffe0yzltLM9nW21zt (LC81 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 81: поиск в ротированном отсортированном массиве с дубликатами.
    // Идея: обычный бинарный поиск. nums[lo]==nums[mid]==nums[hi] — не можем
    // определить отсортированную половину (дубликаты скрывают информацию),
    // поэтому сужаем границы по шагу: lo++, hi--.
    // Иначе определяем, какая половина отсортирована, и проверяем, попадает ли
    // target в неё; сдвигаем соответствующую границу.
    // Сложность: в среднем O(log n), в худшем (все элементы равны) O(n);
    // доп. память O(1).
    public boolean search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return true;
            // Неизвестно, где отсортированная половина — сужаем на 1
            if (nums[lo] == nums[mid] && nums[mid] == nums[hi]) {
                lo++;
                hi--;
            } else if (nums[lo] <= nums[mid]) {
                // Левая половина отсортирована
                if (nums[lo] <= target && target < nums[mid]) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            } else {
                // Правая половина отсортирована
                if (nums[mid] < target && target <= nums[hi]) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }
        return false;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: модифицированный бинарный поиск. При `nums[lo]==nums[mid]==nums[hi]` половина неопределима — делаем `lo++`/`hi--`. Иначе определяем отсортированную половину и отбрасываем ту, где цели нет.
 * Сложность: в среднем O(log n), в худшем случае O(n) (много одинаковых элементов), память O(1).
 * Это стандартная известная техника для LeetCode 81, без подглядываний — каноническое решение задачи.
 */
