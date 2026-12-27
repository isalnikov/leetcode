/**
 * LeetCode 114 — Flatten Binary Tree to Linked List (Medium).
 * https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class FlattenBinaryTreeToLinkedList {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: развернуть дерево на месте в preorder-«список» (right = следующий, left = null).
     *
     * Инсайт (Morris-подобно, O(1) доп. памяти): у узла с левым потомком пришиваем
     * старый right к самому правому узлу левого поддерева, левое переносим вправо.
     *
     * Время O(n), память O(1).
     */
    public void flatten(TreeNode root) {
        TreeNode current = root;
        while (current != null) {
            if (current.left != null) {
                TreeNode rightmost = current.left;
                while (rightmost.right != null) rightmost = rightmost.right;
                rightmost.right = current.right;
                current.right = current.left;
                current.left = null;
            }
            current = current.right;
        }
    }
}
