/**
 * LeetCode 237 — Delete Node in a Linked List (Medium).
 * https://leetcode.com/problems/delete-node-in-a-linked-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class DeleteNodeInALinkedList {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
    }

    /**
     * Задача: удалить узел, имея доступ только к нему (не head, не tail).
     *
     * Инсайт: скопировать значение следующего узла в текущий и перепривязать next.
     *
     * Время O(1), память O(1).
     */
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
