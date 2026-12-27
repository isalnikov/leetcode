/**
 * LeetCode 173 — Binary Search Tree Iterator (Medium).
 * https://leetcode.com/problems/binary-search-tree-iterator/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class BSTIterator {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    private final Deque<TreeNode> stack = new ArrayDeque<>();

    /**
     * Задача: итератор по BST в порядке возрастания, O(1) амортизированно, O(h) память.
     *
     * Инсайт (стек «левого хребта»): конструктор и next() спускаются влево;
     * next() снимает минимум и спускается влево в его правом поддереве.
     */
    public BSTIterator(TreeNode root) { pushLeft(root); }

    private void pushLeft(TreeNode node) {
        while (node != null) { stack.push(node); node = node.left; }
    }

    public int next() {
        TreeNode node = stack.pop();
        pushLeft(node.right);
        return node.val;
    }

    public boolean hasNext() { return !stack.isEmpty(); }
}
