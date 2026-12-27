/**
 * LeetCode 1263 — Minimum Moves to Move a Box to Their Target Location (Hard).
 * https://leetcode.com/problems/minimum-moves-to-move-a-box-to-their-target-location/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, -1 + 2000 случайных малых сеток против независимого BFS.
 *
 * ЧТО: сетка m,n<=20 с '#','.','S','B','T'; игрок ходит бесплатно, толчок
 * коробки стоит 1; минимум толчков до T или -1.
 *
 * ПОЧЕМУ: 0-1 BFS по состояниям (коробка, игрок): ходьба — вес 0 (addFirst),
 * толчок — вес 1 (addLast); state = box*N+player, N=m*n<=400 → <=160k состояний;
 * первое достижение box==target даёт минимум.
 *
 * МИНИ-ПРИМЕР: официальный 1: толчок влево, влево, обход, толчок вверх → 3.
 * Сложность: O(N^2) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MinimumMovesToMoveABoxToTheirTargetLocation {

    /**
     * 0-1 BFS: прогулка игрока бесплатна, толчок — 1.
     */
    public int minPushBox(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int total = m * n;
        int box = -1, player = -1, target = -1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char c = grid[i][j];
                int id = i * n + j;
                if (c == 'B') box = id;
                else if (c == 'S') player = id;
                else if (c == 'T') target = id;
            }
        }
        if (box == target) return 0;

        int states = total * total;
        int[] dist = new int[states];
        Arrays.fill(dist, Integer.MAX_VALUE / 4);
        boolean[] done = new boolean[states];
        Deque<Integer> deque = new ArrayDeque<>();

        int start = box * total + player;
        dist[start] = 0;
        deque.addFirst(start);

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!deque.isEmpty()) {
            int cur = deque.pollFirst();
            if (done[cur]) continue;
            done[cur] = true;

            int d = dist[cur];
            int b = cur / total;
            int p = cur % total;
            if (b == target) return d;

            int bx = b / n, by = b % n;
            int px = p / n, py = p % n;

            for (int dir = 0; dir < 4; dir++) {
                int nr = px + dr[dir];
                int nc = py + dc[dir];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                if (grid[nr][nc] == '#') continue;
                int np = nr * n + nc;

                if (np == b) {
                    int nbr = bx + dr[dir];
                    int nbc = by + dc[dir];
                    if (nbr < 0 || nbr >= m || nbc < 0 || nbc >= n) continue;
                    if (grid[nbr][nbc] == '#') continue;
                    int nb = nbr * n + nbc;
                    int next = nb * total + b;
                    if (d + 1 < dist[next]) {
                        dist[next] = d + 1;
                        deque.addLast(next);
                    }
                } else {
                    int next = b * total + np;
                    if (d < dist[next]) {
                        dist[next] = d;
                        deque.addFirst(next);
                    }
                }
            }
        }
        return -1;
    }
}
