/*
 * Alternative solution by qwen4-multilingual (LeetCode 34. find-first-and-last-position).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a7b20e4ffe1Iw3rLbkcgHZQC (LC34 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    /*
     * Задача 34: в отсортированном по неубыванию массиве nums
     * найти первую и последнюю позицию вхождения target (или [-1,-1]).
     *
     * Идея: две бинарные поиски границ:
     *  - lowerBound — первый индекс, где nums[i] >= target (левая граница);
     *  - upperBound — первый индекс, где nums[i] > target (правая граница + 1).
     * Then [first, last] = [lowerBound, upperBound - 1]; если first == n
     * или nums[first] != target — элемента нет.
     *
     * Сложность: время O(log n), память O(1).
     */
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int first = lowerBound(nums, target);          // nums[first] >= target
        if (first == n || nums[first] != target) {
            return new int[]{-1, -1};
        }
        int last = upperBound(nums, target) - 1;       // последний индекс == target
        return new int[]{first, last};
    }

    // Первый индекс, где nums[i] >= target (n, если всех >= target нет)
    private int lowerBound(int[] nums, int target) {
        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2; // без переполнения
            if (nums[mid] >= target) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    // Первый индекс, где nums[i] > target (n, если всех < target)
    private int upperBound(int[] nums, int target) {
        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > target) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический паттерн «границы интервала» — два бинарных поиска (lower/upper bound), что и даёт O(log n). Пустой массив и отсутствие target обрабатываются проверкой `first == n || nums[first] != target`. Приёмы стандартные и хорошо изученные, без подглядываний; код компактный, без лишней памяти.
 */
