/**
 * LeetCode 1172 — Dinner Plate Stacks (Hard, design).
 * https://leetcode.com/problems/dinner-plate-stacks/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример (2,20,21,5,4,3,1,-1) + 300 201 случайное сравнение с наивной
 * моделью, стресс 200 000 операций (~36 мс).
 *
 * ЧТО: DinnerPlates(capacity): push в левый неполный стек; pop из правого
 * непустого; popAtStack(index) из указанного стека; -1 если пусто.
 *
 * ПОЧЕМУ: TreeSet available хранит индексы неполных стеков (first = левый
 * неполный); List<Deque> stacks — сами стеки; pop обрезает пустые хвосты
 * (удаляя их из available); popAtStack добавляет индекс обратно в available.
 *
 * МИНИ-ПРИМЕР: cap=2: push 1..5 → [1,2],[3,4],[5]; popAtStack(0)=2;
 *   push20 → [1,20]; push21 → [5,21]; popAtStack(0)=20; popAtStack(2)=21;
 *   pop() → 5,4,3,1,-1.
 * Сложность: O(log n) на операцию, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.TreeSet;

public class DinnerPlatesLC1172 {

    private final int capacity;
    private final List<Deque<Integer>> stacks = new ArrayList<>();
    private final TreeSet<Integer> available = new TreeSet<>();

    public DinnerPlatesLC1172(int capacity) {
        this.capacity = capacity;
    }

    public void push(int val) {
        if (available.isEmpty()) {
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(val);
            stacks.add(stack);
            int idx = stacks.size() - 1;
            if (stack.size() < capacity) {
                available.add(idx);
            }
        } else {
            int idx = available.first();
            Deque<Integer> stack = stacks.get(idx);
            stack.push(val);
            if (stack.size() == capacity) {
                available.remove(idx);
            }
        }
    }

    public int pop() {
        while (!stacks.isEmpty() && stacks.get(stacks.size() - 1).isEmpty()) {
            int idx = stacks.size() - 1;
            stacks.remove(idx);
            available.remove(idx);
        }
        if (stacks.isEmpty()) {
            return -1;
        }
        int idx = stacks.size() - 1;
        int val = stacks.get(idx).pop();
        available.add(idx);
        return val;
    }

    public int popAtStack(int index) {
        if (index < 0 || index >= stacks.size()) {
            return -1;
        }
        Deque<Integer> stack = stacks.get(index);
        if (stack.isEmpty()) {
            return -1;
        }
        int val = stack.pop();
        available.add(index);
        return val;
    }
}
