/**
 * LeetCode 83 — Remove Duplicates from Sorted List (Easy).
 * https://leetcode.com/problems/remove-duplicates-from-sorted-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RemoveDuplicatesFromSortedList {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: удалить дубликаты из отсортированного списка (каждый элемент один раз).
     *
     * Инсайт: дубликаты в отсортированном списке стоят рядом — вырезаем их, переставляя
     * ссылку cur.next = cur.next.next; cur двигаем только при уникальном значении.
     *
     * Время O(n), память O(1).
     */
    public ListNode deleteDuplicates(ListNode head) {
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.next.val == cur.val) cur.next = cur.next.next;
            else cur = cur.next;
        }
        return head;
    }
}
