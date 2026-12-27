/**
 * LeetCode 334 — Increasing Triplet Subsequence (Medium).
 * https://leetcode.com/problems/increasing-triplet-subsequence/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class IncreasingTripletSubsequence {

    /**
     * Задача: существуют ли i<j<k с nums[i]<nums[j]<nums[k].
     *
     * Инсайт (жадно first/second): first=мин, second=мин.хвост пары; x>second → тройка.
     *
     * Время O(n), память O(1).
     */
    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int x : nums) {
            if (x > second) return true;
            else if (x > first) second = x;
            else first = x;
        }
        return false;
    }
}
