/**
 * LeetCode 316 — Remove Duplicate Letters (Hard).
 * https://leetcode.com/problems/remove-duplicate-letters/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class RemoveDuplicateLetters {

    /**
     * Задача: удалить дубликаты букв, каждая ровно один раз, лексикографический минимум.
     *
     * Инсайт (монотонный стек): пока вершина > текущей и встретится ещё (last>i) — снимаем;
     * иначе кладём. inStack сбрасываем при снятии.
     *
     * Время O(n), память O(1) (26 букв).
     */
    public String removeDuplicateLetters(String s) {
        int n = s.length();
        int[] last = new int[26];
        for (int i = 0; i < n; i++) last[s.charAt(i) - 'a'] = i;
        boolean[] inStack = new boolean[26];
        char[] stack = new char[26];
        int top = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            int idx = c - 'a';
            if (inStack[idx]) continue;
            while (top > 0 && stack[top - 1] > c && last[stack[top - 1] - 'a'] > i) {
                inStack[stack[top - 1] - 'a'] = false;
                top--;
            }
            stack[top++] = c;
            inStack[idx] = true;
        }
        return new String(stack, 0, top);
    }
}
