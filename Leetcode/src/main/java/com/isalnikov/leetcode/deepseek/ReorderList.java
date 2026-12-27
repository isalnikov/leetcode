/**
 * LeetCode 143 — Reorder List (Medium).
 * https://leetcode.com/problems/reorder-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ReorderList {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
    }

    /**
     * Задача: переставить L0→L1→…→Ln в L0→Ln→L1→Ln-1→… (только ссылки).
     *
     * Инсайт: середина (slow/fast) → разворот второй половины → чередующее слияние.
     *
     * Время O(n), память O(1).
     */
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) return;
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) { slow = slow.next; fast = fast.next.next; }
        ListNode second = slow.next;
        slow.next = null;
        ListNode prev = null;
        while (second != null) { ListNode next = second.next; second.next = prev; prev = second; second = next; }
        ListNode first = head;
        second = prev;
        while (second != null) {
            ListNode fNext = first.next, sNext = second.next;
            first.next = second;
            second.next = fNext;
            first = fNext;
            second = sNext;
        }
    }
}
