/**
 * LeetCode 895 — Maximum Frequency Stack (Hard, design).
 * https://leetcode.com/problems/maximum-frequency-stack/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * пример 5,7,5,4 + 2500 дифференциальных прогонов против наивной модели.
 *
 * ЧТО: FreqStack: push(val) кладёт значение; pop() возвращает самое частое
 * значение; при равенстве частот — ближайшее к вершине стека.
 *
 * ПОЧЕМУ: freq[val] — текущая частота; groupByFreq[f] — стек значений,
 * достигших частоты f (вершина = самое свежее); maxFreq. При pop верхушка
 * groupByFreq[maxFreq] — максимум по частоте, среди равных самый поздний;
 * частота уменьшается, пустая группа → maxFreq--.
 *
 * МИНИ-ПРИМЕР: push 5,7,5,7,4,5: freq 5:3,7:2,4:1; группы [1]=[5,7,4],
 *   [2]=[5,7], [3]=[5]; pop → 5, 7, 5, 4.
 * Сложность: O(1) амортизированно на операцию, память O(n).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class FreqStackLC895 {

    private Map<Integer, Integer> freq;
    private Map<Integer, Deque<Integer>> groupByFreq;
    private int maxFreq;

    public FreqStackLC895() {
        freq = new HashMap<>();
        groupByFreq = new HashMap<>();
        maxFreq = 0;
    }

    public void push(int val) {
        int f = freq.getOrDefault(val, 0) + 1;
        freq.put(val, f);
        groupByFreq.computeIfAbsent(f, k -> new ArrayDeque<>()).push(val);
        maxFreq = Math.max(maxFreq, f);
    }

    public int pop() {
        Deque<Integer> bucket = groupByFreq.get(maxFreq);
        int val = bucket.pop();
        freq.put(val, maxFreq - 1);
        if (bucket.isEmpty()) {
            maxFreq--;
        }
        return val;
    }
}
