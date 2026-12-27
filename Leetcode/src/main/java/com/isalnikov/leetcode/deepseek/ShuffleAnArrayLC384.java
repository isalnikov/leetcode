/**
 * LeetCode 384 — Shuffle an Array (Medium, интерактивная).
 * https://leetcode.com/problems/shuffle-an-array/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Random;

public class ShuffleAnArrayLC384 {

    /**
     * Задача: reset() → оригинал; shuffle() → равномерная перестановка.
     *
     * Инсайт: Fisher-Yates (обратный проход, rnd.nextInt(i+1));
     * оригинал и результаты — через clone().
     */
    public static class Solution {
        private final int[] original;
        private final Random rnd;

        public Solution(int[] nums) {
            this.original = nums.clone();
            this.rnd = new Random();
        }

        public int[] reset() {
            return original.clone();
        }

        public int[] shuffle() {
            int[] a = original.clone();
            for (int i = a.length - 1; i > 0; i--) {
                int j = rnd.nextInt(i + 1);
                int t = a[i];
                a[i] = a[j];
                a[j] = t;
            }
            return a;
        }
    }
}
