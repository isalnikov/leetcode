/**
 * LeetCode 68 — Text Justification (Hard).
 * https://leetcode.com/problems/text-justification/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class TextJustification {

    /**
     * Задача: выровнять текст по ширине maxWidth (полное выравнивание).
     *
     * Инсайт (жадность): набираем максимум слов в строку; лишние пробелы
     * spaces = maxWidth - chars делим по (cnt-1) промежуткам, остаток (extra)
     * добавляем левым слотам. Последняя строка и строка из одного слова — влево.
     *
     * Время O(n*L), дополнительная память O(1).
     */
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> res = new ArrayList<>();
        int n = words.length, i = 0;
        while (i < n) {
            int len = words[i].length(), j = i + 1;
            while (j < n && len + 1 + words[j].length() <= maxWidth) {
                len += 1 + words[j].length();
                j++;
            }
            int cnt = j - i, chars = 0;
            for (int k = i; k < j; k++) chars += words[k].length();
            int spaces = maxWidth - chars;
            StringBuilder sb = new StringBuilder();
            if (j == n || cnt == 1) {
                for (int k = i; k < j; k++) { if (k > i) sb.append(' '); sb.append(words[k]); }
                while (sb.length() < maxWidth) sb.append(' ');
            } else {
                int gaps = cnt - 1, base = spaces / gaps, extra = spaces % gaps;
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) {
                        int g = base + (k - i < extra ? 1 : 0);
                        for (int t = 0; t < g; t++) sb.append(' ');
                    }
                }
            }
            res.add(sb.toString());
            i = j;
        }
        return res;
    }
}
