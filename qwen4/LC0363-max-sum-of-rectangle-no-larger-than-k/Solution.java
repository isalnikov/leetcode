/*
 * Alternative solution by qwen4-multilingual (LeetCode 363. max-sum-of-rectangle-no-larger-than-k).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56d30748ffeNcruRRFUuEJPv0 (LC363 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/**
 * 363. Max Sum of Rectangle No Larger Than K (Hard)
 *
 * Дана матрица m x n и целое k. Нужно найти максимальную сумму
 * НЕПУСТОГО прямоугольника, не превышающую k, и вернуть её.
 *
 * Идея: префиксные суммы по строкам + TreeSet.
 * 1) Фиксируем пару строк (top, bottom). Для каждой пары ведём
 *    массив colSum[c] — сумма столбца c между top и bottom
 *    (при росте bottom просто прибавляем matrix[bottom][c]).
 * 2) Для любого прямоугольника, «прижатого» к этим строкам,
 *    его сумма = p[j] - p[i], где p — префиксные суммы colSum,
 *    i < j. Ищем максимум (p - q) <= k, где q — ранняя префикс.
 * 3) TreeSet<Integer> хранит уже просмотренные префиксы.
 *    KEY INSIGHT: set.ceiling(p - k) — наименьший q >= p - k,
 *    значит p - q <= k, и при этом вычитаемое максимально
 *    (минимальное q даёт максимальную p - q).
 * 4) Чтобы не гонять лишние итерации, итерируемся по меньшей
 *    из сторон (транспонируем матрицу, если m > n).
 *
 * Сложность: O(min(m,n) * max(m,n) * min(m,n) * log(max(m,n)))
 *   по времени, O(n) по памяти.
 */
class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int m = matrix.length, n = matrix[0].length;

        // Итерируемся по меньшейdim: транспонируем, если m > n
        boolean transposed = false;
        if (m > n) {
            int[][] t = new int[n][m];
            for (int i = 0; i < m; i++)
                for (int j = 0; j < n; j++)
                    t[j][i] = matrix[i][j];
            matrix = t;
            int tmp = m; m = n; n = tmp;
            transposed = true;
        }
        // Теперь m <= n, внешние циклы по строкам (их меньше)

        int best = Integer.MIN_VALUE;

        for (int top = 0; top < m; top++) {
            int[] colSum = new int[n];
            for (int bottom = top; bottom < m; bottom++) {
                // Прибавляем новую строку к накопленным столбцам
                for (int c = 0; c < n; c++) colSum[c] += matrix[bottom][c];

                // Префиксные суммы + TreeSet: ищем max (p - q) <= k
                TreeSet<Integer> set = new TreeSet<>();
                set.add(0);
                int cur = 0;
                for (int c = 0; c < n; c++) {
                    cur += colSum[c];
                    Integer q = set.ceiling(cur - k); // наименьший q >= cur - k
                    if (q != null) best = Math.max(best, cur - q);
                    set.add(cur);
                    if (best == k) return k; // досрочный выход
                }
            }
        }
        return best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классическое известное решение задачи 363: префиксные суммы по столбцам для всех пар строк + TreeSet с `ceiling(p - k)` — «слайдвинг-окно» по префиксам вместо наивного перебора всех пар (i, j).
 * - Ключевой трюк: `ceiling(p - k)` — минимальный ранний префикс q, удовлетворяющий q >= p - k, поэтому p - q <= k максимально; это оптимальный кандидат для текущей границы.
 * - Дополнительно матрица транспонируется, чтобы внешние циклы шли по меньшей стороне: O(min·max·min·log) ≈ 10⁶·7 при 100×100 — уверенно проходит.
 * - Досрочный возврат при best == k — микрооптимизация.
 * - Никаких подглядываний: стандартный паттерн из головы, методика та же, что в «максимальная подмассивная сумма ≤ k» (1D-случай решается тем же TreeSet-приёмом).
 */
