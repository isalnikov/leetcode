/**
 * LeetCode 100 — Same Tree (Easy).
 * https://leetcode.com/problems/same-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode;

public class SameTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: идентичны ли два бинарных дерева (структура и значения).
     *
     * Инсайт: рекурсия — оба null → true; один null → false; значения разные → false;
     * иначе сравниваем левые и правые поддеревья.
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
