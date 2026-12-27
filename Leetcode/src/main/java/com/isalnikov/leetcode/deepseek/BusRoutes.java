/**
 * LeetCode 815 — Bus Routes (Hard).
 * https://leetcode.com/problems/bus-routes/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2 и -1 + 20 000 сравнений с BFS по явному графу остановок.
 *
 * ЧТО: routes[i] — остановки автобуса i (любая→любая за 1 поездку); из source
 * в target минимум автобусов или -1; source==target → 0.
 *
 * ПОЧЕМУ: BFS по остановкам; stopToBuses: остановка → список автобусов;
 * visitedBus — каждый маршрут обрабатывается один раз (иначе квадрат);
 * уровень BFS = число автобусов; первое достижение target — минимум.
 *
 * МИНИ-ПРИМЕР: [[1,2,7],[3,6,7]], 1→6: ур.1 автобус 0 → {1,2,7};
 *   ур.2 из 7 автобус 1 → {3,6,7} → 6 → 2.
 * Сложность: O(S) время и память, S = сумма длин маршрутов.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class BusRoutes {

    /**
     * BFS по остановкам с картой stopToBuses и visitedBus.
     */
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) return 0;

        Map<Integer, List<Integer>> stopToBuses = new HashMap<>();
        for (int bus = 0; bus < routes.length; bus++) {
            for (int stop : routes[bus]) {
                stopToBuses.computeIfAbsent(stop, k -> new ArrayList<>()).add(bus);
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> visitedStops = new HashSet<>();
        boolean[] visitedBus = new boolean[routes.length];

        queue.offer(source);
        visitedStops.add(source);
        int buses = 0;

        while (!queue.isEmpty()) {
            buses++;
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int stop = queue.poll();
                for (int bus : stopToBuses.getOrDefault(stop, Collections.emptyList())) {
                    if (visitedBus[bus]) continue;
                    visitedBus[bus] = true;

                    for (int nextStop : routes[bus]) {
                        if (nextStop == target) return buses;
                        if (visitedStops.add(nextStop)) {
                            queue.offer(nextStop);
                        }
                    }
                }
            }
        }

        return -1;
    }
}
