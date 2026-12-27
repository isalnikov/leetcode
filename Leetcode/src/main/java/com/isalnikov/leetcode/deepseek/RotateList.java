/**
 * LeetCode 61 — Rotate List (Medium).
 * https://leetcode.com/problems/rotate-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RotateList {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: повернуть список вправо на k позиций.
     *
     * Инсайт: длина n, k %= n; замыкаем список в кольцо и разрываем после (n-k)-го
     * узла — его следующий элемент становится новой головой.
     *
     * Время O(n), память O(1).
     */
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;
        int n = 1;
        ListNode tail = head;
        while (tail.next != null) { tail = tail.next; n++; }
        k %= n;
        if (k == 0) return head;
        tail.next = head;
        ListNode newTail = head;
        for (int i = 1; i < n - k; i++) newTail = newTail.next;
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }
}
