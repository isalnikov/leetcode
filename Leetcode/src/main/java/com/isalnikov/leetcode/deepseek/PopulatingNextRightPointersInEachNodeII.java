/**
 * LeetCode 117 — Populating Next Right Pointers in Each Node II (Medium).
 * https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.LinkedList;
import java.util.Queue;

public class PopulatingNextRightPointersInEachNodeII {

    static class Node {
        int val; Node left, right, next;
        Node() {}
        Node(int v) { val = v; }
    }

    /**
     * Задача: заполнить next-указатели в произвольном (неидеальном) дереве.
     *
     * Инсайт (BFS по уровням): cur.next = следующий узел того же уровня (q.peek());
     * дети добавляются в очередь следующего уровня.
     *
     * Время O(n), память O(w).
     */
    public Node connect(Node root) {
        if (root == null) return null;
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                Node cur = q.poll();
                if (i < size - 1) cur.next = q.peek();
                if (cur.left != null) q.offer(cur.left);
                if (cur.right != null) q.offer(cur.right);
            }
        }
        return root;
    }
}
