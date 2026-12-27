/**
 * LeetCode 827 — Making A Large Island (Hard).
 * https://leetcode.com/problems/making-a-large-island/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 4 + 80 000 случайных сеток n<=4 против брутфорса.
 *
 * ЧТО: бинарная сетка n x n; можно перекрасить максимум одну 0 в 1; вернуть
 * максимальный размер 4-связного острова после (если нулей нет — n*n).
 *
 * ПОЧЕМУ: BFS нумерует компоненты 1 и запоминает размеры; для каждой 0
 * суммируем размеры УНИКАЛЬНЫХ соседних компонент + 1 (одна компонента может
 * касаться нуля дважды — дедупликация обязательна); max также хранит лучший
 * исходный остров (вариант «ничего не менять»).
 *
 * МИНИ-ПРИМЕР: [[1,0],[0,1]] → у нуля два разных соседа-острова → 1+1+1=3;
 *   [[1,1],[1,1]] → нулей нет → 4.
 * Сложность: O(n^2) время и память.
 */
package com.isalnikov.leetcode.deepseek;

public class MakingALargeIsland {

    /**
     * Нумерация компонент BFS + перебор нулей-мостов.
     */
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        int[][] id = new int[n][n];
        int[] compSize = new int[n * n + 1];
        int[] qr = new int[n * n];
        int[] qc = new int[n * n];
        int nextId = 1;
        int best = 0;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1 && id[r][c] == 0) {
                    int head = 0;
                    int tail = 0;
                    int size = 0;
                    id[r][c] = nextId;
                    qr[tail] = r;
                    qc[tail] = c;
                    tail++;

                    while (head < tail) {
                        int cr = qr[head];
                        int cc = qc[head];
                        head++;
                        size++;

                        for (int d = 0; d < 4; d++) {
                            int nr = cr + dr[d];
                            int nc = cc + dc[d];
                            if (nr >= 0 && nr < n && nc >= 0 && nc < n
                                    && grid[nr][nc] == 1 && id[nr][nc] == 0) {
                                id[nr][nc] = nextId;
                                qr[tail] = nr;
                                qc[tail] = nc;
                                tail++;
                            }
                        }
                    }

                    compSize[nextId] = size;
                    best = Math.max(best, size);
                    nextId++;
                }
            }
        }

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    int sum = 1;
                    int[] seen = new int[4];
                    int seenCount = 0;

                    for (int d = 0; d < 4; d++) {
                        int nr = r + dr[d];
                        int nc = c + dc[d];
                        if (nr < 0 || nr >= n || nc < 0 || nc >= n) {
                            continue;
                        }

                        int cid = id[nr][nc];
                        if (cid == 0) {
                            continue;
                        }

                        boolean duplicate = false;
                        for (int k = 0; k < seenCount; k++) {
                            if (seen[k] == cid) {
                                duplicate = true;
                                break;
                            }
                        }

                        if (!duplicate) {
                            seen[seenCount++] = cid;
                            sum += compSize[cid];
                        }
                    }

                    best = Math.max(best, sum);
                }
            }
        }

        return best;
    }
}
