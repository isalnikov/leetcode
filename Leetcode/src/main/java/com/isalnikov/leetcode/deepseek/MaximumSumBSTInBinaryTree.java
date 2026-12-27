/**
 * LeetCode 1373 — Maximum Sum BST in Binary Tree (Hard).
 * https://leetcode.com/problems/maximum-sum-bst-in-binary-tree/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 20, 2, 2 + 12 000+ случайных деревьев против brute-force.
 *
 * ЧТО: максимальная сумма ключей поддерева, являющегося BST; пустое
 * поддерево разрешено (ans>=0); значения могут быть отрицательными.
 *
 * ПОЧЕМУ: post-order DFS возвращает {isBST,min,max,sum} или null;
 * условие left.max < node.val < right.min; сумма в long; глобальный max; O(n).
 *
 * МИНИ-ПРИМЕР: [1,4,3,2,4,2,5,null,...,4,6] → 20 (корень 3: 2+3+5+4+6);
 * [4,3,null,1,2] → 2; [2,2,2] → 2.
 * Сложность: O(n) время, O(h) память стека.
 */
package com.isalnikov.leetcode.deepseek;

public class MaximumSumBSTInBinaryTree {

    private long best = 0;

    /**
     * Post-order DFS; для не-BST возвращает null.
     */
    public int maxSumBST(TreeNode root) {
        best = 0;
        dfs(root);
        return (int) best;
    }

    private long[] dfs(TreeNode node) {
        if (node == null) {
            return new long[]{1, Long.MAX_VALUE, Long.MIN_VALUE, 0};
        }
        long[] left = dfs(node.left);
        long[] right = dfs(node.right);
        if (left == null || right == null) {
            return null;
        }
        if (left[2] >= node.val || node.val >= right[1]) {
            return null;
        }
        long sum = left[3] + node.val + right[3];
        best = Math.max(best, sum);
        long min = Math.min(left[1], node.val);
        long max = Math.max(right[2], node.val);
        return new long[]{1, min, max, sum};
    }
}
