/**
 * LeetCode 330 — Patching Array (Hard).
 * https://leetcode.com/problems/patching-array/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PatchingArray {

    /**
     * Задача: мин. число патчей, чтобы каждое [1,n] было суммой подмножества.
     *
     * Инсайт (жадность, reach): покрыто [1,reach]; nums[i]<=reach+1 → берём;
     * иначе патчим reach+1 (покрытие ×2). long reach от переполнения.
     *
     * Время O(len+log n), память O(1).
     */
    public int minPatches(int[] nums, int n) {
        long reach = 0;
        int count = 0, i = 0;
        while (reach < n) {
            if (i < nums.length && nums[i] <= reach + 1) { reach += nums[i]; i++; }
            else { reach += reach + 1; count++; }
        }
        return count;
    }
}
