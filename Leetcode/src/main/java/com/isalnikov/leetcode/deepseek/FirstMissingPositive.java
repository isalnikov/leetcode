/**
 * LeetCode 41 — First Missing Positive (Hard).
 * https://leetcode.com/problems/first-missing-positive/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class FirstMissingPositive {

    /**
     * Задача: наименьшее отсутствующее положительное число; O(n) время, O(1) память.
     *
     * Инсайт (индекс-как-хэш / cyclic sort): число v из [1..n] ставим в ячейку v-1
     * циклическими перестановками (пока nums[nums[i]-1] != nums[i]); затем первый
     * индекс i с nums[i] != i+1 даёт ответ i+1, иначе ответ n+1.
     *
     * Время O(n), дополнительная память O(1).
     */
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int j = nums[i] - 1;
                int tmp = nums[j];
                nums[j] = nums[i];
                nums[i] = tmp;
            }
        }
        for (int i = 0; i < n; i++) if (nums[i] != i + 1) return i + 1;
        return n + 1;
    }
}
