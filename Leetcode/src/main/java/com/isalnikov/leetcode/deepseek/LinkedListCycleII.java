/**
 * LeetCode 142 — Linked List Cycle II (Medium).
 * https://leetcode.com/problems/linked-list-cycle-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class LinkedListCycleII {

    static class ListNode {
        int val; ListNode next;
        ListNode(int v) { val = v; }
    }

    /**
     * Задача: вернуть узел, с которого начинается цикл (или null).
     *
     * Инсайт (Флойд): встреча slow/fast; затем один указатель в head и оба по 1 шагу —
     * место совпадения есть начало цикла.
     *
     * Время O(n), память O(1).
     */
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                slow = head;
                while (slow != fast) { slow = slow.next; fast = fast.next; }
                return slow;
            }
        }
        return null;
    }
}
