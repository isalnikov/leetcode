/**
 * LeetCode 93 — Restore IP Addresses (Medium).
 * https://leetcode.com/problems/restore-ip-addresses/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class RestoreIPAddresses {

    /**
     * Задача: все корректные IPv4, полученные вставкой 3 точек (сегменты 0..255,
     * без ведущих нулей).
     *
     * Инсайт (бэктрекинг по 4 сегментам): сегмент — 1..3 цифры, 0..255, без ведущего
     * нуля; отсечение по остатку длины (k сегментам нужно k..3k цифр) и по >255.
     *
     * Время O(1) по входу (≤ 3^4 ветвей), память O(1) без учёта вывода.
     */
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        int n = s.length();
        if (n < 4 || n > 12) return res;
        backtrack(s, 0, 0, new StringBuilder(), res);
        return res;
    }

    private void backtrack(String s, int idx, int parts, StringBuilder cur, List<String> res) {
        int n = s.length();
        if (parts == 4) {
            if (idx == n) res.add(cur.substring(0, cur.length() - 1));
            return;
        }
        int remaining = n - idx, left = 4 - parts;
        if (remaining < left || remaining > left * 3) return;
        int val = 0;
        for (int len = 1; len <= 3 && idx + len <= n; len++) {
            if (len > 1 && s.charAt(idx) == '0') break;
            val = val * 10 + (s.charAt(idx + len - 1) - '0');
            if (val > 255) break;
            int prevLen = cur.length();
            cur.append(s, idx, idx + len).append('.');
            backtrack(s, idx + len, parts + 1, cur, res);
            cur.setLength(prevLen);
        }
    }
}
