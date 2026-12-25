/*
 * Alternative solution by qwen4-multilingual (LeetCode 274. h-index).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5796d174ffe57pWSWWCA5Ybir (LC274 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.Arrays;

/**
 * 274. H-индекс (Medium).
 *
 * citations[i] — число статей, которые были процитированы РОВНО i раз.
 * H-индекс — максимальное h, при котором есть ХОТЯ БЫ h статей,
 * каждая процитирована КАК МИНИМУМ h раз.
 *
 * Примеры: [3,0,6,1,5] -> 3 (статьи с >=3 цитированиями: 6, 5, 3 — это 3 статьи);
 *          [1,3,1] -> 1; [] -> 0; [0] -> 0.
 */
class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        // h-индекс не может превышать общее число статей n,
        // поэтому все значения цитирований >= n «срезаем» до n.
        int[] count = new int[n + 1];
        for (int c : citations) {
            if (c >= n) {
                count[n]++; // срезка: h <= n
            } else {
                count[c]++;
            }
        }
        // Идея суффиксного подсчёта: идём h сверху вниз,
        // papers — количество статей с цитируемостью >= h (суффиксная сумма).
        // Первое h, при котором papers >= h, и есть ответ,
        // т.к. мы идём от большего к меньшему.
        int papers = 0;
        for (int h = n; h >= 0; h--) {
            papers += count[h];
            if (papers >= h) {
                return h;
            }
        }
        return 0; // недостижимо: при h = 0 всегда papers >= 0, но оставим на всякий случай
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме:
 * - Классический подсчётный (bucket) подход: частоты цитирований в массиве count, срезка значений на n, т.к. h-индекс ≤ n.
 * - Затем суффиксные суммы от h = n до 0: первое h, где статей с ≥ h цитирований не меньше h, — ответ.
 * - Сложность: время O(n + m), где m = 1000 (макс. значение цитирований), фактически O(n); память O(n).
 * - Приём стандартный (табличный подсчёт для H-индекса), без подглядывания; сортировка за O(n log n) не понадобилась.
 */
