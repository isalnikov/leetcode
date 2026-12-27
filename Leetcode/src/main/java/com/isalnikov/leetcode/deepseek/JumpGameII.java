/**
 * LeetCode 45 — Jump Game II (Medium).
 * https://leetcode.com/problems/jump-game-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class JumpGameII {

    /**
     * Задача: минимум прыжков до последнего индекса (nums[i] — макс. длина прыжка).
     *
     * Инсайт (жадность = BFS по уровням): currentEnd — правый край текущего уровня,
     * farthest — самая дальняя точка следующего. При i == currentEnd уровень исчерпан:
     * jumps++, граница сдвигается к farthest.
     *
     * Время O(n), память O(1).
     */
    public int jump(int[] nums) {
        int jumps = 0, currentEnd = 0, farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
                if (currentEnd >= nums.length - 1) break;
            }
        }
        return jumps;
    }
}
