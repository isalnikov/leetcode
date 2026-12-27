/**
 * LeetCode 301 — Remove Invalid Parentheses (Hard).
 * https://leetcode.com/problems/remove-invalid-parentheses/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class RemoveInvalidParentheses {

    /**
     * Задача: мин. удаление скобок для валидности; все результаты.
     *
     * Инсайт (BFS по уровням): каждый уровень = +1 удаление; первый валидный
     * уровень = минимум; удаляем только '(' и ')'; дедуп HashSet.
     *
     * Худшее O(2^n), n<=25.
     */
    public List<String> removeInvalidParentheses(String s) {
        List<String> res = new ArrayList<>();
        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.add(s); visited.add(s);
        boolean found = false;
        while (!queue.isEmpty()) {
            int size = queue.size();
            found = false;
            for (int i = 0; i < size; i++) {
                String cur = queue.poll();
                if (isValid(cur)) { res.add(cur); found = true; }
                else if (!found) {
                    for (int j = 0; j < cur.length(); j++) {
                        char c = cur.charAt(j);
                        if (c != '(' && c != ')') continue;
                        String next = cur.substring(0, j) + cur.substring(j + 1);
                        if (visited.add(next)) queue.add(next);
                    }
                }
            }
            if (found) break;
        }
        return res;
    }

    private boolean isValid(String s) {
        int open = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') open++;
            else if (c == ')') { if (open == 0) return false; open--; }
        }
        return open == 0;
    }
}
