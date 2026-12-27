/**
 * LeetCode 110 — Balanced Binary Tree (Easy).
 * https://leetcode.com/problems/balanced-binary-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class BalancedBinaryTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: сбалансированное ли дерево (высоты поддеревьев каждого узла ≤ 1).
     *
     * Инсайт (bottom-up): height() возвращает высоту либо -1 (сентинел дисбаланса,
     * всплывающий к корню) — каждый узел посещается один раз.
     *
     * Время O(n), память O(h).
     */
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    private int height(TreeNode node) {
        if (node == null) return 0;
        int left = height(node.left);
        if (left == -1) return -1;
        int right = height(node.right);
        if (right == -1) return -1;
        if (Math.abs(left - right) > 1) return -1;
        return Math.max(left, right) + 1;
    }
}
