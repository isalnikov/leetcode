/**
 * LeetCode 203 — Remove Linked List Elements (Easy).
 * https://leetcode.com/problems/remove-linked-list-elements/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RemoveLinkedListElements {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: удалить все узлы со значением val; вернуть голову.
     *
     * Инсайт (dummy-узел): фиктивный узел перед head даёт «предка» для любых удалений;
     * отцепляем узлы с val, не сдвигая prev при совпадении.
     *
     * Время O(n), память O(1).
     */
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null) {
            if (prev.next.val == val) prev.next = prev.next.next;
            else prev = prev.next;
        }
        return dummy.next;
    }
}
