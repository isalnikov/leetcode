/**
 * LeetCode 110 — Path Sum (Easy).
 * https://leetcode.com/problems/path-sum/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class PathSum {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: есть ли в дереве путь корень→лист, сумма значений которого равна targetSum.
     *
     * Инсайт (рекурсия): вычитаем значение узла из цели; на листе сверяем остаток;
     * в промежуточном узле — ИЛИ по детям.
     *
     * Время O(n), память O(h).
     */
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;
        if (root.left == null && root.right == null) return root.val == targetSum;
        int remaining = targetSum - root.val;
        return hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining);
    }
}
