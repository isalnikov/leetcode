/**
 * LeetCode 155 — Min Stack (Medium).
 * https://leetcode.com/problems/min-stack/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class MinStack {

    private final Deque<Integer> stack;
    private final Deque<Integer> minStack;

    /**
     * Задача: стек с O(1) push/pop/top/getMin.
     *
     * Инсайт (два стека): значения + синхронные минимумы (при push — min(val, текущий
     * минимум)); pop снимает с обоих; getMin = вершина min-стека.
     *
     * O(1) на операцию, O(n) память.
     */
    public MinStack() {
        stack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }

    public void push(int val) {
        stack.push(val);
        int curMin = minStack.isEmpty() ? val : Math.min(val, minStack.peek());
        minStack.push(curMin);
    }

    public void pop() { stack.pop(); minStack.pop(); }

    public int top() { return stack.peek(); }

    public int getMin() { return minStack.peek(); }
}
