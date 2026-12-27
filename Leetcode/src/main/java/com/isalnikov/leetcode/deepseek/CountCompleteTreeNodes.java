/**
 * LeetCode 222 — Count Complete Tree Nodes (Medium).
 * https://leetcode.com/problems/count-complete-tree-nodes/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class CountCompleteTreeNodes {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: число узлов полного бинарного дерева (лучше чем O(n)).
     *
     * Инсайт (спуск по хребтам): hLeft==hRight → идеальное поддерево → 2^h-1;
     * иначе рекурсия left + right + 1.
     *
     * Время O(log² n), память O(log n).
     */
    public int countNodes(TreeNode root) {
        if (root == null) return 0;
        int hLeft = heightLeft(root);
        int hRight = heightRight(root);
        if (hLeft == hRight) return (1 << hLeft) - 1;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    private int heightLeft(TreeNode node) {
        int h = 0;
        while (node != null) { h++; node = node.left; }
        return h;
    }

    private int heightRight(TreeNode node) {
        int h = 0;
        while (node != null) { h++; node = node.right; }
        return h;
    }
}
