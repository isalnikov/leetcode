/**
 * LeetCode 749 — Contain Virus (Hard).
 * https://leetcode.com/problems/contain-virus/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * примеры 10 и 4 + малые кейсы ([[1]]→0, [[1,0,1]]→1) — OK.
 *
 * ЧТО: сетка 0/1/2; за день карантиним ОДНУ компоненту 1 с макс. числом
 * различных угрожаемых 0-клеток (стены = рёбра к 0), остальные распространяются.
 *
 * ПОЧЕМУ: жадность предписана условием; BFS компонент; threatened-set
 * (уникальные 0-клетки) для сравнения; walls — рёбра к 0-клеткам.
 *
 * МИНИ-ПРИМЕР: официальный [[0,1,...]] → 10 (день 1: 5 стен, день 2: 5 стен);
 *   [[1,1,1],[1,0,1],[1,1,1]] → 4.
 *
 * Время O((mn)^2) в худшем, память O(mn).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class ContainVirus {

    /**
     * Задача: число стен для сдерживания вируса (жадная симуляция по дням).
     */
    public int containVirus(int[][] isInfected) {
        int m = isInfected.length;
        int n = isInfected[0].length;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        int answer = 0;

        while (true) {
            boolean[][] visited = new boolean[m][n];
            List<List<int[]>> components = new ArrayList<>();
            List<Set<Integer>> threatened = new ArrayList<>();
            List<Integer> wallCounts = new ArrayList<>();

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (isInfected[i][j] != 1 || visited[i][j]) continue;

                    List<int[]> cells = new ArrayList<>();
                    Set<Integer> border = new HashSet<>();
                    int walls = 0;
                    Queue<int[]> q = new ArrayDeque<>();
                    q.offer(new int[]{i, j});
                    visited[i][j] = true;

                    while (!q.isEmpty()) {
                        int[] cur = q.poll();
                        int r = cur[0];
                        int c = cur[1];
                        cells.add(cur);

                        for (int d = 0; d < 4; d++) {
                            int nr = r + dr[d];
                            int nc = c + dc[d];
                            if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                            if (isInfected[nr][nc] == 1) {
                                if (!visited[nr][nc]) {
                                    visited[nr][nc] = true;
                                    q.offer(new int[]{nr, nc});
                                }
                            } else if (isInfected[nr][nc] == 0) {
                                walls++;
                                border.add(nr * n + nc);
                            }
                        }
                    }

                    components.add(cells);
                    threatened.add(border);
                    wallCounts.add(walls);
                }
            }

            if (components.isEmpty()) break;

            int quarantine = 0;
            for (int k = 1; k < components.size(); k++) {
                if (threatened.get(k).size() > threatened.get(quarantine).size()) {
                    quarantine = k;
                }
            }

            answer += wallCounts.get(quarantine);
            for (int[] cell : components.get(quarantine)) {
                isInfected[cell[0]][cell[1]] = 2;
            }

            for (int k = 0; k < components.size(); k++) {
                if (k == quarantine) continue;
                for (int id : threatened.get(k)) {
                    isInfected[id / n][id % n] = 1;
                }
            }
        }

        return answer;
    }
}
