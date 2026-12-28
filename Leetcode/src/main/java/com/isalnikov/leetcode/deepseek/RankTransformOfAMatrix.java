/**
 * LeetCode 1632 — Rank Transform of a Matrix (Hard).
 * https://leetcode.com/problems/rank-transform-of-a-matrix/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [[1,2],[2,3]], [[1,1],[1,1]], третий пример + 10 000 случайных
 * матриц m,n<=4 против брутфорса; 500x500 ~100 мс.
 *
 * ЧТО: m x n<=500; ранг с 1; в одной строке/столбце меньший элемент получает
 * меньший ранг, равные — равные; минимально возможные ранги.
 *
 * ПОЧЕМУ: обрабатываем клетки по возрастанию значения; равные значения в одной
 * строке/столбце объединяем DSU; ранг компоненты = 1 + max(rowMax[r], colMax[c])
 * по меньшим значениям; rowMax/colMax обновляем после всей группы; O(mn log mn).
 *
 * МИНИ-ПРИМЕР: [[1,2],[3,4]] → [[1,2],[2,3]]; [[7,7],[7,7]] → [[1,1],[1,1]];
 * [[20,-21,14],[-19,4,19],[22,-47,24],[-19,4,19]] →
 * [[4,2,3],[1,3,4],[5,1,6],[1,3,4]].
 * Сложность: O(m*n log(m*n)) время, O(m*n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class RankTransformOfAMatrix {

    private int[] parent;
    private int[] size;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) return;
        if (size[ra] < size[rb]) {
            int tmp = ra;
            ra = rb;
            rb = tmp;
        }
        parent[rb] = ra;
        size[ra] += size[rb];
    }

    public int[][] matrixRankTransform(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int total = m * n;

        long[] cells = new long[total];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int idx = r * n + c;
                cells[idx] = ((long) matrix[r][c] << 32) | idx;
            }
        }
        Arrays.sort(cells);

        parent = new int[total];
        size = new int[total];
        for (int i = 0; i < total; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int[] rowMax = new int[m];
        int[] colMax = new int[n];
        int[] firstRow = new int[m];
        int[] firstCol = new int[n];
        Arrays.fill(firstRow, -1);
        Arrays.fill(firstCol, -1);

        int[] compRank = new int[total];
        int[] answer = new int[total];

        int p = 0;
        while (p < total) {
            int value = (int) (cells[p] >> 32);
            int q = p + 1;
            while (q < total && (int) (cells[q] >> 32) == value) {
                q++;
            }

            for (int k = p; k < q; k++) {
                int idx = (int) cells[k];
                int r = idx / n;
                int c = idx - r * n;
                if (firstRow[r] == -1) {
                    firstRow[r] = idx;
                } else {
                    union(idx, firstRow[r]);
                }
                if (firstCol[c] == -1) {
                    firstCol[c] = idx;
                } else {
                    union(idx, firstCol[c]);
                }
            }

            for (int k = p; k < q; k++) {
                int idx = (int) cells[k];
                int r = idx / n;
                int c = idx - r * n;
                int root = find(idx);
                int candidate = 1 + Math.max(rowMax[r], colMax[c]);
                if (candidate > compRank[root]) {
                    compRank[root] = candidate;
                }
            }

            for (int k = p; k < q; k++) {
                int idx = (int) cells[k];
                int r = idx / n;
                int c = idx - r * n;
                int rank = compRank[find(idx)];
                answer[idx] = rank;
                if (rank > rowMax[r]) rowMax[r] = rank;
                if (rank > colMax[c]) colMax[c] = rank;
                firstRow[r] = -1;
                firstCol[c] = -1;
            }

            p = q;
        }

        int[][] result = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                result[r][c] = answer[r * n + c];
            }
        }
        return result;
    }
}
