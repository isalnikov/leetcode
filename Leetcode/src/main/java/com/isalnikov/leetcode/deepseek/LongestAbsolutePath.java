/**
 * LeetCode 388 — Longest Absolute File Path (Medium).
 * https://leetcode.com/problems/longest-absolute-file-path/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class LongestAbsolutePath {

    /**
     * Задача: длина самого длинного абсолютного пути к файлу ('.' — файл,
     * табы — уровень вложенности, '/' — разделитель).
     *
     * Инсайт: pathLen[level] — префикс пути к каталогу-родителю (с '/');
     * файл → кандидат; каталог → pathLen[level+1] = curLen + 1.
     *
     * Время O(n), память O(L).
     */
    public int lengthLongestPath(String input) {
        String[] lines = input.split("\n");
        int[] pathLen = new int[lines.length + 1];
        int best = 0;
        for (String line : lines) {
            int level = 0;
            while (level < line.length() && line.charAt(level) == '\t') level++;
            String name = line.substring(level);
            int curLen = pathLen[level] + name.length();
            if (name.contains(".")) {
                best = Math.max(best, curLen);
            } else {
                pathLen[level + 1] = curLen + 1;
            }
        }
        return best;
    }
}
