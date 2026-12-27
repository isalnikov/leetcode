/**
 * LeetCode 1032 — Stream of Characters (Hard, design).
 * https://leetcode.com/problems/stream-of-characters/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * пример (12 запросов) + 30 случайных тестов против наивной проверки,
 * стресс 2000 слов/40000 запросов — OK.
 *
 * ЧТО: StreamChecker(words); query(letter) → true, если какое-то слово
 * словаря является суффиксом всего потока запрошенных символов.
 *
 * ПОЧЕМУ: суффикс читается с конца → trie из ПЕРЕВЁРНУТЫХ слов; query идёт
 * по истории потока от последнего символа к старым (не глубже maxLen);
 * терминал → true; отсутствие ребра → false.
 *
 * МИНИ-ПРИМЕР: ["cd","f","kl"] (обратные "dc","f","lk"), поток a,b,c,d:
 * на 'd' путь 'd'→'c' терминал "cd" → true; на 'f' → true; на 'l' → true.
 * Сложность: O(maxLen) на query, память O(сумма длин + запросы).
 */
package com.isalnikov.leetcode.deepseek;

public class StreamCheckerLC1032 {

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord;
    }

    private final TrieNode root = new TrieNode();
    private final StringBuilder stream = new StringBuilder();
    private int maxLen = 0;

    public StreamCheckerLC1032(String[] words) {
        for (String word : words) {
            maxLen = Math.max(maxLen, word.length());
            TrieNode node = root;
            for (int i = word.length() - 1; i >= 0; i--) {
                int c = word.charAt(i) - 'a';
                if (node.children[c] == null) {
                    node.children[c] = new TrieNode();
                }
                node = node.children[c];
            }
            node.isWord = true;
        }
    }

    public boolean query(char letter) {
        stream.append(letter);
        int n = stream.length();
        int limit = Math.min(n, maxLen);
        TrieNode node = root;
        for (int i = 0; i < limit; i++) {
            int c = stream.charAt(n - 1 - i) - 'a';
            TrieNode child = node.children[c];
            if (child == null) {
                break;
            }
            node = child;
            if (node.isWord) {
                return true;
            }
        }
        return false;
    }
}
