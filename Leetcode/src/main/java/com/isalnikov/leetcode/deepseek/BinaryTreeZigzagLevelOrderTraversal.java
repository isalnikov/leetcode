/**
 * LeetCode 103 — Binary Tree Zigzag Level Order Traversal (Medium).
 * https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class BinaryTreeZigzagLevelOrderTraversal {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: зигзагообразный обход по уровням (слева направо, затем справа налево).
     *
     * Инсайт: BFS по уровням; нечётные уровни разворачиваем через Collections.reverse.
     *
     * Время O(n), память O(w).
     */
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        boolean flag = false;
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            if (flag) Collections.reverse(level);
            res.add(level);
            flag = !flag;
        }
        return res;
    }
}
