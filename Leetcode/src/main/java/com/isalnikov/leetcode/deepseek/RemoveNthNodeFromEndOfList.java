/**
 * LeetCode 19 — Remove Nth Node From End of List (Medium).
 * https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RemoveNthNodeFromEndOfList {

    // ListNode предоставляется LeetCode; для локальной компиляции объявлен здесь.
    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: удалить n-й узел с конца списка (один проход).
     *
     * Инсайт (два указателя + dummy): фиктивный узел перед head убирает особый
     * случай удаления головы. fast уходит вперёд на n+1 шагов (зазор в n узлов),
     * затем fast и slow идут вместе — когда fast дойдёт до null, slow стоит прямо
     * перед удаляемым узлом.
     *
     * Время O(sz), память O(1).
     */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy, slow = dummy;
        for (int i = 0; i <= n; i++) fast = fast.next; // зазор n узлов
        while (fast != null) { fast = fast.next; slow = slow.next; }
        slow.next = slow.next.next;                    // перепрыгиваем узел
        return dummy.next;
    }
}
