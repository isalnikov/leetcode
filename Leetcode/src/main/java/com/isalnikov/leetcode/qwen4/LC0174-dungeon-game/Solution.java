/*
 * Alternative solution by qwen4-multilingual (LeetCode 174. dungeon-game).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d768ca21cffe7383wmmG6D7HZT (LC174 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // LeetCode 174 — «Подземелье» (Dungeon Game), Hard.
    // Рыцарь входит в левый верхний угол, принцесса в правый нижний.
    // Движения только вправо/вниз. HP должно быть >= 1 на КАЖДОМ шаге.
    //
    // Идея: классический DP СПРАВА-НАЛЕВО (снизу вверх).
    // dp[i][j] = минимальный HP, с которым нужно ВОЙТИ в клетку (i, j),
    // чтобы дойти до принцессы, нигде не опустившись ниже 1 HP.
    //
    // Ключевой момент: считаем от клетки принцессы назад.
    // Base: в последнюю клетку нужно войти с HP = max(1, 1 - dungeon[last]).
    // Для остальных: из клетки можно шагнуть вправо или вниз, значит на
    // ВХОДЕ в (i,j) достаточно минимума требований двух продолжений:
    //   need = min(dp[i+1][j], dp[i][j+1])
    //   dp[i][j] = max(1, need - dungeon[i][j])   // клетка «съела/дала» HP
    //
    // Сложность: время O(m*n), память O(m*n) (стандартная 2D-таблица).
    public int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length;
        int n = dungeon[0].length;
        // long — чтобы значения [-2^31, 2^31] не переполнили промежуточные суммы
        long[][] dp = new long[m + 1][n + 1];
        final long INF = Long.MAX_VALUE / 4;

        // фиктивная рамка: пути вне подземелья невозможны
        for (int j = 0; j <= n; j++) dp[m][j] = INF;
        for (int i = 0; i <= m; i++) dp[i][n] = INF;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                long need = Math.min(dp[i + 1][j], dp[i][j + 1]);
                dp[i][j] = Math.max(1, need - dungeon[i][j]);
            }
        }
        return (int) Math.min(dp[0][0], (long) Integer.MAX_VALUE);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический обратный DP от правого нижнего угла: `dp[i][j]` — минимальный HP на входе в клетку; переход через `min` двух продолжений, база `max(1, 1 - dungeon[last])`.
 * - Сложность: время O(m·n), память O(m·n); без магии — стандартная таблица с фиктивной рамкой «бесконечности».
 * - `long` внутри — защита от переполнения при значениях до ±2^31; результат клампится в `int`.
 * - Known technique (bottom-up DP, как в «треугольнике»/путях с минимумом); не подглядывал, всё выведено из условия.
 */
