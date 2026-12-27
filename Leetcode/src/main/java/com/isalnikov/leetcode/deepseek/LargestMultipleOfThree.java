/**
 * LeetCode 1363 — Largest Multiple of Three (Hard).
 * https://leetcode.com/problems/largest-multiple-of-three/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 981, 8760, "", 0 + 20 000 случайных тестов против перебора подмножеств.
 *
 * ЧТО: из цифр (n<=1e4) собрать наибольшее число, кратное 3, без ведущих
 * нулей; если нельзя — "".
 *
 * ПОЧЕМУ: сумма цифр % 3; при остатке 1 удалить минимальную из (1,4,7) или
 * две минимальные из (2,5,8); при остатке 2 — минимальную из (2,5,8) или две
 * из (1,4,7); сборка по убыванию; ведущие нули → "0"/""; O(n).
 *
 * МИНИ-ПРИМЕР: [8,1,9] → "981"; [8,6,7,1,0] → "8760"; [1] → ""; [0,0,0] → "0".
 * Сложность: O(n) время, O(1) доп. память (кроме строки ответа).
 */
package com.isalnikov.leetcode.deepseek;

public class LargestMultipleOfThree {

    /**
     * Жадный подсчёт цифр с удалением минимальных для фикса остатка по модулю 3.
     */
    public String largestMultipleOfThree(int[] digits) {
        int[] cnt = new int[10];
        int sum = 0;
        for (int d : digits) {
            cnt[d]++;
            sum += d;
        }

        int rem = sum % 3;
        if (rem == 1) {
            if (!removeSmallest(cnt, 1)) {
                if (!removeSmallest(cnt, 2) || !removeSmallest(cnt, 2)) {
                    return "";
                }
            }
        } else if (rem == 2) {
            if (!removeSmallest(cnt, 2)) {
                if (!removeSmallest(cnt, 1) || !removeSmallest(cnt, 1)) {
                    return "";
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int d = 9; d >= 0; d--) {
            for (int i = 0; i < cnt[d]; i++) {
                sb.append((char) ('0' + d));
            }
        }

        if (sb.length() == 0) {
            return "";
        }
        int first = 0;
        while (first < sb.length() && sb.charAt(first) == '0') {
            first++;
        }
        if (first == sb.length()) {
            return "0";
        }
        return sb.substring(first);
    }

    private boolean removeSmallest(int[] cnt, int rem) {
        for (int d = rem; d <= 9; d += 3) {
            if (cnt[d] > 0) {
                cnt[d]--;
                return true;
            }
        }
        return false;
    }
}
