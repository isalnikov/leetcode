/**
 * LeetCode 234 — Palindrome Linked List (Easy).
 * https://leetcode.com/problems/palindrome-linked-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PalindromeLinkedList {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: палиндром ли односвязный список (O(n) время, O(1) память).
     *
     * Инсайт: середина (slow/fast) → разворот второй половины → сравнение → восстановление.
     *
     * Время O(n), память O(1).
     */
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        ListNode secondHalf = reverse(slow);
        ListNode firstHalf = head;
        ListNode copySecond = secondHalf;
        boolean result = true;
        while (secondHalf != null) {
            if (firstHalf.val != secondHalf.val) { result = false; break; }
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }
        reverse(copySecond);
        return result;
    }

    private ListNode reverse(ListNode node) {
        ListNode prev = null;
        while (node != null) { ListNode next = node.next; node.next = prev; prev = node; node = next; }
        return prev;
    }
}
