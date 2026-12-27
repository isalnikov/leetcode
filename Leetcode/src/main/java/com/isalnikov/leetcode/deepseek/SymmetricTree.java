/**
 * LeetCode 101 — Symmetric Tree (Easy).
 * https://leetcode.com/problems/symmetric-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SymmetricTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: является ли дерево зеркальным отражением самого себя.
     *
     * Инсайт: поддеревья зеркальны, если a.val==b.val и mirror(a.left,b.right) &
     * mirror(a.right,b.left) (крест-накрест).
     *
     * Время O(n), память O(h).
     */
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        return mirror(root.left, root.right);
    }

    private boolean mirror(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        if (a.val != b.val) return false;
        return mirror(a.left, b.right) && mirror(a.right, b.left);
    }
}
