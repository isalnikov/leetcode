/**
 * LeetCode 82 — Remove Duplicates from Sorted List II (Medium).
 * https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RemoveDuplicatesFromSortedListII {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: удалить из отсортированного списка все узлы, встречающиеся более одного раза.
     *
     * Инсайт (dummy + skip-run): фиктивный узел спереди; если за prev.next идёт тот же
     * value — выкидываем весь прогон дубликатов, иначе prev.next уникален и остаётся.
     *
     * Время O(n), память O(1).
     */
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null) {
            ListNode next = prev.next;
            if (next.next != null && next.next.val == next.val) {
                int val = next.val;
                while (prev.next != null && prev.next.val == val) prev.next = prev.next.next;
            } else {
                prev = prev.next;
            }
        }
        return dummy.next;
    }
}
