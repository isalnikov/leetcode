/**
 * LeetCode 1096 — Brace Expansion II (Hard).
 * https://leetcode.com/problems/brace-expansion-ii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры + 2000 случайных выражений против независимого вычислителя.
 *
 * ЧТО: выражение из букв, '{', '}', ','; запятая = объединение множеств,
 * конкатенация = декартово произведение; вернуть отсортированный список строк.
 *
 * ПОЧЕМУ: рекурсивный спуск: expr = term (',' term)* (union), term = factor+
 * (декартово произведение), factor = letter | '{' expr '}'; Set<String> для
 * уникальности; сортировка в конце.
 *
 * МИНИ-ПРИМЕР: "{a,b}{c,{d,e}}" → ["ac","ad","ae","bc","bd","be"];
 *   "{{a,z},a{b,c},{ab,z}}" → ["a","ab","ac","z"].
 * Сложность: O(L * N), N — суммарная длина результата.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BraceExpansionII {

    private String s;
    private int pos;

    /**
     * Рекурсивный разбор выражения в множество строк.
     */
    public List<String> braceExpansionII(String expression) {
        s = expression;
        pos = 0;
        Set<String> result = parseExpr();
        List<String> list = new ArrayList<>(result);
        Collections.sort(list);
        return list;
    }

    private Set<String> parseExpr() {
        Set<String> result = new HashSet<>(parseTerm());
        while (pos < s.length() && s.charAt(pos) == ',') {
            pos++;
            result.addAll(parseTerm());
        }
        return result;
    }

    private Set<String> parseTerm() {
        Set<String> result = new HashSet<>();
        result.add("");
        while (pos < s.length() && s.charAt(pos) != ',' && s.charAt(pos) != '}') {
            result = multiply(result, parseFactor());
        }
        return result;
    }

    private Set<String> parseFactor() {
        if (s.charAt(pos) == '{') {
            pos++;
            Set<String> inside = parseExpr();
            pos++;
            return inside;
        }
        String letter = String.valueOf(s.charAt(pos));
        pos++;
        Set<String> result = new HashSet<>();
        result.add(letter);
        return result;
    }

    private Set<String> multiply(Set<String> a, Set<String> b) {
        Set<String> result = new HashSet<>();
        for (String x : a) {
            for (String y : b) {
                result.add(x + y);
            }
        }
        return result;
    }
}
