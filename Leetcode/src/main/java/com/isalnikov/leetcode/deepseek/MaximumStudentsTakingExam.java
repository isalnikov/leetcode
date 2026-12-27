/**
 * LeetCode 1349 — Maximum Students Taking Exam (Hard).
 * https://leetcode.com/problems/maximum-students-taking-exam/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, 10 + 10 000 случайных сеток m,n<=4 против перебора.
 *
 * ЧТО: m x n<=8; '#' сломанные, '.' целые; запрещены соседи слева/справа
 * и по диагонали между соседними строками; вертикально можно; максимум студентов.
 *
 * ПОЧЕМУ: битмаск-DP по строкам; горизонтальное условие (mask&(mask<<1))==0;
 * между строками prev и cur: (cur&(prev<<1))==0, (cur&(prev>>1))==0;
 * совпадение столбцов разрешено; dp[prev] → ndp[cur]+bitCount(cur); O(m*4^n).
 *
 * МИНИ-ПРИМЕР: пример 1 → 4; пример 2 (5x5) → 10.
 * Сложность: O(m*4^n) время, O(2^n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class MaximumStudentsTakingExam {

    /**
     * Битмаск-DP по строкам.
     */
    public int maxStudents(char[][] seats) {
        int m = seats.length;
        int n = seats[0].length;
        int total = 1 << n;

        int[] availMask = new int[m];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (seats[r][c] == '.') {
                    availMask[r] |= (1 << c);
                }
            }
        }

        final int NEG = -1_000_000_000;
        int[] dp = new int[total];
        Arrays.fill(dp, NEG);
        dp[0] = 0;

        for (int r = 0; r < m; r++) {
            int[] ndp = new int[total];
            Arrays.fill(ndp, NEG);

            for (int cur = 0; cur < total; cur++) {
                if ((cur & ~availMask[r]) != 0) continue;
                if ((cur & (cur << 1)) != 0) continue;

                int cnt = Integer.bitCount(cur);
                for (int prev = 0; prev < total; prev++) {
                    if (dp[prev] == NEG) continue;
                    if ((cur & (prev << 1)) != 0) continue;
                    if ((cur & (prev >> 1)) != 0) continue;
                    ndp[cur] = Math.max(ndp[cur], dp[prev] + cnt);
                }
            }
            dp = ndp;
        }

        int answer = 0;
        for (int v : dp) {
            answer = Math.max(answer, v);
        }
        return answer;
    }
}
