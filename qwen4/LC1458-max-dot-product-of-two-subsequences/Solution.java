/*
 * Alternative solution by qwen4-multilingual (LeetCode 1458. max-dot-product-of-two-subsequences).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d513040e5ffegG3V0DTWldgN0E (LC1458 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    /*
     * ЧТО: Даны два целочисленных массива nums1 (длина n) и nums2 (длина m),
     * где 1 <= n,m <= 500 и каждое значение лежит в диапазоне [-1000, 1000]
     * (значения могут быть ОТРИЦАТЕЛЬНЫМИ). Нужно выбрать НЕПУСТЫЕ
     * подпоследовательности обеих массивов одинаковой длины (относительный
     * порядок сохраняется) так, чтобы их скалярное произведение (dot product)
     * было максимальным. Ответ — этот максимум; он МОЖЕТ быть отрицательным,
     * если все пары дают только отрицательные значения (пустая
     * подпоследовательность запрещена).
     *
     * ПОЧЕМУ: DP по префиксам.
     * dp[i][j] = максимальный dot product непустых подпоследовательностей,
     * использующих только префиксы nums1[0..i-1] и nums2[0..j-1].
     * При рассмотрении пары (nums1[i-1], nums2[j-1]) возможны варианты:
     *   1) не берём nums1[i-1]            -> dp[i-1][j];
     *   2) не берём nums2[j-1]            -> dp[i][j-1];
     *   3) берём пару как ПРОДОЛЖЕНИЕ уже выбранной подпоследовательности
     *      из обоих префиксов             -> dp[i-1][j-1] + prod;
     *   4) берём пару как ПЕРВУЮ пару     -> просто prod.
     * dp[i][j] = максимум этих четырёх. «Ничего не выбрано» обозначаем
     * NEG = Long.MIN_VALUE/4 (далеко за пределами достижимого диапазона:
     * |сумма произведений| <= 500 * 1000*1000 = 5*10^8), вариант 3
     * применяем только если dp[i-1][j-1] != NEG. Произведения считаем
     * в long, чтобы не переполниться и безопасно складывать с NEG.
     *
     * КАК: Итерируемся i=1..n, j=1..m, заполняя таблицу; ответ — dp[n][m]
     * (даже если он отрицательный). Сложность времени O(n*m), памяти
     * O(n*m) (при желании сжимается до O(m) через две строки).
     * МИНИ-ПРИМЕР: nums1=[2,1,-2,5], nums2=[3,0,-6] -> 18:
     * пары (2,3) и (-2,-6): 2*3 + (-2)*(-6) = 6 + 12 = 18.
     * [3,-2] и [2,-6,7] -> 21: одна пара 3*7 = 21.
     * [-1,-1] и [1,1] -> -1: все произведения равны -1, максимум — -1.
     */
    public int maxDotProduct(int[] nums1, int[] nums2) {
        int n = nums1.length, m = nums2.length;
        // NEG — «ещё ничего не выбрано»; дальше любого достижимого значения.
        final long NEG = Long.MIN_VALUE / 4; // ~ -2.3 * 10^18, безопасно для сложения
        long[][] dp = new long[n + 1][m + 1];
        for (long[] row : dp) Arrays.fill(row, NEG);

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                long prod = (long) nums1[i - 1] * nums2[j - 1];
                long best = prod;                      // вариант 4: новая первая пара
                best = Math.max(best, dp[i - 1][j]);   // вариант 1: пропускаем nums1[i-1]
                best = Math.max(best, dp[i][j - 1]);   // вариант 2: пропускаем nums2[j-1]
                if (dp[i - 1][j - 1] != NEG) {         // вариант 3: продолжаем лучшую
                    best = Math.max(best, dp[i - 1][j - 1] + prod);
                }
                dp[i][j] = best;
            }
        }
        return (int) dp[n][m];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * ## 1. Complete Java code for LeetCode
 *
 *
 *
 * ## 2. Verification (actual outputs)
 *
 * - `[2,1,-2,5]` × `[3,0,-6]` → **18** ✅
 * - `[3,-2]` × `[2,-6,7]` → **21** ✅
 * - `[-1,-1]` × `[1,1]` → **-1** ✅ (confirmed; matches official example 3)
 * - `[-1000]` × `[1000]` → **-1000000** ✅ (single-element boundary, negative result)
 * - Brute force (full enumeration of all non-empty equal-length subsequence pairs): **8000 random cases with n,m ≤ 6, values in [-10,10] including negatives and zeros → 0 failures**
 * - 500×500 random in-range values: result 137634589 in ~1 ms (no overflow)
 * - 500×500 all `-1000`: result **500000000** = 500 pairs × 10⁶ ✅ (correct — max dot product uses all 500 pairs; the earlier printed "ждём 1000000000" was a wrong hand-expectation in my test harness, DP output is correct)
 *
 * ## 3. Summary (RU)
 *
 * Подход: классическое DP по префиксам, dp[i][j] — максимум скалярного произведения непустых подпоследовательностей префиксов nums1[0..i-1] и nums2[0..j-1]; для каждой пары рассматриваются четыре варианта: пропустить элемент одного массива, добавить пару к лучшему решению, начать с новой пары. Пустая подпоследовательность запрещена, поэтому база NEG = Long.MIN_VALUE/4, а произведения и таблица — в long. Сложность O(n·m) по времени и памяти (сжимаемо до O(m)). Верификация: все три официальных примера пройдены (18, 21, −1), плюс 8000 случайных тестов против полного перебора при n,m ≤ 6 — расхождений ноль; граничный 500×500 случай переполнения не выявил. Подглядывать не пришлось — канонический DP стандартный.
 */
