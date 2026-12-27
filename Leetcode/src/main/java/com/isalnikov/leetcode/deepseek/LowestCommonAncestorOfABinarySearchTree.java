/**
 * LeetCode 235 — Lowest Common Ancestor of a BST (Medium).
 * https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class LowestCommonAncestorOfABinarySearchTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: наименьший общий предок двух узлов в BST.
     *
     * Инсайт (свойство BST): оба меньше → влево; оба больше → вправо; иначе текущий узел — LCA.
     *
     * Время O(h), память O(1).
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode cur = root;
        while (cur != null) {
            if (p.val < cur.val && q.val < cur.val) cur = cur.left;
            else if (p.val > cur.val && q.val > cur.val) cur = cur.right;
            else return cur;
        }
        return null;
    }
}
