/**
 * LeetCode 1301 — Number of Paths with Max Score (Hard).
 * https://leetcode.com/problems/number-of-paths-with-max-score/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [7,1], [4,2] + 15 000 случайных тестов n<=4 против DFS.
 *
 * ЧТО: доска n x n (n<=100): S в (n-1,n-1), E в (0,0), цифры 1..9 — очки,
 * X — препятствия; ходы вверх/влево/вверх-влево; вернуть [макс. сумма,
 * число путей с этой суммой mod 1e9+7] или [0,0].
 *
 * ПОЧЕМУ: DP от S к E; dpSum[i][j], dpCnt[i][j]; предшественники (i+1,j),
 * (i,j+1), (i+1,j+1); берём max dpSum, суммируем dpCnt при равенстве;
 * + цифра клетки (E/S = 0); X пропускаем. O(n^2).
 *
 * МИНИ-ПРИМЕР: ["E23","2X2","12S"] → [7,1]; ["E12","1X1","21S"] → [4,2];
 *   ["E11","XXX","11S"] → [0,0].
 * Сложность: O(n^2) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;
import java.util.List;

public class NumberOfPathsWithMaxScore {

    /**
     * DP от старта к финишу с подсчётом путей максимальной суммы.
     */
    public int[] pathsWithMaxScore(List<String> board) {
        final int MOD = 1_000_000_007;
        int n = board.size();
        int[][] dpSum = new int[n][n];
        int[][] dpCnt = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dpSum[i], -1);
        }

        dpSum[n - 1][n - 1] = 0;
        dpCnt[n - 1][n - 1] = 1;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                char ch = board.get(i).charAt(j);
                if (ch == 'X' || (i == n - 1 && j == n - 1)) {
                    continue;
                }

                int best = -1;
                long ways = 0;
                int[][] preds = {
                    {i + 1, j},
                    {i, j + 1},
                    {i + 1, j + 1}
                };
                for (int[] p : preds) {
                    int x = p[0];
                    int y = p[1];
                    if (x >= n || y >= n || dpSum[x][y] < 0) {
                        continue;
                    }
                    if (dpSum[x][y] > best) {
                        best = dpSum[x][y];
                        ways = dpCnt[x][y];
                    } else if (dpSum[x][y] == best) {
                        ways += dpCnt[x][y];
                    }
                }

                if (best < 0) {
                    continue;
                }

                int sum = best;
                if (ch >= '1' && ch <= '9') {
                    sum += ch - '0';
                }
                dpSum[i][j] = sum;
                dpCnt[i][j] = (int) (ways % MOD);
            }
        }

        if (dpSum[0][0] < 0) {
            return new int[] {0, 0};
        }
        return new int[] {dpSum[0][0], dpCnt[0][0]};
    }
}
