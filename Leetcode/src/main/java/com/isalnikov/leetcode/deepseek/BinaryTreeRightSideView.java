/**
 * LeetCode 199 — Binary Tree Right Side View (Medium).
 * https://leetcode.com/problems/binary-tree-right-side-view/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeRightSideView {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: значения узлов, видимых с правой стороны (самый правый узел уровня).
     *
     * Инсайт (BFS по уровням): на каждом уровне берём ПОСЛЕДНИЙ узел (самый правый).
     *
     * Время O(n), память O(w).
     */
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();
            TreeNode last = null;
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                last = node;
                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }
            res.add(last.val);
        }
        return res;
    }
}
