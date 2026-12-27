/**
 * LeetCode 187 — Repeated DNA Sequences (Medium).
 * https://leetcode.com/problems/repeated-dna-sequences/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RepeatedDnaSequences {

    /**
     * Задача: все 10-буквенные подстроки ДНК, встречающиеся дважды или более.
     *
     * Инсайт (скользящее окно + два HashSet): seen (виденные) и repeated (дубли);
     * если окно уже в seen → добавляем в repeated.
     *
     * Время O(n), память O(n).
     */
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> seen = new HashSet<>();
        Set<String> repeated = new HashSet<>();
        for (int i = 0; i + 10 <= s.length(); i++) {
            String sub = s.substring(i, i + 10);
            if (!seen.add(sub)) repeated.add(sub);
        }
        return new ArrayList<>(repeated);
    }
}
