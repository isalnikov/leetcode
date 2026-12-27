/**
 * LeetCode 98 — Validate Binary Search Tree (Medium).
 * https://leetcode.com/problems/validate-binary-search-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ValidateBinarySearchTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: проверить, что дерево — корректное BST.
     *
     * Инсайт: рекурсия с диапазоном (low, high); левый потомок ограничен сверху
     * значением узла, правый — снизу. Long защищает от переполнения int.
     *
     * Время O(n), память O(h).
     */
    public boolean isValidBST(TreeNode root) {
        return valid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean valid(TreeNode node, long low, long high) {
        if (node == null) return true;
        if (node.val <= low || node.val >= high) return false;
        return valid(node.left, low, node.val) && valid(node.right, node.val, high);
    }
}
