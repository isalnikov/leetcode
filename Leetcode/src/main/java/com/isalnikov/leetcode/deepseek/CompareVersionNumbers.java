/**
 * LeetCode 165 — Compare Version Numbers (Medium).
 * https://leetcode.com/problems/compare-version-numbers/
 * Accepted (Java). Арбитр: local-deepseek (двуказательный разбор, O(1) памяти).
 */
package com.isalnikov.leetcode.deepseek;

public class CompareVersionNumbers {

    /**
     * Задача: сравнить две версии (сегменты — числа через точку); 1 / -1 / 0.
     *
     * Инсайт: два указателя по строкам, сегмент собирается как число; недостающий
     * сегмент = 0 (дополнение), ведущие нули игнорируются.
     *
     * Время O(n), память O(1).
     */
    public int compareVersion(String version1, String version2) {
        int i = 0, j = 0, n1 = version1.length(), n2 = version2.length();
        while (i < n1 || j < n2) {
            int v1 = 0;
            while (i < n1 && version1.charAt(i) != '.') { v1 = v1 * 10 + (version1.charAt(i) - '0'); i++; }
            int v2 = 0;
            while (j < n2 && version2.charAt(j) != '.') { v2 = v2 * 10 + (version2.charAt(j) - '0'); j++; }
            if (v1 != v2) return v1 < v2 ? -1 : 1;
            i++; j++;
        }
        return 0;
    }
}
