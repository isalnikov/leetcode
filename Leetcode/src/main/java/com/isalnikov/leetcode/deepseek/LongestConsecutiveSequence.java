/**
 * LeetCode 128 — Longest Consecutive Sequence (Medium).
 * https://leetcode.com/problems/longest-consecutive-sequence/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    /**
     * Задача: длина самой длинной последовательности подряд идущих чисел, O(n).
     *
     * Инсайт: все числа в HashSet; считаем длину только от «начал» (x-1 отсутствует),
     * поднимаясь вверх — каждое число просматривается максимум один раз.
     *
     * Время O(n), память O(n).
     */
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int x : nums) set.add(x);
        int best = 0;
        for (int x : set) {
            if (set.contains(x - 1)) continue;
            int cur = x, len = 1;
            while (set.contains(cur + 1)) { cur++; len++; }
            best = Math.max(best, len);
        }
        return best;
    }
}
