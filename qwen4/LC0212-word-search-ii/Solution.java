/*
 * Alternative solution by qwen4-multilingual (LeetCode 212. word-search-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7717c6faffe9dHcsniNvMBW1f (LC212 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 212 "Word Search II": на доске m x n из букв найти все слова из списка words,
    // которые можно собрать по соседним клеткам (гориз./верт.), не переиспользуя клетку в одном слове.
    //
    // Идея: строим префиксное дерево (Trie) из всех слов, затем DFS из каждой клетки доски.
    // Обход идёт по вершинам трие и «умирает», как только префикс потерялся в дереве —
    // это отссекает огромные поддерева поиска: вместо 4^L на каждое слово — один общий обход,
    // где каждая клетка проверяется только пока путь совпадает с каким-то суффиксом слов.
    // Посещённую клетку помечаем перезаписью ('#'), возвращая букву назад (без доп. visited).

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word; // непусто, если здесь заканчивается слово
    }

    private TrieNode root = new TrieNode();
    private int m, n;
    private static final int[] DX = {1, -1, 0, 0};
    private static final int[] DY = {0, 0, 1, -1};

    public List<String> findWords(char[][] board, String[] words) {
        m = board.length;
        n = board[0].length;
        for (String w : words) insert(w);
        List<String> res = new ArrayList<>();
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                dfs(board, i, j, root, res);
        return res;
    }

    private void insert(String w) {
        TrieNode cur = root;
        for (char c : w.toCharArray()) {
            if (cur.children[c - 'a'] == null) cur.children[c - 'a'] = new TrieNode();
            cur = cur.children[c - 'a'];
        }
        cur.word = w;
    }

    private void dfs(char[][] board, int i, int j, TrieNode parent, List<String> res) {
        char c = board[i][j];
        if (c == '#' || parent.children[c - 'a'] == null) return; // тупик: обрезаем ветку
        TrieNode node = parent.children[c - 'a'];
        if (node.word != null) {
            res.add(node.word);
            node.word = null; // не дублировать слово
        }
        board[i][j] = '#'; // помечаем посещённой
        for (int d = 0; d < 4; d++) {
            int x = i + DX[d], y = j + DY[d];
            if (x >= 0 && x < m && y >= 0 && y < n) dfs(board, x, y, node, res);
        }
        board[i][j] = c; // откат
    }

    // Сложность: построение трие O(Σ|w|); поиск — в худшем случае O(m*n*4^L),
    // но на практике дерево жёстко обрезает обход общими префиксами слов.
    // Память: O(Σ|w|*26) на трие + O(m*n) стек DFS.
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классическое решение через Trie + DFS с откатами — строим префиксное дерево из всех слов, из каждой клетки доски идём DFS, спрингуясь, как только префикс не найден в трие; посещённые клетки помечаем перезаписью.
 * - Дедупликация: обнуляем `node.word` после нахождения слова, поэтому результат без повторов.
 * - Сложность: время O(Σ|w| + m·n·4^L) в худшем случае, память O(Σ|w|·26); на реальных данных трие даёт сильное отсечение.
 * - Метод известный (стандартное решение LeetCode 212), не подглядывал — написан по памяти.
 */
