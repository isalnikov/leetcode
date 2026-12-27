/**
 * LeetCode 1520 — Maximum Number of Non-Overlapping Substrings (Hard).
 * https://leetcode.com/problems/maximum-number-of-non-overlapping-substrings/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры ["e","f","ccc"], ["bb","cc","d"], ["abab"] + 8000 случайных тестов против brute-force.
 *
 * ЧТО: строка s; максимум непересекающихся подстрок, каждая содержит все
 * вхождения своих символов; tie — минимум суммарной длины.
 *
 * ПОЧЕМУ: замыкание first/last для каждого символа; ламинарное семейство;
 * жадный выбор по r asc, l desc (короче раньше) при l > lastEnd; O(26*n).
 *
 * МИНИ-ПРИМЕР: "adefaddaccc" → e[2,2], f[3,3], a/d[0,7], c[8,10] →
 * ["e","f","ccc"].
 * Сложность: O(26*n) время, O(n) память (до 26 интервалов).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MaxNonOverlappingSubstrings {

    /**
     * Замкнутые интервалы символов + жадный выбор непересекающихся.
     */
    public List<String> maxNumOfSubstrings(String s) {
        int n = s.length();
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, n);
        Arrays.fill(last, -1);
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            if (first[c] == n) first[c] = i;
            last[c] = i;
        }
        List<int[]> intervals = new ArrayList<>();
        for (int c = 0; c < 26; c++) {
            if (first[c] == n) continue;
            int l = first[c], r = last[c];
            boolean changed = true;
            while (changed) {
                changed = false;
                for (int i = l; i <= r; i++) {
                    int ch = s.charAt(i) - 'a';
                    if (first[ch] < l) { l = first[ch]; changed = true; }
                    if (last[ch] > r) { r = last[ch]; changed = true; }
                }
            }
            boolean seen = false;
            for (int[] iv : intervals) {
                if (iv[0] == l && iv[1] == r) { seen = true; break; }
            }
            if (!seen) intervals.add(new int[]{l, r});
        }
        intervals.sort((x, y) -> x[1] != y[1] ? x[1] - y[1] : y[0] - x[0]);
        List<String> res = new ArrayList<>();
        int lastEnd = -1;
        for (int[] iv : intervals) {
            if (iv[0] > lastEnd) {
                res.add(s.substring(iv[0], iv[1] + 1));
                lastEnd = iv[1];
            }
        }
        return res;
    }
}
