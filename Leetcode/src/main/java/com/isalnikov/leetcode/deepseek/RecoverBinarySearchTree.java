/**
 * LeetCode 99 — Recover Binary Search Tree (Medium).
 * https://leetcode.com/problems/recover-binary-search-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class RecoverBinarySearchTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: в BST переставлены значения двух узлов — восстановить дерево, не меняя структуру.
     *
     * Инсайт: inorder корректного BST строго возрастает; обмен двух значений ломает
     * порядок. Первое нарушение prev>cur даёт first=prev, последнее — second=cur;
     * меняем значения first и second.
     *
     * Время O(n), память O(h).
     */
    public void recoverTree(TreeNode root) {
        TreeNode first = null, second = null, prev = null;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) { stack.push(cur); cur = cur.left; }
            cur = stack.pop();
            if (prev != null && prev.val > cur.val) {
                if (first == null) first = prev;
                second = cur;
            }
            prev = cur;
            cur = cur.right;
        }
        int tmp = first.val; first.val = second.val; second.val = tmp;
    }
}
