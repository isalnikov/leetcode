/**
 * LeetCode 206 — Reverse Linked List (Easy).
 * https://leetcode.com/problems/reverse-linked-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ReverseLinkedList {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: развернуть односвязный список; вернуть новую голову.
     *
     * Инсайт (три указателя): next=cur.next; cur.next=prev; prev=cur; cur=next.
     *
     * Время O(n), память O(1).
     */
    public ListNode reverseList(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }
}
