/**
 * LeetCode 1028 — Recover a Tree From Preorder Traversal (Hard).
 * https://leetcode.com/problems/recover-a-tree-from-preorder-traversal/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * 3 примера + 3000 случайных деревьев round-trip + 3 примера/цепочка 1000.
 *
 * ЧТО: traversal — preorder-обход бинарного дерева строкой (дефисы = глубина,
 * затем значение узла 1..1e9); восстановить дерево и вернуть корень.
 *
 * ПОЧЕМУ: preorder + глубина; стек хранит путь от корня; при узле глубины d
 * выталкиваем из стека, пока size > d; верх — родитель; если left пуст —
 * цепляем left, иначе right; новый узел в стек. O(n).
 *
 * МИНИ-ПРИМЕР: "1-2--3--4-5--6--7":
 *   1 → root; 2 (d=1) left(1); 3 (d=2) left(2); 4 (d=2) pop 3 → right(2);
 *   5 (d=1) pop 4,2 → right(1); 6 (d=2) left(5); 7 (d=2) pop 6 → right(5).
 * Сложность: O(n) время, O(h) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class RecoverTreeFromPreorderTraversal {

    /**
     * Разбор строки со стеком пути.
     */
    public TreeNode recoverFromPreorder(String traversal) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        int i = 0;
        int n = traversal.length();
        TreeNode root = null;

        while (i < n) {
            int depth = 0;
            while (i < n && traversal.charAt(i) == '-') {
                depth++;
                i++;
            }

            int value = 0;
            while (i < n && Character.isDigit(traversal.charAt(i))) {
                value = value * 10 + (traversal.charAt(i) - '0');
                i++;
            }

            TreeNode node = new TreeNode(value);

            while (stack.size() > depth) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                root = node;
            } else {
                TreeNode parent = stack.peek();
                if (parent.left == null) {
                    parent.left = node;
                } else {
                    parent.right = node;
                }
            }

            stack.push(node);
        }

        return root;
    }
}
