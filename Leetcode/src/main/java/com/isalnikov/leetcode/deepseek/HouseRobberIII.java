/**
 * LeetCode 337 — House Robber III (Medium).
 * https://leetcode.com/problems/house-robber-iii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class HouseRobberIII {

    static class TreeNode {
        int val; HouseRobberIII.TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
        TreeNode(int v, HouseRobberIII.TreeNode l, HouseRobberIII.TreeNode r) { val = v; left = l; right = r; }
    }

    /**
     * Задача: макс. сумма без грабежа родителя+потомка (бинарное дерево).
     *
     * Инсайт (tree DP): для узла пара (robbed, notRobbed); robbed = val + not(дети);
     * notRobbed = max(дети).
     *
     * Время O(n), память O(h).
     */
    public int rob(TreeNode root) {
        int[] res = dfs(root);
        return Math.max(res[0], res[1]);
    }

    private int[] dfs(TreeNode node) {
        if (node == null) return new int[]{0, 0};
        int[] l = dfs(node.left), r = dfs(node.right);
        int robbed = node.val + l[1] + r[1];
        int notRobbed = Math.max(l[0], l[1]) + Math.max(r[0], r[1]);
        return new int[]{robbed, notRobbed};
    }
}
