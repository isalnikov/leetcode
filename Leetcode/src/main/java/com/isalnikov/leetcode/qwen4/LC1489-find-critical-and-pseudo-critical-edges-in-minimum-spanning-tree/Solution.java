/*
 * Alternative solution by qwen4-multilingual (LeetCode 1489. find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5122a22effe3aI1DUg40fD0qi (LC1489 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * ЗАДАЧА (Постановка)
 * --------------------
 * Дан связный неориентированный граф с n вершинами (0..n-1, n <= 100) и m рёбрами
 * (m <= 200), у каждого ребра вес: edges[i] = [ai, bi, weight]. Разрешены кратные
 * рёбра (несколько рёбер между одной и той же парой вершин), петель нет (ai != bi).
 * Нужно распределить индексы рёбер:
 *  - КРИТИЧЕСКОЕ ребро: MST-ребро, удаление которого из графа увеличивает вес MST;
 *    эквивалентно: ребро входит в КАЖДОЕ остовное дерево минимального веса.
 *  - ПСЕВДОКРИТИЧЕСКОЕ ребро: входит в НЕКОТОРЫЕ, но не во все MST минимального веса
 *    (можно принудительно включить в MST, и MST всё ещё будет иметь минимальный вес).
 * Вернуть [список критических индексов, список псевдокритических индексов].
 *
 * ПОЧЕМУ (идея подхода)
 * ---------------------
 * Классический Краскал: сортируем рёбра по весу и жадно добавляем, не образуя циклов,
 * через DSU (система непересекающихся множеств). Ключевой инструмент — функция
 * mstWeight(skip, force): строит MST, ПРОПУСКАЯ ребро с исходным индексом skip
 * (и/или ПРИНУДИТЕЛЬНО включая ребро force). Если после обхода использовано < n-1
 * рёбер (граф распался), возвращаем INF.
 *   base = mstWeight(-1, -1) — вес обычного MST.
 *   Ребро e КРИТИЧНО, если mstWeight(skip=e) > base (в т.ч. INF): без него MST
 *   строго тяжелее => оно входит во все MST.
 *   Иначе ребро e ПСЕВДОКРИТИЧНО, если mstWeight(force=e) == base: можно включить
 *   его принудительно и всё равно получить MST минимального веса, но при этом оно
 *   не критично (без него вес не растёт) => входит в некоторые, но не во все MST.
 *
 * КАК (реализация и сложность)
 * ----------------------------
 * Рёбра храним как int[]{u, v, w, origIdx}; сортируем ОДИН РАЗ по весу (m log m)
 * и переиспользуем отсортированный массив в каждом вызове mstWeight (O(m·α(n)) на
 * вызов благодаря DSU с сжатием пути и объединением по рангу). Всего 1 вызов "base"
 * + m вызовов "skip" + до m вызовов "force" => итог O(m^2·α(n) + m log m);
 * при m <= 200 это мгновенно.
 *
 * МИНИ-ПРИМЕРЫ
 * ------------
 * Пример 1: n=5, рёбра (0-1,w1),(1-2,w1),(2-3,w2),(0-3,w2),(0-4,w3),(3-4,w3),(1-4,w6).
 *   base = 1+1+2+3 = 7 (берём 0-1, 1-2, 2-3, 0-4). Удаление ребра 0 (0-1) или 1 (1-2)
 *   увеличивает MST => критические [0,1]. Рёбра 2,3,4,5: без них MST всё ещё весит 7
 *   (есть альтернативы той же цены), и их можно принудительно включить, сохранив вес 7
 *   => псевдокритические [2,3,4,5]. Ребро 6 (1-4, w6) — ни то ни другое.
 *   Ответ: [[0,1],[2,3,4,5]].
 * Пример 2: n=4, цикл из 4 рёбер всех веса 1. base = 3 (любые 3 рёбра цикла).
 *   Удаление ЛЮБОГО ребра: цикл минус ребро = остовное дерево веса 3 = base =>
 *   ни одно ребро не критично. Включение любого ребра принудительно достраивается
 *   до веса 3 => все 4 псевдокритические. Ответ: [[],[0,1,2,3]].
 */
class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        int m = edges.length;
        // e[i] = {u, v, w, исходный индекс ребра} — сортируем один раз по весу
        int[][] e = new int[m][4];
        for (int i = 0; i < m; i++) {
            e[i] = new int[]{edges[i][0], edges[i][1], edges[i][2], i};
        }
        Arrays.sort(e, (a, b) -> a[2] - b[2]);
        // base — вес обычного MST (без пропусков и принуждений)
        long base = mstWeight(n, e, -1, -1);
        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            int orig = e[i][3]; // исходный индекс текущего ребра
            // Если без этого ребра MST весит больше base (или граф распался, INF) — ребро критично
            if (mstWeight(n, e, orig, -1) > base) {
                critical.add(orig);
            } else if (mstWeight(n, e, -1, orig) == base) {
                // Ребро не критично, но его можно принудительно включить, сохранив вес base — псевдокритично
                pseudo.add(orig);
            }
        }
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(critical);
        ans.add(pseudo);
        return ans;
    }

    // MST-вес графа с пропущенным ребром skipIdx и/или принудительно включённым forceIdx.
    // INF (Long.MAX_VALUE/4), если после обхода использовано меньше n-1 рёбер (граф распался).
    private long mstWeight(int n, int[][] sorted, int skipIdx, int forceIdx) {
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        long total = 0;
        int used = 0;
        // Принудительно включаем ребро force (оно всегда допустимо: петель нет, u != v)
        if (forceIdx != -1) {
            for (int[] e : sorted) {
                if (e[3] == forceIdx) {
                    if (union(parent, rank, e[0], e[1])) {
                        total += e[2];
                        used++;
                    }
                    break;
                }
            }
        }
        // СТАНДАРТНЫЙ КРУСКАЛ по отсортированным рёбрам, пропуская skip и force (force уже учтён)
        for (int[] e : sorted) {
            if (e[3] == skipIdx || e[3] == forceIdx) continue;
            if (union(parent, rank, e[0], e[1])) {
                total += e[2];
                used++;
            }
        }
        return used == n - 1 ? total : Long.MAX_VALUE / 4;
    }

    // DSU: объединение компонент с по рангу; возвращает false, если уже в одной компоненте (цикл)
    private boolean union(int[] p, int[] r, int a, int b) {
        int ra = find(p, a), rb = find(p, b);
        if (ra == rb) return false;
        if (r[ra] < r[rb]) p[ra] = rb;
        else if (r[ra] > r[rb]) p[rb] = ra;
        else { p[rb] = ra; r[ra]++; }
        return true;
    }

    // DSU: поиск корня со сжатием пути
    private int find(int[] p, int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verified. Final deliverable:
 *
 * ## 1. Complete Java code (paste into LeetCode)
 *
 *
 *
 * ## 2. Verification (actually executed, javac + java)
 *
 * - **Example 1** (n=5): output critical `[0,1]`, pseudo `[2,3,4,5]` — matches expected `[[0,1],[2,3,4,5]]` ✅
 * - **Example 2** (n=4, cycle of weight-1 edges): critical `[]`, pseudo `[0,1,2,3]` ✅
 * - **Brute-force cross-check**: 6000 random connected graphs, n ∈ [2..5], m ≤ 7, weights ∈ [0..3] (many ties, multi-edges, both directions included). Brute force enumerates **all spanning-tree subsets**, finds the minimum weight and the set of **all** min-weight spanning trees; critical = edge in every MST, pseudo = in some but not all. Result: **6000 tests, 0 failures** (~100 ms).
 * - During testing a subtle bug was caught and fixed: results must be reported by **original edge index** (`e[i][3]`), not by position in the weight-sorted array.
 *
 * ## 3. Summary (RU)
 *
 * Подход: Краскал с DSU + два «эксперимента» для каждого ребра — `mstWeight(skip=e)` (сравнение с base даёт критичность) и `mstWeight(force=e)` (равенство base даёт псевдокритичность). Отсортированный массив рёбер строится один раз, поэтому сложность **O(m²·α(n) + m log m)** при O(n+m) памяти — при m ≤ 200 это микросекунды. INF (`Long.MAX_VALUE/4`) корректно покрывает случай распада графа без ребра. Верификация: оба примера сошлись, плюс 6000 случайных связных графов (n ≤ 5) сверены с полным перебором всех остовных деревьев — 0 расхождений. Подглядывать не приходилось; единственный найденный баг (сортированные позиции вместо исходных индексов) был выявлен и исправлен тестами.
 */
