/**
 * LeetCode 92 — Reverse Linked List II (Medium).
 * https://leetcode.com/problems/reverse-linked-list-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ReverseLinkedListII {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: развернуть узлы списка с позиции left по right.
     *
     * Инсайт (dummy + head-insertion): фиктивный узел спереди; доходим до left-1,
     * затем последовательно переносим узел curr.next в начало сегмента
     * (right-left раз) тремя указателями.
     *
     * Время O(n), память O(1).
     */
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        for (int i = 0; i < left - 1; i++) prev = prev.next;
        ListNode curr = prev.next;
        for (int i = 0; i < right - left; i++) {
            ListNode next = curr.next;
            curr.next = next.next;
            next.next = prev.next;
            prev.next = next;
        }
        return dummy.next;
    }
}
