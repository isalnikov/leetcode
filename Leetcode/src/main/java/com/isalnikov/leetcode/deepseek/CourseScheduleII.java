/**
 * LeetCode 210 — Course Schedule II (Medium).
 * https://leetcode.com/problems/course-schedule-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class CourseScheduleII {

    /**
     * Задача: топологический порядок курсов (или [] при цикле).
     *
     * Инсайт (алгоритм Кана, BFS): очередь вершин с indegree 0; если обработали
     * все V — возвращаем порядок, иначе цикл.
     *
     * Время O(V+E), память O(V+E).
     */
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        int[] indegree = new int[numCourses];
        for (int[] p : prerequisites) { graph.get(p[1]).add(p[0]); indegree[p[0]]++; }
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) if (indegree[i] == 0) queue.add(i);
        int[] order = new int[numCourses];
        int idx = 0;
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            order[idx++] = cur;
            for (int next : graph.get(cur)) if (--indegree[next] == 0) queue.add(next);
        }
        return idx == numCourses ? order : new int[0];
    }
}
