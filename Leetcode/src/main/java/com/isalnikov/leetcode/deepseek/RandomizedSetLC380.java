/**
 * LeetCode 380 — Insert Delete GetRandom O(1) (Medium, интерактивная).
 * https://leetcode.com/problems/insert-delete-getrandom-o1/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class RandomizedSetLC380 {

    /**
     * Задача: insert/remove/getRandom за O(1) в среднем.
     *
     * Инсайт: ArrayList + HashMap(val→idx); swap-remove с обновлением
     * индекса перемещённого элемента.
     */
    public static class RandomizedSet {
        private final List<Integer> nums;
        private final Map<Integer, Integer> idx;
        private final Random rnd;

        public RandomizedSet() {
            nums = new ArrayList<>();
            idx = new HashMap<>();
            rnd = new Random();
        }

        public boolean insert(int val) {
            if (idx.containsKey(val)) return false;
            idx.put(val, nums.size());
            nums.add(val);
            return true;
        }

        public boolean remove(int val) {
            if (!idx.containsKey(val)) return false;
            int i = idx.get(val);
            int last = nums.get(nums.size() - 1);
            nums.set(i, last);
            idx.put(last, i);
            nums.remove(nums.size() - 1);
            idx.remove(val);
            return true;
        }

        public int getRandom() {
            return nums.get(rnd.nextInt(nums.size()));
        }
    }
}
