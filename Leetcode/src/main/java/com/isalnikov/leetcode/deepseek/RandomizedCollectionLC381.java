/**
 * LeetCode 381 — Insert Delete GetRandom O(1) - Duplicates allowed (Hard, интерактивная).
 * https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/
 * Accepted (Java). Arbiter-fix: спецификация insert — ВСЕГДА добавляет дубликат,
 * но возвращает true только если значение ранее не встречалось (3×WA кандидатов
 * с «всегда true» → исправлено по упавшему тест-кейсу).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class RandomizedCollectionLC381 {

    /**
     * Задача: multiset с O(1) insert/remove/getRandom, дубликаты разрешены.
     *
     * Инсайт: ArrayList + Map(val→Set<индексов>); insert всегда добавляет,
     * возвращая флаг «было ли отсутствие»; remove — swap-remove с починкой сётов
     * (порядок: сначала удалить индекс i, затем перенос последнего).
     */
    public static class RandomizedCollection {
        private final List<Integer> nums = new ArrayList<>();
        private final Map<Integer, Set<Integer>> valToIndices = new HashMap<>();
        private final Random rnd = new Random();

        public boolean insert(int val) {
            Set<Integer> s = valToIndices.computeIfAbsent(val, k -> new HashSet<>());
            boolean wasAbsent = s.isEmpty();
            s.add(nums.size());
            nums.add(val);
            return wasAbsent;
        }

        public boolean remove(int val) {
            Set<Integer> indices = valToIndices.get(val);
            if (indices == null || indices.isEmpty()) return false;
            int index = indices.iterator().next();
            indices.remove(index);
            int lastIndex = nums.size() - 1;
            if (index != lastIndex) {
                int lastVal = nums.get(lastIndex);
                nums.set(index, lastVal);
                Set<Integer> lastIndices = valToIndices.get(lastVal);
                lastIndices.remove(lastIndex);
                lastIndices.add(index);
            }
            nums.remove(lastIndex);
            if (indices.isEmpty()) valToIndices.remove(val);
            return true;
        }

        public int getRandom() {
            return nums.get(rnd.nextInt(nums.size()));
        }
    }
}
