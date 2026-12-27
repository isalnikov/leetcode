/**
 * LeetCode 225 — Implement Stack using Queues (Medium).
 * https://leetcode.com/problems/implement-stack-using-queues/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.LinkedList;
import java.util.Queue;

public class ImplementStackUsingQueues {

    private Queue<Integer> q = new LinkedList<>();

    /**
     * Задача: стек (LIFO) через очереди (FIFO).
     *
     * Инсайт (поворот очереди): push — в хвост, затем переносим size-1 элементов,
     * чтобы новый встал в голову; pop/top — голова.
     *
     * push O(n), pop/top O(1).
     */
    public ImplementStackUsingQueues() { q = new LinkedList<>(); }

    public void push(int x) {
        q.offer(x);
        int n = q.size();
        for (int i = 0; i < n - 1; i++) q.offer(q.poll());
    }

    public int pop() { return q.poll(); }

    public int top() { return q.peek(); }

    public boolean empty() { return q.isEmpty(); }
}
