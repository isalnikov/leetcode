/**
 * LeetCode 1345 — Jump Game IV (Hard).
 * https://leetcode.com/problems/jump-game-iv/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3, 0 + 5000 случайных тестов n<=100 против простого BFS,
 * стресс n=50000 (все равные → 1 за 8 мс, все разные → 49999 за 22 мс).
 *
 * ЧТО: arr (n<=5e4); из i прыжки i±1 или любой j с arr[j]==arr[i];
 * минимум шагов 0 → n-1.
 *
 * ПОЧЕМУ: BFS по индексам (все ходы веса 1); соседи i±1 и группа равных
 * значений из map; после обработки группы удаляем её из map (иначе O(n^2));
 * visited; O(n).
 *
 * МИНИ-ПРИМЕР: [100,-23,-23,404,100,23,23,23,3,404] → 3 (0→4→3→9); [7] → 0.
 * Сложность: O(n) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class JumpGameIV {

    /**
     * BFS с группами одинаковых значений и удалением обработанной группы.
     */
    public int minJumps(int[] arr) {
        int n = arr.length;
        if (n == 1) {
            return 0;
        }

        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[n];
        queue.offer(0);
        visited[0] = true;
        int steps = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int k = 0; k < levelSize; k++) {
                int i = queue.poll();
                if (i == n - 1) {
                    return steps;
                }

                if (i - 1 >= 0 && !visited[i - 1]) {
                    visited[i - 1] = true;
                    queue.offer(i - 1);
                }
                if (i + 1 < n && !visited[i + 1]) {
                    visited[i + 1] = true;
                    queue.offer(i + 1);
                }

                List<Integer> sameValue = groups.remove(arr[i]);
                if (sameValue != null) {
                    for (int j : sameValue) {
                        if (!visited[j]) {
                            visited[j] = true;
                            queue.offer(j);
                        }
                    }
                }
            }
            steps++;
        }

        return -1;
    }
}
