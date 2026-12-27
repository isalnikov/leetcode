/**
 * LeetCode 44 — Wildcard Matching (Hard).
 * https://leetcode.com/problems/wildcard-matching/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class WildcardMatching {

    /**
     * Задача: сопоставить s и шаблон p целиком ('?' — один символ, '*' — любая
     * последовательность, в т.ч. пустая).
     *
     * Инсайт (жадный two-pointer с откатом к последней '*'): запоминаем (starIdx,
     * matchIdx) на '*'; при несовпадении откатываемся — '*' съедает ещё один символ s.
     * Остаток шаблона должен состоять только из '*'.
     *
     * Время O(n*m) в худшем, O(n) амортизированно, память O(1).
     */
    public boolean isMatch(String s, String p) {
        int sIdx = 0, pIdx = 0, starIdx = -1, matchIdx = 0;
        int n = s.length(), m = p.length();
        while (sIdx < n) {
            if (pIdx < m && (p.charAt(pIdx) == '?' || p.charAt(pIdx) == s.charAt(sIdx))) {
                sIdx++;
                pIdx++;
            } else if (pIdx < m && p.charAt(pIdx) == '*') {
                starIdx = pIdx;
                matchIdx = sIdx;
                pIdx++;
            } else if (starIdx != -1) {
                pIdx = starIdx + 1;
                matchIdx++;
                sIdx = matchIdx;
            } else {
                return false;
            }
        }
        while (pIdx < m && p.charAt(pIdx) == '*') pIdx++;
        return pIdx == m;
    }
}
