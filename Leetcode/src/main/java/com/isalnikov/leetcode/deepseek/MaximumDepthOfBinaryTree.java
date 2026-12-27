/**
 * LeetCode 104 — Maximum Depth of Binary Tree (Easy).
 * https://leetcode.com/problems/maximum-depth-of-binary-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MaximumDepthOfBinaryTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: максимальная глубина бинарного дерева.
     *
     * Инсайт (рекурсия): null → 0; иначе 1 + max(maxDepth(left), maxDepth(right)).
     *
     * Время O(n), память O(h).
     */
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
