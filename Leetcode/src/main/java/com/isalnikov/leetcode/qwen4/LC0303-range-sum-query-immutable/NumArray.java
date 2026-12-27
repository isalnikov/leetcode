/*
 * Alternative solution by qwen4-multilingual (LeetCode 303. range-sum-query-immutable).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5762b1a0ffe6mQXK8P7Q1A73C (LC303 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class NumArray {
    // Префиксные суммы: pre[0] = 0, pre[i+1] = pre[i] + nums[i].
    // Тогда сумма nums[left..right] = pre[right+1] - pre[left] — за O(1) на запрос.
    private final int[] pre;

    public NumArray(int[] nums) {
        pre = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return pre[right + 1] - pre[left];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическая префиксная сумма (известный приём). Конструкция массива — O(n), каждый запрос — O(1). Сумма до 10^4 * 2*10^5 = 2*10^9 не влезает в int? Нет: сумма элементов до 10^4 * 10^5 = 10^9 — влезает в int, переполнения нет.
 */
