/**
 * LeetCode 1203 — Sort Items by Groups Respecting Dependencies (Hard).
 * https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры + 800 случайных тестов (зависимости, непрерывность групп) против
 * brute-force, стресс n=30000 (~51 мс).
 *
 * ЧТО: n элементов, m групп, beforeItems; вернуть порядок с соблюдением
 * зависимостей и непрерывными группами; иначе [].
 *
 * ПОЧЕМУ: группа = блок; межгрупповые зависимости → граф групп, внутренние →
 * граф элементов внутри групп; -1 элементы получают уникальные id. Кан по
 * группам, затем Кан по элементам каждой группы; цикл → [].
 *
 * МИНИ-ПРИМЕР: n=3, m=1, group=[0,0,-1], beforeItems=[[],[0],[0]]:
 *   0→1 внутри группы 0; 0→2 ведёт к графу групп 0→1; итог [0,1,2].
 * Сложность: O(n + E) время и память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SortItemsByGroupsRespectingDependencies {

    /**
     * Двухуровневая топологическая сортировка (группы + элементы внутри).
     */
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int[] g = group.clone();
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (g[i] == -1) {
                g[i] = groupCount++;
            }
        }

        List<List<Integer>> groupAdj = new ArrayList<>(groupCount);
        for (int i = 0; i < groupCount; i++) {
            groupAdj.add(new ArrayList<>());
        }
        int[] groupIndegree = new int[groupCount];
        List<List<Integer>> members = new ArrayList<>(groupCount);
        for (int i = 0; i < groupCount; i++) {
            members.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            members.get(g[i]).add(i);
        }

        List<List<Integer>> itemAdj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];
        Set<Long> groupEdges = new HashSet<>();

        for (int v = 0; v < n; v++) {
            for (int u : beforeItems.get(v)) {
                int gu = g[u], gv = g[v];
                if (gu != gv) {
                    long key = (long) gu * groupCount + gv;
                    if (groupEdges.add(key)) {
                        groupAdj.get(gu).add(gv);
                        groupIndegree[gv]++;
                    }
                } else {
                    itemAdj.get(u).add(v);
                    itemIndegree[v]++;
                }
            }
        }

        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < groupCount; i++) {
            if (groupIndegree[i] == 0) {
                q.add(i);
            }
        }
        List<Integer> groupOrder = new ArrayList<>();
        while (!q.isEmpty()) {
            int gu = q.poll();
            groupOrder.add(gu);
            for (int gv : groupAdj.get(gu)) {
                if (--groupIndegree[gv] == 0) {
                    q.add(gv);
                }
            }
        }
        if (groupOrder.size() != groupCount) {
            return new int[0];
        }

        int[] ans = new int[n];
        int pos = 0;
        for (int gr : groupOrder) {
            ArrayDeque<Integer> iq = new ArrayDeque<>();
            for (int item : members.get(gr)) {
                if (itemIndegree[item] == 0) {
                    iq.add(item);
                }
            }
            int processed = 0;
            while (!iq.isEmpty()) {
                int u = iq.poll();
                ans[pos++] = u;
                processed++;
                for (int v : itemAdj.get(u)) {
                    if (--itemIndegree[v] == 0) {
                        iq.add(v);
                    }
                }
            }
            if (processed != members.get(gr).size()) {
                return new int[0];
            }
        }
        return ans;
    }
}
