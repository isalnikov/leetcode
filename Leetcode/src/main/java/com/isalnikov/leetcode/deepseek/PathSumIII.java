/**
 * LeetCode 113 — Path Sum III (Medium).
 * https://leetcode.com/problems/path-sum-iii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class PathSumIII {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: число нисходящих путей (родитель→потомок, начало/конец в любом узле)
     * с суммой равной targetSum.
     *
     * Инсайт (префиксные суммы): путь между узлами = cur - oldPrefix; для текущего узла
     * ищем oldPrefix = cur - target. HashMap<Long,...> (значения до 1e9); бэктрек обязателен.
     *
     * Время O(n), память O(n).
     */
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefix = new HashMap<>();
        prefix.put(0L, 1);
        return dfs(root, 0L, (long) targetSum, prefix);
    }

    private int dfs(TreeNode node, long cur, long target, Map<Long, Integer> prefix) {
        if (node == null) return 0;
        cur += node.val;
        int count = prefix.getOrDefault(cur - target, 0);
        prefix.merge(cur, 1, Integer::sum);
        count += dfs(node.left, cur, target, prefix);
        count += dfs(node.right, cur, target, prefix);
        prefix.merge(cur, -1, Integer::sum);
        return count;
    }
}
