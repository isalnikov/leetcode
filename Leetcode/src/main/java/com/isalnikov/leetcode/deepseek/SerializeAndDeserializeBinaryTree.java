/**
 * LeetCode 297 — Serialize and Deserialize Binary Tree (Hard, design).
 * https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 * На LeetCode — класс Codec; здесь standalone с вложенным TreeNode.
 */
package com.isalnikov.leetcode.deepseek;

public class SerializeAndDeserializeBinaryTree {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private int ptr;

    /**
     * Задача: сериализация/десериализация бинарного дерева.
     *
     * Инсайт (preorder + маркер "#"): каждый узел «ест» два следующих токена;
     * общий ptr (поле экземпляра) разделяется рекурсией.
     *
     * Время O(n), память O(n).
     */
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializeHelper(root, sb);
        return sb.toString();
    }

    private void serializeHelper(TreeNode node, StringBuilder sb) {
        if (node == null) { sb.append("#,"); return; }
        sb.append(node.val).append(",");
        serializeHelper(node.left, sb);
        serializeHelper(node.right, sb);
    }

    public TreeNode deserialize(String data) {
        String[] parts = data.split(",");
        ptr = 0;
        return deserializeHelper(parts);
    }

    private TreeNode deserializeHelper(String[] parts) {
        String tok = parts[ptr++];
        if (tok.equals("#")) return null;
        TreeNode node = new TreeNode(Integer.parseInt(tok));
        node.left = deserializeHelper(parts);
        node.right = deserializeHelper(parts);
        return node;
    }
}
