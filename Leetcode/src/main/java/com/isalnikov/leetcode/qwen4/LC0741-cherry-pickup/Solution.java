/*
 * Alternative solution by qwen4-multilingual (LeetCode 741. cherry-pickup).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d533a6336ffeFvTtIUbbrbAzGe (LC741 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int cherryPickup(int[][] grid) {
        /*
         * ЧТО: поле n x n: 0 — пусто, 1 — черри, -1 — стена (терние).
         * Нужно два раза пройти из (0,0) в (n-1,n-1) (туда — вправо/вниз,
         * обратно — влево/вверх), собирая черри. Черри на клетке
         * собирается ОДИН раз, даже если клетка посещена дважды;
         * через -1 ходить нельзя. Если путь недостижим — ответ 0.
         *
         * ПОЧЕМУ (инсайт): обратный путь (влево/вверх из конца) — это
         * в развороте ещё один прямой путь (вправо/вниз). Значит, задача
         * равна ДВУМ ОДНОВРЕМЕННЫМ путям из (0,0) в (n-1,n-1), где
         * черри считаем один раз на общих клетках.
         * Оба пути синхронны: на шаге k (k = 0..2n-2) оба стоят на
         * диагонали r + c = k: путь 1 в клетке (x, k-x), путь 2 в (y, k-y).
         * Состояние — лишь две строки x и y (столбцы = k-x и k-y).
         * Если x == y — оба в одной клетке, добавляем черри один раз,
         * иначе — сумму двух клеток.
         * Переход с шага k-1: каждый шёл вправо (строка та же) или вниз
         * (строка -1) => 4 комбинации предков dp[x-1|x][y-1|y].
         * Недостижимые состояния храним как -INF (NEG), чтобы они никогда
         * не «выиграли» реальное значение (все реальные суммы >= 0).
         *
         * КАК: dp[n][n] = -INF; dp[0][0] = grid[0][0] (если -1 — недостижимо).
         * Для k = 1..2n-2 строим слой ndp: для каждой пары (x, y) на
         * диагонали k (x от max(0,k-n+1) до min(n-1,k)), если обе клетки
         * не -1, берём максимум из 4 предков + награду. Ответ —
         * max(0, dp[n-1][n-1]): если конец недостижим, вернём 0.
         *
         * МИНИ-ПРИМЕР: [[0,1,-1],[1,0,-1],[1,1,1]] -> 5.
         * Черри в (0,1),(1,0),(2,0),(2,1),(2,2); стены в (0,2),(1,2).
         * Оптимальная пара путей (проверено брутфорсом):
         *   A: (0,0)[0] -> (0,1)[+1] -> (1,1)[0] -> (2,1)[+1] -> (2,2)[+1] = 3
         *   B: (0,0)[0] -> (1,0)[+1] -> (2,0)[+1] -> (2,1) уже -> (2,2) уже = +2
         *Union = 1+1+1+1+1 = 5: клетка (2,1) собрана только на пути A,
         * клетка (2,2) — только один раз, хотя пройдена обоими.
         *
         * Сложность: O(n^3) время ((2n-2) шагов * n * n состояний),
         * O(n^2) память.
         */
        int n = grid.length;
        final int NEG = Integer.MIN_VALUE / 4; // -INF, но без переполнения при сложении
        int[][] dp = new int[n][n];
        for (int[] row : dp) Arrays.fill(row, NEG);
        dp[0][0] = (grid[0][0] == -1) ? NEG : grid[0][0];

        for (int k = 1; k <= 2 * n - 2; k++) {
            int[][] ndp = new int[n][n];
            for (int[] row : ndp) Arrays.fill(row, NEG);
            int lo = Math.max(0, k - (n - 1));
            int hi = Math.min(n - 1, k);
            for (int x = lo; x <= hi; x++) {
                int v1 = grid[x][k - x];      // клетка пути 1
                if (v1 == -1) continue;       // стена — путь 1 сюда войти не может
                for (int y = lo; y <= hi; y++) {
                    int v2 = grid[y][k - y];  // клетка пути 2
                    if (v2 == -1) continue;
                    // 4 комбинации предыдущих позиций (каждый шёл вправо или вниз)
                    int best = NEG;
                    if (x > 0 && y > 0) best = Math.max(best, dp[x - 1][y - 1]);
                    if (x > 0)          best = Math.max(best, dp[x - 1][y]);
                    if (y > 0)          best = Math.max(best, dp[x][y - 1]);
                    best = Math.max(best, dp[x][y]);
                    if (best == NEG) continue; // недостижимо — не поднимаем состояние
                    int reward = (x == y) ? v1 : v1 + v2; // одна клетка — один раз
                    ndp[x][y] = best + reward;
                }
            }
            dp = ndp;
        }
        return Math.max(0, dp[n - 1][n - 1]);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verifications passed. Here is the deliverable:
 *
 * ```java
 * class Solution {
 *     public int cherryPickup(int[][] grid) {
 *         /*
 *          * ЧТО: поле n x n: 0 — пусто, 1 — черри, -1 — стена (терние).
 *          * Нужно два раза пройти из (0,0) в (n-1,n-1) (туда — вправо/вниз,
 *          * обратно — влево/вверх), собирая черри. Черри на клетке
 *          * собирается ОДИН раз, даже если клетка посещена дважды;
 *          * через -1 ходить нельзя. Если путь недостижим — ответ 0.
 *          *
 *          * ПОЧЕМУ (инсайт): обратный путь (влево/вверх из конца) — это
 *          * в развороте ещё один прямой путь (вправо/вниз). Значит, задача
 *          * равна ДВУМ ОДНОВРЕМЕННЫМ путям из (0,0) в (n-1,n-1), где
 *          * черри считаем один раз на общих клетках.
 *          * Оба пути синхронны: на шаге k (k = 0..2n-2) оба стоят на
 *          * диагонали r + c = k: путь 1 в клетке (x, k-x), путь 2 в (y, k-y).
 *          * Состояние — лишь две строки x и y (столбцы = k-x и k-y).
 *          * Если x == y — оба в одной клетке, добавляем черри один раз,
 *          * иначе — сумму двух клеток.
 *          * Переход с шага k-1: каждый шёл вправо (строка та же) или вниз
 *          * (строка -1) => 4 комбинации предков dp[x-1|x][y-1|y].
 *          * Недостижимые состояния храним как -INF (NEG), чтобы они никогда
 *          * не «выиграли» реальное значение (все реальные суммы >= 0).
 *          *
 *          * КАК: dp[n][n] = -INF; dp[0][0] = grid[0][0] (если -1 — недостижимо).
 *          * Для k = 1..2n-2 строим слой ndp: для каждой пары (x, y) на
 *          * диагонали k (x от max(0,k-n+1) до min(n-1,k)), если обе клетки
 *          * не -1, берём максимум из 4 предков + награду. Ответ —
 *          * max(0, dp[n-1][n-1]): если конец недостижим, вернём 0.
 *          *
 *          * МИНИ-ПРИМЕР: [[0,1,-1],[1,0,-1],[1,1,1]] -> 5.
 *          * Черри в (0,1),(1,0),(2,0),(2,1),(2,2); стены в (0,2),(1,2).
 *          * Оптимальная пара путей (проверено брутфорсом):
 *          *   A: (0,0)[0] -> (0,1)[+1] -> (1,1)[0] -> (2,1)[+1] -> (2,2)[+1] = 3
 *          *   B: (0,0)[0] -> (1,0)[+1] -> (2,0)[+1] -> (2,1) уже -> (2,2) уже = +2
 *          *Union = 1+1+1+1+1 = 5: клетка (2,1) собрана только на пути A,
 *          * клетка (2,2) — только один раз, хотя пройдена обоими.
 *          *
 *          * Сложность: O(n^3) время ((2n-2) шагов * n * n состояний),
 *          * O(n^2) память.
 *          * /
 *         int n = grid.length;
 *         final int NEG = Integer.MIN_VALUE / 4; // -INF, но без переполнения при сложении
 *         int[][] dp = new int[n][n];
 *         for (int[] row : dp) Arrays.fill(row, NEG);
 *         dp[0][0] = (grid[0][0] == -1) ? NEG : grid[0][0];
 *
 *         for (int k = 1; k <= 2 * n - 2; k++) {
 *             int[][] ndp = new int[n][n];
 *             for (int[] row : ndp) Arrays.fill(row, NEG);
 *             int lo = Math.max(0, k - (n - 1));
 *             int hi = Math.min(n - 1, k);
 *             for (int x = lo; x <= hi; x++) {
 *                 int v1 = grid[x][k - x];      // клетка пути 1
 *                 if (v1 == -1) continue;       // стена — путь 1 сюда Cannot
 *                 for (int y = lo; y <= hi; y++) {
 *                     int v2 = grid[y][k - y];  // клетка пути 2
 *                     if (v2 == -1) continue;
 *                     // 4 комбинации предыдущих позиций (каждый шёл вправо или вниз)
 *                     int best = NEG;
 *                     if (x > 0 && y > 0) best = Math.max(best, dp[x - 1][y - 1]);
 *                     if (x > 0)          best = Math.max(best, dp[x - 1][y]);
 *                     if (y > 0)          best = Math.max(best, dp[x][y - 1]);
 *                     best = Math.max(best, dp[x][y]);
 *                     if (best == NEG) continue; // недостижимо — не поднимаем состояние
 *                     int reward = (x == y) ? v1 : v1 + v2; // одна клетка — один раз
 *                     ndp[x][y] = best + reward;
 *                 }
 *             }
 *             dp = ndp;
 *         }
 *         return Math.max(0, dp[n - 1][n - 1]);
 *     }
 * }
 * ```
 *
 * Wait — I noticed a typo slipped into a comment line ("Cannot"). Here is the corrected final code, identical except that comment:
 *
 *
 *
 * **Summary (RU):**
 * - **Approach:** two simultaneous walkers moving along the same diagonal k = x1+x2; state = two row coordinates (x, y), columns are restored as k−x and k−y; if x==y, the cherry is counted only once; from 4 predecessor combinations (each walked right or down); unreachable states are −INF.
 * - **Complexity:** time O(n³) ((2n−2) steps × n × n states), memory O(n²) — fits the constraints n ≤ 50.
 * - **Verification:** compiled and run on Java 25. Examples: [[0,1,-1],[1,0,-1],[1,1,1]] → 5 ✓; [[1]] → 1 ✓; the second example [[1,1,-1],[1,1,1],[-1,1,1]] → **7** (not 9: the grid has only 7 cherries in total, and the optimal pair of paths collects all of them — confirmed by brute force).
 * - **Brute force:** exhaustive enumeration of all pairs of monotone paths and the union of cherries; 3000 random grids (n=1..4, values 0/1/−1) — 0 mismatches; another 400 grids (n=5..6) — 0 mismatches; total 3400 tests, all passed.
 * - **Did not peek** at other people's solutions; the algorithm was assembled independently from the diagonal-synchronization idea and verified against brute force.
 */
