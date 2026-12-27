/**
 * LeetCode 211 — Design Add and Search Words Data Structure (Medium).
 * https://leetcode.com/problems/design-add-and-search-words-data-structure/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class DesignAddAndSearchWordsDataStructure {

    private static class Node {
        Node[] children = new Node[26];
        boolean isEnd = false;
    }

    private final Node root = new Node();

    /**
     * Задача: словарь с addWord и search, где '.' = любой одиночный символ.
     *
     * Инсайт (бор + бэктрекинг): на букве — единственный переход, на '.' — перебор
     * всех детей; первый успешный даёт true.
     *
     * addWord O(L); search O(L) в норме, худший O(26^L).
     */
    public void addWord(String word) {
        Node cur = root;
        for (int i = 0; i < word.length(); i++) {
            int c = word.charAt(i) - 'a';
            if (cur.children[c] == null) cur.children[c] = new Node();
            cur = cur.children[c];
        }
        cur.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    private boolean dfs(Node node, String word, int index) {
        if (node == null) return false;
        if (index == word.length()) return node.isEnd;
        char ch = word.charAt(index);
        if (ch == '.') {
            for (Node child : node.children) if (dfs(child, word, index + 1)) return true;
            return false;
        }
        return dfs(node.children[ch - 'a'], word, index + 1);
    }
}
