/**
 * LeetCode 86 — Partition List (Medium).
 * https://leetcode.com/problems/partition-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PartitionList {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: разбить список вокруг x так, чтобы узлы < x шли раньше узлов >= x,
     * сохранив относительный порядок внутри каждой части.
     *
     * Инсайт (два dummy-списка): раскладываем узлы за один проход в два списка
     * и сцепляем их; хвост второго обнуляем (защита от цикла).
     *
     * Время O(n), память O(1).
     */
    public ListNode partition(ListNode head, int x) {
        ListNode lessDummy = new ListNode(0), geDummy = new ListNode(0);
        ListNode less = lessDummy, ge = geDummy;
        while (head != null) {
            if (head.val < x) { less.next = head; less = head; }
            else { ge.next = head; ge = head; }
            head = head.next;
        }
        ge.next = null;
        less.next = geDummy.next;
        return lessDummy.next;
    }
}
