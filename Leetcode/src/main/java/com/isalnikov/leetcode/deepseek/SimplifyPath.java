/**
 * LeetCode 71 — Simplify Path (Medium).
 * https://leetcode.com/problems/simplify-path/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class SimplifyPath {

    /**
     * Задача: канонизировать абсолютный Unix-путь.
     *
     * Инсайт (стек): сплит по '/'; "" и "." пропускаем, ".." — removeLast (в корне
     * игнор), иначе addLast. В конце склеиваем сегменты через '/'; пустой → "/".
     *
     * Время O(n), память O(n).
     */
    public String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) continue;
            if (part.equals("..")) { if (!stack.isEmpty()) stack.removeLast(); }
            else stack.addLast(part);
        }
        StringBuilder sb = new StringBuilder();
        for (String dir : stack) sb.append('/').append(dir);
        return sb.length() == 0 ? "/" : sb.toString();
    }
}
