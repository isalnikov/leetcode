/**
 * LeetCode 147 — Insertion Sort List (Medium).
 * https://leetcode.com/problems/insertion-sort-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class InsertionSortList {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: сортировка связного списка методом вставками.
     *
     * Инсайт (dummy-сентинел): для каждого узла ищем место вставки в отсортированной
     * части и перецепляем указатели (сохраняя next).
     *
     * Время O(n²), память O(1).
     */
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0);
        ListNode cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            ListNode prev = dummy;
            while (prev.next != null && prev.next.val < cur.val) prev = prev.next;
            cur.next = prev.next;
            prev.next = cur;
            cur = next;
        }
        return dummy.next;
    }
}
