/**
 * LeetCode 111 — Minimum Depth of Binary Tree (Easy).
 * https://leetcode.com/problems/minimum-depth-of-binary-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class MinimumDepthOfBinaryTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: минимальная глубина до ближайшего ЛИСТА (у листа нет детей).
     *
     * Инсайт (рекурсия): если один ребёнок null — спускаемся только в непустую сторону
     * (отсутствующий ребёнок — не лист, иначе ответ занизится); иначе 1 + min(left,right).
     *
     * Время O(n), память O(h).
     */
    public int minDepth(TreeNode root) {
        if (root == null) return 0;
        if (root.left == null) return 1 + minDepth(root.right);
        if (root.right == null) return 1 + minDepth(root.left);
        return 1 + Math.min(minDepth(root.left), minDepth(root.right));
    }
}
