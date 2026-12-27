/**
 * LeetCode 160 — Intersection of Two Linked Lists (Easy).
 * https://leetcode.com/problems/intersection-of-two-linked-lists/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class IntersectionOfTwoLinkedLists {

    static class ListNode {
        int val; ListNode next;
        ListNode(int v) { val = v; }
    }

    /**
     * Задача: узел пересечения двух односвязных списков (по ссылке) или null.
     *
     * Инсайт (два указателя): a идёт A→B, b идёт B→A; за ≤2 прохода встречаются
     * на пересечении или одновременно в null.
     *
     * Время O(n), память O(1).
     */
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;
        ListNode a = headA, b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a;
    }
}
