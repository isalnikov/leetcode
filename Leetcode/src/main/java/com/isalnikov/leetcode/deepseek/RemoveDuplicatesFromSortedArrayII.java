/**
 * LeetCode 80 — Remove Duplicates from Sorted Array II (Medium).
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RemoveDuplicatesFromSortedArrayII {

    /**
     * Задача: удалить дубликаты in-place так, чтобы каждый элемент встречался
     * не более двух раз; вернуть новую длину.
     *
     * Инсайт (write-index): пишем nums[i], если write < 2 или nums[i] != nums[write-2]
     * (в текущей серии уже есть две копии → третью пропускаем).
     *
     * Время O(n), память O(1).
     */
    public int removeDuplicates(int[] nums) {
        int write = 0;
        for (int i = 0; i < nums.length; i++) {
            if (write < 2 || nums[i] != nums[write - 2]) {
                nums[write] = nums[i];
                write++;
            }
        }
        return write;
    }
}
