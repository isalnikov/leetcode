/**
 * LeetCode 55 — Jump Game (Medium).
 * https://leetcode.com/problems/jump-game/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class JumpGame {

    /**
     * Задача: можно ли добраться до последнего индекса (nums[i] — макс. прыжок).
     *
     * Инсайт (жадно): reach — самый дальний достижимый индекс. Если i > reach,
     * позиция (и всё правее) недостижима → false; иначе reach = max(reach, i+nums[i]).
     *
     * Время O(n), память O(1).
     */
    public boolean canJump(int[] nums) {
        int reach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > reach) return false;
            reach = Math.max(reach, i + nums[i]);
        }
        return true;
    }
}
