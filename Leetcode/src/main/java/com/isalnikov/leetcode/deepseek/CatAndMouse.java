/**
 * LeetCode 913 — Cat and Mouse (Hard).
 * https://leetcode.com/problems/cat-and-mouse/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры (официальные) 0 и 1 + 5500 случайных графов против ретроградного
 * эталона и 30 000 против fixed-point — 0 расхождений.
 *
 * ЧТО: мышь 1 (ходит первой), кот 2, нора 0; кот не может в 0; кот догнал —
 * победа кота (2), мышь в норе — победа мыши (1), повтор (m,c,turn) — ничья (0).
 *
 * ПОЧЕМУ: ретроградный анализ (обратный BFS): состояния (m,c,turn);
 * терминалы: m==0 → 1, m==c!=0 → 2. outdegree[m][c][turn] — число легальных
 * ходов (у кота без ходов в 0). Из разрешённого состояния идём в предков:
 * для turn==0 (ход мыши) предки — (m,pc,1), pc ∈ graph[c], pc!=0;
 * для turn==1 — (pm,c,0), pm ∈ graph[m]. Если победитель совпадает с
 * текущим игроком предка — предок выигрывает; иначе degree--; при 0 — проигрыш.
 * Неразрешённые = ничьи.
 *
 * МИНИ-ПРИМЕР: [[1,3],[0],[3],[0,2]] → мышь 1→0 → 1;
 *   [[2,5],[3],[0,4,5],[1,4,5],[2,3],[0,2,3]] → 0 (ничья).
 * Сложность: O(n^2 * maxDeg) время, O(n^2) память; n<=50.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;

public class CatAndMouse {

    /**
     * Ретроградный BFS по состояниям (mouse, cat, turn).
     */
    public int catMouseGame(int[][] graph) {
        int n = graph.length;
        int[][][] result = new int[n][n][2];
        int[][][] degree = new int[n][n][2];

        for (int m = 0; m < n; m++) {
            for (int c = 0; c < n; c++) {
                degree[m][c][0] = graph[m].length;
                int catMoves = 0;
                for (int next : graph[c]) {
                    if (next != 0) catMoves++;
                }
                degree[m][c][1] = catMoves;
            }
        }

        ArrayDeque<int[]> queue = new ArrayDeque<>();

        for (int c = 0; c < n; c++) {
            for (int turn = 0; turn < 2; turn++) {
                result[0][c][turn] = 1;
                queue.offer(new int[]{0, c, turn});

                if (c != 0) {
                    result[c][c][turn] = 2;
                    queue.offer(new int[]{c, c, turn});
                }
            }
        }

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int m = current[0];
            int c = current[1];
            int turn = current[2];

            if (c == 0) continue;

            int winner = result[m][c][turn];

            if (turn == 0) {
                for (int previousCat : graph[c]) {
                    if (previousCat == 0) continue;
                    if (result[m][previousCat][1] != 0) continue;

                    if (winner == 2) {
                        result[m][previousCat][1] = 2;
                        queue.offer(new int[]{m, previousCat, 1});
                    } else {
                        degree[m][previousCat][1]--;
                        if (degree[m][previousCat][1] == 0) {
                            result[m][previousCat][1] = 1;
                            queue.offer(new int[]{m, previousCat, 1});
                        }
                    }
                }
            } else {
                for (int previousMouse : graph[m]) {
                    if (result[previousMouse][c][0] != 0) continue;

                    if (winner == 1) {
                        result[previousMouse][c][0] = 1;
                        queue.offer(new int[]{previousMouse, c, 0});
                    } else {
                        degree[previousMouse][c][0]--;
                        if (degree[previousMouse][c][0] == 0) {
                            result[previousMouse][c][0] = 2;
                            queue.offer(new int[]{previousMouse, c, 0});
                        }
                    }
                }
            }
        }

        return result[1][2][0];
    }
}
