/**
 * LeetCode 232 — Implement Queue using Stacks (Easy).
 * https://leetcode.com/problems/implement-queue-using-stacks/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class ImplementQueueUsingStacks {

    private Deque<Integer> in = new ArrayDeque<>();
    private Deque<Integer> out = new ArrayDeque<>();

    /**
     * Задача: очередь (FIFO) через стеки (LIFO).
     *
     * Инсайт (два стека): push в in; при pop/peek перелив in→out (переворот);
     * каждый элемент переливается один раз → амортизированно O(1).
     */
    public ImplementQueueUsingStacks() {}

    public void push(int x) { in.push(x); }

    public int pop() {
        if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
        return out.pop();
    }

    public int peek() {
        if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
        return out.peek();
    }

    public boolean empty() { return in.isEmpty() && out.isEmpty(); }
}
