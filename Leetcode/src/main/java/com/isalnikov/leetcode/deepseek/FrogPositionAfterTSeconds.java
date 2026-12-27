/**
 * LeetCode 1377 — Frog Position After T Seconds (Hard).
 * https://leetcode.com/problems/frog-position-after-t-seconds/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1/6, 1/3, t=20 target=4 → 1/6, target=2 → 0 + 2000 случайных деревьев
 * против brute-force (допуск 1e-9).
 *
 * ЧТО: дерево 1..n; старт 1; равновероятный прыжок в непосещённого соседа;
 * лист — остаётся навсегда; вероятность в target через t секунд.
 *
 * ПОЧЕМУ: дерево без циклов; дети = соседи кроме parent; prob/k каждому
 * ребёнку; стоп при time==t или k==0; DFS; O(n).
 *
 * МИНИ-ПРИМЕР: n=7 edges=[[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]]:
 * t=2 target=4 → 1/3*1/2=1/6; t=1 target=7 → 1/3; t=20 target=4 → 1/6;
 * t=20 target=2 → 0.
 * Сложность: O(n) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class FrogPositionAfterTSeconds {

    private int target;
    private int t;
    private List<List<Integer>> graph;

    /**
     * DFS по дереву с делением вероятности между детьми.
     */
    public double frogPosition(int n, int[][] edges, int t, int target) {
        this.t = t;
        this.target = target;
        graph = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int a = edge[0];
            int b = edge[1];
            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        return dfs(1, 0, 0, 1.0);
    }

    private double dfs(int u, int parent, int time, double prob) {
        int children = graph.get(u).size() - (parent == 0 ? 0 : 1);
        if (time == t || children == 0) {
            return u == target ? prob : 0.0;
        }
        double result = 0.0;
        for (int v : graph.get(u)) {
            if (v != parent) {
                result += dfs(v, u, time + 1, prob / children);
            }
        }
        return result;
    }
}
