/**
 * LeetCode 107 — Binary Tree Level Order Traversal II (Medium).
 * https://leetcode.com/problems/binary-tree-level-order-traversal-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class BinaryTreeLevelOrderTraversalII {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: обход дерева по уровням снизу вверх (уровень листьев — первым).
     *
     * Инсайт: BFS по уровням, затем разворот списка уровней (Collections.reverse).
     *
     * Время O(n), память O(w).
     */
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) return levels;
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            levels.add(level);
        }
        Collections.reverse(levels);
        return levels;
    }
}
