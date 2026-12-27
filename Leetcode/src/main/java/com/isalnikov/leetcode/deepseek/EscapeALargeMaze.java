/**
 * LeetCode 1036 — Escape a Large Maze (Hard).
 * https://leetcode.com/problems/escape-a-large-maze/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры false/true + 3000 случайных малых сеток против полного BFS.
 *
 * ЧТО: сетка 10^6 x 10^6; blocked <= 200; source, target; 4-связные ходы;
 * достижима ли цель.
 *
 * ПОЧЕМУ: B<=200 ограничивает замкнутую область площадью ~B^2/2 <= 19900;
 * BFS с лимитом 20000: если visited > 20000 → вырвались → true; если цель
 * встречена → true; очередь пуста → false. Проверяем в обе стороны
 * (source→target и target→source). Клетки кодируем long = x*10^6+y.
 *
 * МИНИ-ПРИМЕР: [[0,1],[1,0]], [0,0]→[0,2] → из (0,0) оба соседа blocked →
 *   false. blocked=[], [0,0]→[999999,999999] → BFS набирает >20000 → true.
 * Сложность: O(20000) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

public class EscapeALargeMaze {

    private static final int SIZE = 1_000_000;
    private static final int MAX_VISITED = 20_000;
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public boolean isEscapePossible(int[][] blocked, int[] source, int[] target) {
        Set<Long> blockedSet = new HashSet<>();
        for (int[] b : blocked) {
            blockedSet.add(encode(b[0], b[1]));
        }
        return canReach(source, target, blockedSet) && canReach(target, source, blockedSet);
    }

    private boolean canReach(int[] start, int[] goal, Set<Long> blocked) {
        Set<Long> visited = new HashSet<>();
        Deque<int[]> queue = new ArrayDeque<>();
        long goalKey = encode(goal[0], goal[1]);
        visited.add(encode(start[0], start[1]));
        queue.offer(new int[]{start[0], start[1]});

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            if (encode(cur[0], cur[1]) == goalKey) {
                return true;
            }
            for (int[] d : DIRS) {
                int nx = cur[0] + d[0];
                int ny = cur[1] + d[1];
                if (nx < 0 || nx >= SIZE || ny < 0 || ny >= SIZE) {
                    continue;
                }
                long key = encode(nx, ny);
                if (blocked.contains(key) || !visited.add(key)) {
                    continue;
                }
                if (visited.size() > MAX_VISITED) {
                    return true;
                }
                queue.offer(new int[]{nx, ny});
            }
        }
        return false;
    }

    private static long encode(int x, int y) {
        return (long) x * SIZE + y;
    }
}
