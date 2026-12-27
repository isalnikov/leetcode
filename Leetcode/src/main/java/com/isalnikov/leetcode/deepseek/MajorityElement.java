/**
 * LeetCode 169 — Majority Element (Easy).
 * https://leetcode.com/problems/majority-element/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MajorityElement {

    /**
     * Задача: элемент, встречающийся более n/2 раз.
     *
     * Инсайт (голосование Бойера—Мура): кандидат + счётчик; совпал → +1, иначе −1;
     * при нуле — новый кандидат. Мажоритариант (> n/2) гарантированно выживает.
     *
     * Время O(n), память O(1).
     */
    public int majorityElement(int[] nums) {
        int candidate = 0, count = 0;
        for (int num : nums) {
            if (count == 0) candidate = num;
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }
}
