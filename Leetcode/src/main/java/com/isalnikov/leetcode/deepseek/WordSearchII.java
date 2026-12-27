/**
 * LeetCode 212 — Word Search II (Hard).
 * https://leetcode.com/problems/word-search-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class WordSearchII {

    private static class Node {
        Node[] next = new Node[26];
        String word;
    }

    private int m, n;

    /**
     * Задача: все слова из списка, собираемые на доске по соседним клеткам.
     *
     * Инсайт (префиксное дерево + DFS с отсечением): идём по доске и по трие
     * одновременно; ветка «умирает», если в трие нет ребра; клетка помечается '#'.
     *
     * Время O(m*n*4^L) худший, но трие сильно режет; память O(сумма длин).
     */
    public List<String> findWords(char[][] board, String[] words) {
        Node root = new Node();
        for (String w : words) {
            Node cur = root;
            for (char c : w.toCharArray()) {
                int i = c - 'a';
                if (cur.next[i] == null) cur.next[i] = new Node();
                cur = cur.next[i];
            }
            cur.word = w;
        }
        m = board.length; n = board[0].length;
        List<String> res = new ArrayList<>();
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                dfs(board, i, j, root, res);
        return res;
    }

    private void dfs(char[][] board, int i, int j, Node node, List<String> res) {
        if (i < 0 || i >= m || j < 0 || j >= n) return;
        char c = board[i][j];
        if (c == '#' || node.next[c - 'a'] == null) return;
        node = node.next[c - 'a'];
        if (node.word != null) { res.add(node.word); node.word = null; }
        board[i][j] = '#';
        dfs(board, i + 1, j, node, res);
        dfs(board, i - 1, j, node, res);
        dfs(board, i, j + 1, node, res);
        dfs(board, i, j - 1, node, res);
        board[i][j] = c;
    }
}
