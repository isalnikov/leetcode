/**
 * LeetCode 32 — Longest Valid Parentheses (Hard).
 * https://leetcode.com/problems/longest-valid-parentheses/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class LongestValidParentheses {

    /**
     * Задача: длина самой длинной правильной скобочной подстроки.
     *
     * Инсайт (стек индексов, «дно» = -1): для '(' кладём индекс; для ')'
     * снимаем верх; если стек опустел — эта ')' лишняя и становится новым дном;
     * иначе длина текущей валидной группы = i - стеку. Максимум — ответ.
     *
     * Время O(n), память O(n).
     */
    public int longestValidParentheses(String s) {
        int best = 0;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(-1);
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') st.push(i);
            else {
                st.pop();
                if (st.isEmpty()) st.push(i);            // лишняя ')' — новое дно
                else best = Math.max(best, i - st.peek());
            }
        }
        return best;
    }
}
