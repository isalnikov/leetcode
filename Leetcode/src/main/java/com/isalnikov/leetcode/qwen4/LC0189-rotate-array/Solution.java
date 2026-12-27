/*
 * Alternative solution by qwen4-multilingual (LeetCode 189. rotate-array).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d777defa7ffedy2V6i3QdpjZNZ (LC189 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public void rotate(int[] nums, int k) {
        // Задача: сдвинуть массив вправо на k позиций (по кругу), на месте.
        // Идея трюка с переворотами: сдвиг вправо на k === циклическая
        // перестановка, которую можно получить тремя переворотами:
        // 1) перевернуть весь массив;
        // 2) перевернуть первые k элементов;
        // 3) перевернуть хвост (от k до конца).
        // ([1..7], k=3: 7654321 -> 5674321 -> 5671234)
        int n = nums.length;
        k %= n; // k может быть >= n: сдвиг на n эквивалентен нулю
        if (k == 0) return;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    // Перевернуть отрезок [l, r] включительно, на месте
    private void reverse(int[] nums, int l, int r) {
        while (l < r) {
            int tmp = nums[l];
            nums[l++] = nums[r];
            nums[r--] = tmp;
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: трюк с тройным переворотом — общий реверс, затем реверс префикса и суффикса; k берётся по модулю длины.
 * Сложность: время O(n), память O(1) — строго на месте.
 * Это известная классическая техника для задачи 189, без подглядываний.
 */
