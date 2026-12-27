/**
 * LeetCode 112 — Path Sum II (Medium).
 * https://leetcode.com/problems/path-sum-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class PathSumII {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: вернуть все пути корень→лист, сумма значений которых равна targetSum.
     *
     * Инсайт (DFS + откат): один общий список path; на каждом узле add → рекурсия с
     * остатком → на листе сверяем → remove (поп).
     *
     * Время O(n * h), память O(h).
     */
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(root, targetSum, new ArrayList<>(), res);
        return res;
    }

    private void dfs(TreeNode node, int rem, List<Integer> path, List<List<Integer>> res) {
        if (node == null) return;
        path.add(node.val);
        rem -= node.val;
        if (node.left == null && node.right == null) {
            if (rem == 0) res.add(new ArrayList<>(path));
        } else {
            dfs(node.left, rem, path, res);
            dfs(node.right, rem, path, res);
        }
        path.remove(path.size() - 1);
    }
}
