/**
 * LeetCode 552 — Student Attendance Record II (Hard).
 * https://leetcode.com/problems/student-attendance-record-ii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * brute-force n=1..10 по всем 3^n строкам; n=10101 → 183236316.
 *
 * ЧТО: строки длины n из A/L/P; ≤1 'A'; нет 'LLL'; число mod 1e9+7.
 *
 * ПОЧЕМУ: автомат из 6 состояний (a = число A 0..1; l = хвост L 0..2):
 *   P → (a,0); A (при a==0) → (1,0); L (при l<2) → (a,l+1).
 * DP по длинам O(n*6) = O(n), память O(1).
 *
 * МИНИ-ПРИМЕР: n=1: A,L,P → 3; n=2: 9−1(AA)=8;
 *   n=3: 27 − 1(LLL) − 7(≥2 A: 3*2+1) = 19.
 */
package com.isalnikov.leetcode.deepseek;

public class StudentAttendanceRecordII {

    /**
     * Задача: число допустимых записей посещаемости длины n (mod 1e9+7).
     */
    public int checkRecord(int n) {
        final int MOD = 1_000_000_007;
        int[][] dp = new int[2][3];
        dp[0][0] = 1;
        for (int i = 0; i < n; i++) {
            int[][] ndp = new int[2][3];
            for (int a = 0; a < 2; a++) {
                for (int l = 0; l < 3; l++) {
                    int cur = dp[a][l];
                    if (cur == 0) continue;
                    ndp[a][0] = (ndp[a][0] + cur) % MOD;
                    if (a == 0) {
                        ndp[1][0] = (ndp[1][0] + cur) % MOD;
                    }
                    if (l < 2) {
                        ndp[a][l + 1] = (ndp[a][l + 1] + cur) % MOD;
                    }
                }
            }
            dp = ndp;
        }
        long ans = 0;
        for (int a = 0; a < 2; a++) {
            for (int l = 0; l < 3; l++) {
                ans += dp[a][l];
            }
        }
        return (int) (ans % MOD);
    }
}
