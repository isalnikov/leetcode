/**
 * LeetCode 226 — Invert Binary Tree (Easy).
 * https://leetcode.com/problems/invert-binary-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class InvertBinaryTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: зеркально отразить бинарное дерево; вернуть новый корень.
     *
     * Инсайт (рекурсивный обмен): на каждом узле меняем left/right местами,
     * рекурсивно обрабатываем поддеревья.
     *
     * Время O(n), память O(h).
     */
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode tmp = root.left;
        root.left = root.right;
        root.right = tmp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }
}
