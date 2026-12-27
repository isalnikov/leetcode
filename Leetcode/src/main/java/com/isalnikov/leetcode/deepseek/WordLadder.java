/**
 * LeetCode 127 — Word Ladder (Hard).
 * https://leetcode.com/problems/word-ladder/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class WordLadder {

    /**
     * Задача: длина кратчайшей цепочки слов beginWord→endWord (или 0, если пути нет).
     *
     * Инсайт: BFS по уровням; соседи генерируются заменой каждой буквы на a..z;
     * при достижении endWord возвращаем текущий уровень + 1.
     *
     * Время O(N·L·26), память O(N·L).
     */
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        dict.remove(beginWord);
        int level = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                char[] chars = queue.poll().toCharArray();
                for (int j = 0; j < chars.length; j++) {
                    char original = chars[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[j] = c;
                        String next = new String(chars);
                        if (next.equals(endWord)) return level + 1;
                        if (dict.remove(next)) queue.offer(next);
                    }
                    chars[j] = original;
                }
            }
            level++;
        }
        return 0;
    }
}
