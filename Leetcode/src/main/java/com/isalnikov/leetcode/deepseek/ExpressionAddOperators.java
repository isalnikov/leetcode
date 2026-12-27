/**
 * LeetCode 282 — Expression Add Operators (Hard).
 * https://leetcode.com/problems/expression-add-operators/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class ExpressionAddOperators {

    /**
     * Задача: расставить +,-,* между цифрами, чтобы выражение == target.
     *
     * Инсайт (бэктрекинг + last-term): при * заменяем последний член (total-last+last*cur);
     * leading zeros запрещены; long от переполнения.
     *
     * Время O(n·4^n), память O(n).
     */
    public List<String> addOperators(String num, int target) {
        List<String> res = new ArrayList<>();
        if (num == null || num.isEmpty()) return res;
        dfs(num, target, 0, "", 0L, 0L, res);
        return res;
    }

    private void dfs(String num, int target, int pos, String path, long total, long last, List<String> res) {
        int n = num.length();
        if (pos == n) {
            if (total == target) res.add(path);
            return;
        }
        long cur = 0;
        for (int end = pos; end < n; end++) {
            if (end > pos && num.charAt(pos) == '0') break;
            cur = cur * 10 + (num.charAt(end) - '0');
            String curStr = num.substring(pos, end + 1);
            if (pos == 0) {
                dfs(num, target, end + 1, curStr, cur, cur, res);
            } else {
                dfs(num, target, end + 1, path + "+" + curStr, total + cur, cur, res);
                dfs(num, target, end + 1, path + "-" + curStr, total - cur, -cur, res);
                dfs(num, target, end + 1, path + "*" + curStr, total - last + last * cur, last * cur, res);
            }
        }
    }
}
