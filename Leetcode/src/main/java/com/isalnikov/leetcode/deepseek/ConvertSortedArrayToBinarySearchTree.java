/**
 * LeetCode 108 — Convert Sorted Array to Binary Search Tree (Easy).
 * https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ConvertSortedArrayToBinarySearchTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: преобразовать строго возрастающий массив в сбалансированное по высоте BST.
     *
     * Инсайт: середина отрезка — корень; левая/правая половины рекурсивно строят поддерева
     * (разница высот ≤ 1 → сбалансированность по построению).
     *
     * Время O(n), дополнительная память O(log n).
     */
    public TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private TreeNode build(int[] nums, int lo, int hi) {
        if (lo > hi) return null;
        int mid = lo + (hi - lo) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = build(nums, lo, mid - 1);
        root.right = build(nums, mid + 1, hi);
        return root;
    }
}
