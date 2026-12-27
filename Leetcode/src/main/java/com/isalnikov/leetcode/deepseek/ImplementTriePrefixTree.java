/**
 * LeetCode 208 — Implement Trie (Prefix Tree) (Medium).
 * https://leetcode.com/problems/implement-trie-prefix-tree/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ImplementTriePrefixTree {

    private static class Node {
        Node[] children = new Node[26];
        boolean isEnd = false;
    }

    private final Node root;

    /**
     * Задача: префиксное дерево (Trie): insert, search (точное слово), startsWith.
     *
     * Инсайт: узел = children[26] + флаг isEnd; поиск/префикс переиспользуют спуск walk().
     *
     * O(L) на операцию.
     */
    public ImplementTriePrefixTree() { root = new Node(); }

    public void insert(String word) {
        Node cur = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (cur.children[idx] == null) cur.children[idx] = new Node();
            cur = cur.children[idx];
        }
        cur.isEnd = true;
    }

    public boolean search(String word) {
        Node node = walk(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return walk(prefix) != null;
    }

    private Node walk(String s) {
        Node cur = root;
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (cur.children[idx] == null) return null;
            cur = cur.children[idx];
        }
        return cur;
    }
}
