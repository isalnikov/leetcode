/**
 * LeetCode 124 — Binary Tree Maximum Path Sum (Hard).
 * https://leetcode.com/problems/binary-tree-maximum-path-sum/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class BinaryTreeMaximumPathSum {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    private int answer = Integer.MIN_VALUE;

    /**
     * Задача: максимальная сумма пути в дереве (путь может «перегибаться» в узле).
     *
     * Инсайт (DFS): выигрыш вниз = val + max(0, левый, правый); ответ —
     * max(val + левый + правый) (путь-изгиб); наверх отдаём одно плечо.
     *
     * Время O(n), память O(h).
     */
    public int maxPathSum(TreeNode root) {
        dfs(root);
        return answer;
    }

    private int dfs(TreeNode node) {
        if (node == null) return 0;
        int leftGain = Math.max(0, dfs(node.left));
        int rightGain = Math.max(0, dfs(node.right));
        answer = Math.max(answer, node.val + leftGain + rightGain);
        return node.val + Math.max(leftGain, rightGain);
    }
}
