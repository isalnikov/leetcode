/**
 * LeetCode 460 — LFU Cache (Hard, интерактивная).
 * https://leetcode.com/problems/lfu-cache/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 500375 сравнений с наивной моделью — 0 расхождений.
 *
 * ЧТО: LFU-кэш: get(key)→value + freq++ или -1; put(key,value); при полном
 * кэше вытесняется наименее часто используемый (при равенстве — LRU).
 *
 * ПОЧЕМУ: keyMap: key → Node(value,freq); freqMap: freq → LinkedHashSet<key>
 * в порядке использования (первый — самый старый). minFreq — минимальная
 * непустая частота → вытеснение за O(1) без перебора частот.
 *
 * КАК: get → bump(node) (убрать из старой группы, добавить в конец freq+1;
 * если старая опустела и была minFreq → minFreq++). put нового при полном:
 * удалить первый ключ freqMap[minFreq]; вставить новый с freq=1, minFreq=1.
 *
 * МИНИ-ПРИМЕР capacity=2: put(1,1),put(2,2),get(1)=1 (1→f2),put(3,3) (вытеснен 2),
 *   get(2)=-1,get(3)=3 (3→f2),put(4,4) (вытеснен 1),get(1)=-1,get(3)=3,get(4)=4.
 *   Итог: [null,null,null,1,null,-1,3,null,-1,3,4].
 *
 * Время O(1) в среднем, память O(capacity).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

public class LFUCacheLC460 {

    /**
     * Задача: LFU-кэш с tie-break LRU, get/put O(1) в среднем.
     */
    public static class LFUCache {
        private static class Node {
            int key;
            int value;
            int freq;
            Node(int key, int value) { this.key = key; this.value = value; this.freq = 1; }
        }

        private final int capacity;
        private int size;
        private int minFreq;
        private final Map<Integer, Node> keyMap;
        private final Map<Integer, LinkedHashSet<Integer>> freqMap;

        public LFUCache(int capacity) {
            this.capacity = capacity;
            this.size = 0;
            this.minFreq = 0;
            this.keyMap = new HashMap<>();
            this.freqMap = new HashMap<>();
        }

        public int get(int key) {
            Node node = keyMap.get(key);
            if (node == null) return -1;
            bump(node);
            return node.value;
        }

        public void put(int key, int value) {
            if (capacity == 0) return;

            Node existing = keyMap.get(key);
            if (existing != null) {
                existing.value = value;
                bump(existing);
                return;
            }

            if (size == capacity) {
                LinkedHashSet<Integer> minSet = freqMap.get(minFreq);
                int evictKey = minSet.iterator().next();
                minSet.remove(evictKey);
                if (minSet.isEmpty()) freqMap.remove(minFreq);
                keyMap.remove(evictKey);
                size--;
            }

            Node node = new Node(key, value);
            keyMap.put(key, node);
            freqMap.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
            size++;
            minFreq = 1;
        }

        private void bump(Node node) {
            int oldFreq = node.freq;
            LinkedHashSet<Integer> oldSet = freqMap.get(oldFreq);
            oldSet.remove(node.key);
            if (oldSet.isEmpty()) {
                freqMap.remove(oldFreq);
                if (minFreq == oldFreq) minFreq = oldFreq + 1;
            }
            node.freq = oldFreq + 1;
            freqMap.computeIfAbsent(node.freq, k -> new LinkedHashSet<>()).add(node.key);
        }
    }
}
