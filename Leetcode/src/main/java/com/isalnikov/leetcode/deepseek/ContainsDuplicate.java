/**
 * LeetCode 217 — Contains Duplicate (Easy).
 * https://leetcode.com/problems/contains-duplicate/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    /**
     * Задача: есть ли в массиве повторяющееся значение.
     *
     * Инсайт (HashSet): add() вернул false → дубликат найден.
     *
     * Время O(n), память O(n).
     */
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) return true;
        }
        return false;
    }
}
