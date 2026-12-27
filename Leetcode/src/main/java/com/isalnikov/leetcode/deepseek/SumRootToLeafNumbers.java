/**
 * LeetCode 129 — Sum Root to Leaf Numbers (Medium).
 * https://leetcode.com/problems/sum-root-to-leaf-numbers/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SumRootToLeafNumbers {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode() {}
        TreeNode(int v) { val = v; }
    }

    /**
     * Задача: сумма всех чисел, заданных путями от корня до листа.
     *
     * Инсайт (DFS с аккумулятором): несём current = current*10 + val; в листе
     * возвращаем число, иначе суммируем обоих потомков.
     *
     * Время O(n), память O(h).
     */
    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, int current) {
        if (node == null) return 0;
        current = current * 10 + node.val;
        if (node.left == null && node.right == null) return current;
        return dfs(node.left, current) + dfs(node.right, current);
    }
}
