/**
 * LeetCode 95 — Unique Binary Search Trees II (Medium).
 * https://leetcode.com/problems/unique-binary-search-trees-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class UniqueBinarySearchTreesII {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: все структурно уникальные BST с узлами 1..n.
     *
     * Инсайт (рекурсивный перебор корня): для диапазона [lo,hi] любой r — корень;
     * левые = build(lo,r-1), правые = build(r+1,hi); берём их декартово произведение.
     *
     * Время/память O(n * C(n)), C(n) — число Каталана.
     */
    public List<TreeNode> generateTrees(int n) {
        if (n == 0) return new ArrayList<>();
        return build(1, n);
    }

    private List<TreeNode> build(int lo, int hi) {
        List<TreeNode> res = new ArrayList<>();
        if (lo > hi) { res.add(null); return res; }
        for (int r = lo; r <= hi; r++) {
            List<TreeNode> lefts = build(lo, r - 1);
            List<TreeNode> rights = build(r + 1, hi);
            for (TreeNode l : lefts)
                for (TreeNode rt : rights) {
                    TreeNode root = new TreeNode(r);
                    root.left = l;
                    root.right = rt;
                    res.add(root);
                }
        }
        return res;
    }
}
