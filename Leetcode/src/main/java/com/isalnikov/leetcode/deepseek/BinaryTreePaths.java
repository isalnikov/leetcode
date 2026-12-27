/**
 * LeetCode 257 — Binary Tree Paths (Easy).
 * https://leetcode.com/problems/binary-tree-paths/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class BinaryTreePaths {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: все пути корень→лист как "1->2->5".
     *
     * Инсайт (DFS с накоплением пути): на листе добавляем путь; иначе рекурсия
     * с префиксом "val->".
     *
     * Время O(n), память O(n).
     */
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> res = new ArrayList<>();
        if (root == null) return res;
        dfs(root, "", res);
        return res;
    }

    private void dfs(TreeNode node, String path, List<String> res) {
        if (node.left == null && node.right == null) { res.add(path + node.val); return; }
        String next = path + node.val + "->";
        if (node.left != null) dfs(node.left, next, res);
        if (node.right != null) dfs(node.right, next, res);
    }
}
