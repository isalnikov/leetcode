/**
 * LeetCode 328 — Odd Even Linked List (Medium).
 * https://leetcode.com/problems/odd-even-linked-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class OddEvenLinkedList {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: odd-позиции (1,3,5..) вперёд, затем even (2,4..), порядок внутри сохранить.
     *
     * Инсайт (два указателя): odd/even перепривязывают next; хвост odd → evenHead.
     *
     * Время O(n), память O(1).
     */
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode odd = head, even = head.next, evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next; odd = odd.next;
            even.next = odd.next; even = even.next;
        }
        odd.next = evenHead;
        return head;
    }
}
