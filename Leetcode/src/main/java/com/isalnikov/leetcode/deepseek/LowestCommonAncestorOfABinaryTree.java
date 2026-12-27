/**
 * LeetCode 236 — Lowest Common Ancestor of a Binary Tree (Medium).
 * https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class LowestCommonAncestorOfABinaryTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: LCA двух узлов в произвольном бинарном дереве.
     *
     * Инсайт (пост-обход): база null/p/q; если обе ветки != null — текущий узел — LCA.
     *
     * Время O(n), память O(h).
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) return root;
        return left != null ? left : right;
    }
}
