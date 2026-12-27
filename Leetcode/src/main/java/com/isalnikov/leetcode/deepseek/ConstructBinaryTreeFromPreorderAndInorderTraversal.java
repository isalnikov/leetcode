/**
 * LeetCode 105 — Construct Binary Tree from Preorder and Inorder Traversal (Medium).
 * https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class ConstructBinaryTreeFromPreorderAndInorderTraversal {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    private final Map<Integer, Integer> inIndex = new HashMap<>();

    /**
     * Задача: восстановить бинарное дерево по обходам preorder и inorder.
     *
     * Инсайт: preorder[preStart] = корень; карта value→индекс в inorder за O(1) даёт
     * его позицию и размеры левого/правого поддеревьев, отрезки режутся в обоих массивах.
     *
     * Время O(n), память O(n).
     */
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) inIndex.put(inorder[i], i);
        return build(preorder, 0, 0, inorder.length - 1);
    }

    private TreeNode build(int[] pre, int preStart, int inStart, int inEnd) {
        if (inStart > inEnd) return null;
        int rootVal = pre[preStart];
        TreeNode root = new TreeNode(rootVal);
        int rootIdx = inIndex.get(rootVal);
        int leftSize = rootIdx - inStart;
        root.left  = build(pre, preStart + 1, inStart, rootIdx - 1);
        root.right = build(pre, preStart + 1 + leftSize, rootIdx + 1, inEnd);
        return root;
    }
}
