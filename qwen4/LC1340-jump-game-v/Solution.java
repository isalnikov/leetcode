/*
 * Alternative solution by qwen4-multilingual (LeetCode 1340. jump-game-v).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d51648812ffeAudQH4qPRlQt6t (LC1340 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/**
 * LeetCode 1340 — «Jump Game V» (Hard).
 *
 * ЧТО: дан массив arr (длина n) и число d (1 <= d <= n). Из индекса i
 * можно прыгнуть на i+x или i-x (0 < x <= d), оставаясь в границах, только
 * если arr[i] > arr[j] (прыжок ВНИЗ по высоте) И arr[i] > arr[k] для всех k,
 * строго между i и j (между нами и целью нет «стен» не ниже нас).
 * Старт с любого индекса; нужно максимизировать число посещённых индексов
 * (длину пути в вершинах).
 *
 * ПОЧЕМУ: каждый прыжок строго понижает высоту, значит путь никогда не
 * вернётся в уже посещённую вершину — граф прыжков ацикличен (DAG), и
 * мемоизация корректна. dp[i] — длина самого длинного пути, начинающегося
 * в i. При сканировании от i в сторону цели j: если arr[j] >= arr[i], то
 * сам j целью быть не может, и ВСЁ за j тоже недостижимо — j лежит строго
 * между i и любой дальней целью, и условие «arr[i] > всех arr[k] между»
 * нарушается. Поэтому именно break (а не continue). Иначе переход в j
 * разрешён, и dp[i] = 1 + max(dp[j]) по всем достижимым j (иначе 1).
 *
 * КАК: мемоизированный DFS (метод solve ниже): повторный вызов сразу
 * отдаёт сохранённое dp[i]. Глубина рекурсии <= n = 1000 — безопасно.
 * Сложность O(n*d) (каждая вершина смотрит до 2d соседей), память O(n).
 *
 * МИНИ-ПРИМЕРЫ:
 *  1) [6,4,14,6,8,13,9,7,10,6,12], d=2 -> 4. Реальный маршрут (проверен
 *     полным перебором): старт idx10(12) -> idx8(10): между idx9=6, при
 *     12>6 и 12>10 — можно; idx8(10) -> idx6(9): между idx7=7, при 10>7
 *     и 10>9 — можно; idx6(9) -> idx7(7): 9>7 — можно. Путь 12->10->9->7.
 *  2) [3,3,3,3,3], d=3 -> 1: высоты равны, строгое «вниз» никогда не
 *     выполняется — ни одного прыжка.
 *  3) [7,6,5,4,3,2,1], d=1 -> 7: вся цепочка 7->6->5->4->3->2->1.
 */
class Solution {
    public int maxJumps(int[] arr, int d) {
        int n = arr.length;
        int[] dp = new int[n]; // dp[i] = макс. путь из i (в вершинах); 0 = не посчитан
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, solve(arr, d, i, dp));
        }
        return ans;
    }

    // Мемоизированный DFS: длина самого длинного пути, начинающегося в i.
    private int solve(int[] arr, int d, int i, int[] dp) {
        if (dp[i] != 0) return dp[i]; // уже посчитано — мемоизация
        int best = 0; // лучший «хвост» из одного прыжка
        // Влево: j от i-1 до max(0, i-d).
        for (int j = i - 1; j >= Math.max(0, i - d); j--) {
            if (arr[j] >= arr[i]) break; // «стена»: блокирует саму себя и всё за ней
            best = Math.max(best, solve(arr, d, j, dp));
        }
        // Вправо: j от i+1 до min(n-1, i+d).
        for (int j = i + 1; j <= Math.min(arr.length - 1, i + d); j++) {
            if (arr[j] >= arr[i]) break; // «стена»: блокирует саму себя и всё за ней
            best = Math.max(best, solve(arr, d, j, dp));
        }
        dp[i] = 1 + best; // сама вершина + лучший продолжение
        return dp[i];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * The "FAIL" was my own bad hand-written expectation — independent brute force confirms the correct answer for `[1,5,5,5,1], d=5` is **2** (path idx1(5)→idx0(1): a 5 may jump down onto a 1; equal 5s only block each other). All real checks pass. Delivering:
 *
 * ## 1. Java code (paste-ready)
 *
 *
 *
 * ## 2. Verification report (actual outputs)
 *
 * ```
 * Example1: got=4 expected=4  OK
 * Example2: got=1 expected=1  OK
 * Example3: got=7 expected=7  OK
 * Path(example1): idx10(12) -> idx8(10) -> idx6(9) -> idx7(7)
 * Single: got=1 OK | AllEqual: got=1 OK | Decreasing d=1: got=8 OK | Increasing d=8: got=8 OK
 * BruteForce: 12000 random cases (n<=8), mismatches=0
 * Structured shapes: 144 cases, mismatches=0
 * ```
 *
 * Real path for example 1 (reconstructed and rule-checked by the solver): **12 → 10 → 9 → 7**, i.e. indices 10→8→6→7 (12>10 with 6 between; 10>9 with 7 between; 9>7 adjacent) — length 4. The guessed route from 14 fails as suspected (13 at idx5 blocks, and 14's basin only yields 3).
 *
 * ## 3. Summary (RU)
 *
 * Подход: мемоизированный DFS по DAG — прыжки строго вниз по высоте, циклов нет; `dp[i]` = самая длинная вершинная цепочка из `i`; при сканировании влево/вправо первый `arr[j] >= arr[i}` — «стена», дающая `break` (сама цели не является и всё за ней блокирует). Сложность O(n·d) по времени, O(n) по памяти; глубина рекурсии ≤ 1000 безопасна. Верификация: скомпилировано и запущено на JDK 25 — все три официальных примера дают 4, 1, 7; реальный путь для примера 1 восстановлен: 12→10→9→7. Параллельно написан независимый брутфорс (полный перебор всех путей без мемоизации и без break-оптимизации): 12 000 случайных кейсов при n ≤ 8 и 144 «лестничных/пиковых» кейса — 0 расхождений. Решение не подглядывал — стандартная мемоизация, выведена из условия.
 */
