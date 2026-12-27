/*
 * Alternative solution by qwen4-multilingual (LeetCode 120. triangle).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d785ccf36ffeC97UlFM91TWOok (LC120 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача: «Triangle» (LeetCode 120).
// Дан треугольник чисел, нужно найти минимальную сумму пути сверху вниз:
// на каждом шаге можно спуститься на индекс i или i+1 в строке ниже.
//
// Идея (снизу вверх, вместо рекурсии + мемоизации):
// пусть dp[j] — минимальная сумма пути из ячейки (i, j) до последнего ряда.
// Тогда из (i, j) можно перейти в (i+1, j) или (i+1, j+1), поэтому
// dp[j] = value(i, j) + min(dp[j], dp[j+1]).
// Идём снизу вверх, и в конце dp[0] — ответ.
//
// Используем один массив размером с последний ряд: перед обработкой ряда i
// в нём лежит dp-массив ряда i+1, и мы перезаписываем его по месту.
//
// Сложность: время O(n^2) (n — число строк, всего ~n²/2 ячеек),
// память O(n) — только массив последнего ряда.
class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        // dp[j] = минимальная сумма пути из текущей ячейки до низа
        int[] dp = new int[n];
        // последний ряд — начальные значения dp
        for (int j = 0; j < n; j++) {
            dp[j] = triangle.get(n - 1).get(j);
        }
        // идём снизу вверх: для ряда i обновляем только первые i+1 ячеек
        for (int i = n - 2; i >= 0; i--) {
            List<Integer> row = triangle.get(i);
            for (int j = 0; j <= i; j++) {
                dp[j] = Math.min(dp[j], dp[j + 1]) + row.get(j);
            }
        }
        return dp[0];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический DP «снизу вверх» по треугольнику: `dp[j] = min(dp[j], dp[j+1]) + value`.
 * - Один массив размером с последний ряд, перезаписывается на месте — память O(n).
 * - Время O(n²), так как нужно обработать все ~n²/2 ячеек — это оптимум для задачи.
 * - técnica известная (стандартная оптимизация рекурсии с мемоизацией), без подглядываний; проверка: [[2],[3,4],[6,5,7],[4,1,8,3]] → 11, [[-10]] → -10.
 */
