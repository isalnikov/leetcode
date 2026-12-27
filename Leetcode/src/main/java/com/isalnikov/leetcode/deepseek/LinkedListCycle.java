/**
 * LeetCode 141 — Linked List Cycle (Easy).
 * https://leetcode.com/problems/linked-list-cycle/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class LinkedListCycle {

    static class ListNode {
        int val; ListNode next;
        ListNode(int v) { val = v; }
    }

    /**
     * Задача: есть ли цикл в связном списке.
     *
     * Инсайт (Флойд «черепаха и заяц»): slow +1, fast +2; при равенстве — цикл,
     * при выходе в null — цикла нет.
     *
     * Время O(n), память O(1).
     */
    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
}
