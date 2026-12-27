/**
 * LeetCode 116 — Populating Next Right Pointers in Each Node (Medium).
 * https://leetcode.com/problems/populating-next-right-pointers-in-each-node/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PopulatingNextRightPointersInEachNode {

    static class Node {
        int val; Node left, right, next;
        Node() {}
        Node(int v) { val = v; }
    }

    /**
     * Задача: заполнить next-указатели в совершенном дереве (O(1) доп. памяти).
     *
     * Инсайт: идём по уровню через next, связываем left→right и right→left(next);
     * спуск head = head.left.
     *
     * Время O(n), память O(1).
     */
    public Node connect(Node root) {
        if (root == null) return null;
        Node head = root;
        while (head.left != null) {
            Node cur = head;
            while (cur != null) {
                cur.left.next = cur.right;
                if (cur.next != null) cur.right.next = cur.next.left;
                cur = cur.next;
            }
            head = head.left;
        }
        return root;
    }
}
