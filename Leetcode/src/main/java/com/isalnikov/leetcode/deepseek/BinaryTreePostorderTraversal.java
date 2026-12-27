/**
 * LeetCode 145 — Binary Tree Postorder Traversal (Easy).
 * https://leetcode.com/problems/binary-tree-postorder-traversal/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class BinaryTreePostorderTraversal {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: postorder-обход (левый, правый, корень) итеративно.
     *
     * Инсайт: зеркальный preorder (корень, правый, левый) с добавлением в голову
     * LinkedList даёт порядок (левый, правый, корень).
     *
     * Время O(n), память O(n).
     */
    public java.util.List<Integer> postorderTraversal(TreeNode root) {
        LinkedList<Integer> res = new LinkedList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            res.addFirst(node.val);
            if (node.left != null) stack.push(node.left);
            if (node.right != null) stack.push(node.right);
        }
        return res;
    }
}
