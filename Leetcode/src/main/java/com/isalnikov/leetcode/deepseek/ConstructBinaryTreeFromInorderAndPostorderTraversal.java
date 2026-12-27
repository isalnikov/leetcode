/**
 * LeetCode 106 — Construct Binary Tree from Inorder and Postorder Traversal (Medium).
 * https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class ConstructBinaryTreeFromInorderAndPostorderTraversal {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    private int[] post;
    private final Map<Integer, Integer> idx = new HashMap<>();

    /**
     * Задача: восстановить дерево по обходам inorder и postorder.
     *
     * Инсайт: postorder[postEnd] = корень поддерева; карта value→индекс в inorder за O(1)
     * делит массив на поддеревья; границы в postorder вычисляются по их размерам.
     *
     * Время O(n), память O(n).
     */
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        this.post = postorder;
        for (int i = 0; i < inorder.length; i++) idx.put(inorder[i], i);
        return build(0, inorder.length - 1, postorder.length - 1);
    }

    private TreeNode build(int inStart, int inEnd, int postEnd) {
        if (inStart > inEnd) return null;
        int rootVal = post[postEnd];
        TreeNode root = new TreeNode(rootVal);
        int rootIdx = idx.get(rootVal);
        int rightSize = inEnd - rootIdx;
        root.right = build(rootIdx + 1, inEnd, postEnd - 1);
        root.left  = build(inStart, rootIdx - 1, postEnd - rightSize - 1);
        return root;
    }
}
