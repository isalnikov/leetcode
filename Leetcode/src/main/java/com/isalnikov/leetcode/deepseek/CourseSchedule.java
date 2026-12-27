/**
 * LeetCode 207 — Course Schedule (Medium).
 * https://leetcode.com/problems/course-schedule/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class CourseSchedule {

    /**
     * Задача: можно ли закончить все курсы = ацикличность ориентированного графа.
     *
     * Инсайт (топологическая сортировка Кана, BFS): очередь вершин с in-degree 0;
     * если обработали все V — цикла нет.
     *
     * Время O(V+E), память O(V+E).
     */
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        int[] inDegree = new int[numCourses];
        for (int[] p : prerequisites) { adj.get(p[1]).add(p[0]); inDegree[p[0]]++; }
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) if (inDegree[i] == 0) queue.offer(i);
        int processed = 0;
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            processed++;
            for (int next : adj.get(cur)) if (--inDegree[next] == 0) queue.offer(next);
        }
        return processed == numCourses;
    }
}
