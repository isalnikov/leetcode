/**
 * LeetCode 250 (Same Tree, = LC 100) (Easy).
 * https://leetcode.com/problems/same-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SameTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: идентичны ли два бинарных дерева (структура + значения).
     *
     * Инсайт (рекурсия): корни равны и левые/правые поддерева равны попарно.
     *
     * Время O(n), память O(h).
     */
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;
        if (p.val != q.val) return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
