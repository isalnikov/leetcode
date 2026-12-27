/**
 * LeetCode 109 — Convert Sorted List to Binary Search Tree (Medium).
 * https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ConvertSortedListToBinarySearchTree {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
    }

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: отсортированный по возрастанию список → сбалансированное BST.
     *
     * Инсайт: список копируем в массив (O(1) доступ к середине), затем середина = корень,
     * половины рекурсивно дают поддеревья (высота O(log n)).
     *
     * Время O(n), память O(n).
     */
    public TreeNode sortedListToBST(ListNode head) {
        int n = 0;
        for (ListNode p = head; p != null; p = p.next) n++;
        int[] a = new int[n];
        int i = 0;
        for (ListNode p = head; p != null; p = p.next) a[i++] = p.val;
        return build(a, 0, n - 1);
    }

    private TreeNode build(int[] a, int lo, int hi) {
        if (lo > hi) return null;
        int mid = lo + (hi - lo) / 2;
        TreeNode node = new TreeNode(a[mid]);
        node.left = build(a, lo, mid - 1);
        node.right = build(a, mid + 1, hi);
        return node;
    }
}
