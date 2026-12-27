/**
 * LeetCode 96 — Unique Binary Search Trees (Medium).
 * https://leetcode.com/problems/unique-binary-search-trees/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class UniqueBinarySearchTrees {

    /**
     * Задача: число структурно уникальных BST с n узлами (число Каталана C(n)).
     *
     * Инсайт: dp[i] = sum_{j=0..i-1} dp[j] * dp[i-1-j] (перебираем размер левого
     * поддерева). Для n ≤ 19 результат укладывается в int.
     *
     * Время O(n^2), память O(n).
     */
    public int numTrees(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        if (n >= 1) dp[1] = 1;
        for (int i = 2; i <= n; i++)
            for (int j = 0; j < i; j++)
                dp[i] += dp[j] * dp[i - 1 - j];
        return dp[n];
    }
}
