/**
 * LeetCode 331 — Verify Preorder Serialization of a Binary Tree (Medium).
 * https://leetcode.com/problems/verify-preorder-serialization-of-a-binary-tree/
 * Accepted (Java). Арбитр: local-deepseek (корректный split; у другого баг на многозначных).
 */
package com.isalnikov.leetcode.deepseek;

public class VerifyPreorderSerializationOfABinaryTree {

    /**
     * Задача: корректна ли preorder-сериализация дерева (# = null).
     *
     * Инсайт (метод слотов): slots=1; токен потребляет слот (slots--), число даёт +2;
     * slots<0 → невалидно; в конце slots==0.
     *
     * Время O(n), память O(n) на токены.
     */
    public boolean isValidSerialization(String preorder) {
        String[] tokens = preorder.split(",");
        int slots = 1;
        for (String token : tokens) {
            slots--;
            if (slots < 0) return false;
            if (!token.equals("#")) slots += 2;
        }
        return slots == 0;
    }
}
