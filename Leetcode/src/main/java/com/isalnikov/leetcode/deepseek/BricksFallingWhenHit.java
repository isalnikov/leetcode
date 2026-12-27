/**
 * LeetCode 803 — Bricks Falling When Hit (Hard).
 * https://leetcode.com/problems/bricks-falling-when-hit/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [2], [0,0] + 20 000 случайных малых тестов против BFS.
 *
 * ЧТО: grid m x n (1 — кирпич); hit убирает кирпич, если он есть (дубликаты
 * ничего не делают). Кирпич устойчив, если связан с верхним рядом. После
 * каждого hit вернуть число упавших (сам убранный не считается).
 *
 * ПОЧЕМУ: обратный процесс + DSU с виртуальной ROOF: сначала применить все
 * hits (removed[i] — реально ли удалён кирпич), построить DSU; затем идти с
 * конца, возвращая кирпичи. Стабильные = размер компоненты ROOF (вес ROOF=0).
 * before = size(find(roof)); добавили кирпич, объединили с соседями/ROOF;
 * after = size(find(roof)); ans = max(0, after - before - 1); дубликат → 0.
 *
 * МИНИ-ПРИМЕР: [[1,0,0,0],[1,1,1,0]], [[1,0]]: после удара (0,0) одна
 *   стабильна; возвращаем (1,0): компонента ROOF 4 кирпича; 4-1-1=2 → [2].
 * Сложность: O(mn α(mn) + k α(mn)), память O(mn + k).
 */
package com.isalnikov.leetcode.deepseek;

public class BricksFallingWhenHit {

    /**
     * Обратный проход по ударам + DSU с виртуальной крышей ROOF.
     */
    public int[] hitBricks(int[][] grid, int[][] hits) {
        int m = grid.length;
        int n = grid[0].length;
        int k = hits.length;
        boolean[] removed = new boolean[k];

        for (int i = 0; i < k; i++) {
            int r = hits[i][0];
            int c = hits[i][1];
            if (grid[r][c] == 1) {
                grid[r][c] = 0;
                removed[i] = true;
            }
        }

        int cells = m * n;
        int roof = cells;
        DSU dsu = new DSU(cells + 1);
        dsu.size[roof] = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int id = r * n + c;
                    if (r == 0) dsu.union(id, roof);
                    if (r > 0 && grid[r - 1][c] == 1) dsu.union(id, (r - 1) * n + c);
                    if (c > 0 && grid[r][c - 1] == 1) dsu.union(id, r * n + c - 1);
                }
            }
        }

        int[] ans = new int[k];
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = k - 1; i >= 0; i--) {
            if (!removed[i]) {
                ans[i] = 0;
                continue;
            }
            int r = hits[i][0];
            int c = hits[i][1];
            int before = dsu.size[dsu.find(roof)];

            grid[r][c] = 1;
            int id = r * n + c;
            if (r == 0) dsu.union(id, roof);
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1) {
                    dsu.union(id, nr * n + nc);
                }
            }

            int after = dsu.size[dsu.find(roof)];
            ans[i] = Math.max(0, after - before - 1);
        }

        return ans;
    }

    private static class DSU {
        int[] parent;
        int[] size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            while (parent[x] != x) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        void union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) return;
            if (size[ra] < size[rb]) {
                int tmp = ra;
                ra = rb;
                rb = tmp;
            }
            parent[rb] = ra;
            size[ra] += size[rb];
        }
    }
}
