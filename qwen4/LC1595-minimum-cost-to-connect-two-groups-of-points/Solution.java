/*
 * Alternative solution by qwen4-multilingual (LeetCode 1595. minimum-cost-to-connect-two-groups-of-points).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d50efb70bffeh0m90YyIhNQawL (LC1595 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// ЧТО: даны две группы точек: n1 = cost.size() точек первой группы (n1 >= n2)
// и n2 = cost.get(0).size() точек второй группы, обе <= 12. cost[i][j] — стоимость
// ребра между i-й точкой первой группы и j-й точкой второй. Нужно выбрать набор
// рёбер так, чтобы КАЖДАЯ точка обеих групп имела хотя бы одно инцидентное ребро,
// и минимизировать суммарную стоимость.
//
// ПОЧЕМУ: DP по маске mask уже покрытых точек второй группы; dp[mask] — минимальная
// стоимость обработки префикса точек первой группы при покрытии mask. Каждая точка
// первой группы i обязана получить хотя бы одно ребро, т.е. выбрать непустое
// подмножество S точек второй группы и заплатить sumCost[i][S] (предрасчёт по lowbit).
// Переход расщепляем: S = R ∪ T, где R — новые (ранее непокрытые) точки,
// T ⊆ mask — уже покрытые. COST аддитивна на непересекающихся множествах:
// sumCost[R∪T] = sumCost[R] + sumCost[T], и при R != 0 выгодно брать T = ∅
// (стоимости положительны), поэтому R-переходы идут только по подмаскам дополнения
// (итого 3^n2 на строку). Случай R = ∅ (точка i цепляется лишь к уже покрытым —
// иногда дешевле, чем закрывать новую) требует minT[mask] = минимума
// sumCost[i][T] по НЕПУСТЫМ T ⊆ mask — считаем SOS-преобразованием за O(n2*2^n2).
// В конце ответ dp[full-1]: все n2 точек второй группы покрыты, каждая точка первой
// группы гарантированно получила ребро. Итого O(n1*(3^n2 + n2*2^n2)) ≈ 7M при 12x12.
// (Альтернатива — «основная связь + добор минимальным столбцом» — неверна в общих
// случаях; полный перебор рёбер 2^(n1*n2) годится лишь для проверки.)
//
// МИНИ-ПРИМЕР: [[15,96],[36,2]] -> 17 (1-A 15 + 2-B 2);
// [[1,3,5],[4,1,1],[1,5,3]] -> 4 (1-A 1 + 2-B 1 + 2-C 1 + 3-A 1).
public class Solution {
    public int connectTwoGroups(List<List<Integer>> cost) {
        int n1 = cost.size(), n2 = cost.get(0).size();
        int full = 1 << n2;
        final int INF = Integer.MAX_VALUE / 2;

        // sumCost[i][s] — сумма стоимостей рёбер точки i во все точки из s
        int[][] sumCost = new int[n1][full];
        for (int i = 0; i < n1; i++) {
            for (int s = 1; s < full; s++) {
                int low = Integer.numberOfTrailingZeros(s);
                sumCost[i][s] = sumCost[i][s & (s - 1)] + cost.get(i).get(low);
            }
        }

        int[] dp = new int[full];
        Arrays.fill(dp, INF);
        dp[0] = 0;
        int[] ndp = new int[full];
        int[] minT = new int[full];
        for (int i = 0; i < n1; i++) {
            // minT[mask] = минимум sumCost[i][T] по непустым T ⊆ mask (SOS по подмаскам)
            for (int m = 0; m < full; m++) minT[m] = (m == 0) ? INF : sumCost[i][m];
            for (int b = 0; b < n2; b++) {
                int bit = 1 << b;
                for (int m = 0; m < full; m++) {
                    if ((m & bit) != 0 && minT[m ^ bit] < minT[m]) minT[m] = minT[m ^ bit];
                }
            }
            Arrays.fill(ndp, INF);
            for (int mask = 0; mask < full; mask++) {
                if (dp[mask] == INF) continue;
                // R != 0: точка i закрывает новые точки R (T = ∅ оптимально)
                int remaining = (~mask) & (full - 1);
                for (int sub = remaining; sub > 0; sub = (sub - 1) & remaining) {
                    int next = mask | sub;
                    int cand = dp[mask] + sumCost[i][sub];
                    if (cand < ndp[next]) ndp[next] = cand;
                }
                // R = 0: точка i цепляется только к уже покрытым (иногда выгоднее)
                if (minT[mask] < INF) {
                    int cand = dp[mask] + minT[mask];
                    if (cand < ndp[mask]) ndp[mask] = cand;
                }
            }
            int[] tmp = dp; dp = ndp; ndp = tmp;
        }
        return dp[full - 1];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verification passed. The subtle bug my first attempts had: a row may optimally connect *only* to already-covered group-2 points (even mid-scan, not just at full mask), so pure submask-of-remaining transitions lose optimality — I added `minT[mask]` (SOS min over non-empty submasks) for the R=0 transitions. Final verification results:
 *
 * ```
 * Example1: 17 (expect 17)
 * Example2: 4 (expect 4)
 * 12x12 random: dp=151, time=38ms
 * Random cases: 5000, mismatches: 0   (брутфорс по подмножествам рёбер, size1*size2<=16)
 * ```
 *
 * ---
 *
 * ## Java-код для вставки
 *
 *
 *
 * ---
 *
 * ## Резюме (RU)
 *
 * - **Подход:** DP по маске покрытых точек второй группы; для каждой точки первой группы — переход «закрыть новое подмножество R» (только подмаски дополнения, 3^n2) плюс переход «цепиться только к уже покрытым» через SOS-минимум `minT` (второй тип критичен: иногда дешевле переподключиться к дешёвому покрытому столбцу, чем закрывать новый — без него DP даёт 19 вместо 18 на [[3,4],[11,15],[17,4]]).
 * - **Сложность:** O(n1·(3^n2 + n2·2^n2)) ≈ 7M операций; замеры на 12×12 — ~30–40 мс.
 * - **Верификация:** примеры из задачи — 17 и 4 (совпало); 5000 случайных матриц с size1·size2 ≤ 16 сверены с брутфорсом по всем подмножествам рёбер — 0 расхождений.
 * - **Подглядывал:** нет; канонический план из промпта слегка скорректирован — чистого обхода подмасок дополнения недостаточно, добавлен R=0-переход (ловился брутфорсом).
 */
