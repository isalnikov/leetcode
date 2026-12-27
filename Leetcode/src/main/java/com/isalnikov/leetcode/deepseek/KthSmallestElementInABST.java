/**
 * LeetCode 230 — Kth Smallest Element in a BST (Medium).
 * https://leetcode.com/problems/kth-smallest-element-in-a-bst/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class KthSmallestElementInABST {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: k-й наименьший элемент в BST (1-индексация).
     *
     * Инсайт (итеративный in-order со стеком): спуск по левой спирали, pop и
     * обратный отсчёт k; останов на k-м узле.
     *
     * Время O(h + k), память O(h).
     */
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (true) {
            while (cur != null) { stack.push(cur); cur = cur.left; }
            cur = stack.pop();
            if (--k == 0) return cur.val;
            cur = cur.right;
        }
    }
}
