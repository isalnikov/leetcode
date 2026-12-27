/**
 * LeetCode 332 — Reconstruct Itinerary (Hard).
 * https://leetcode.com/problems/reconstruct-itinerary/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class ReconstructItinerary {

    /**
     * Задача: эйлеров путь из JFK, используя каждый билет; лекс-мин.
     *
     * Инсайт (Hierholzer + min-heap): graph=аэропорт→PriorityQueue вылетов;
     * DFS post-order add + reverse.
     *
     * Время O(E log E), память O(V+E).
     */
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        for (List<String> ticket : tickets) graph.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>()).add(ticket.get(1));
        List<String> result = new ArrayList<>();
        dfs("JFK", graph, result);
        Collections.reverse(result);
        return result;
    }

    private void dfs(String airport, Map<String, PriorityQueue<String>> graph, List<String> result) {
        PriorityQueue<String> pq = graph.get(airport);
        while (pq != null && !pq.isEmpty()) { String next = pq.poll(); dfs(next, graph, result); }
        result.add(airport);
    }
}
