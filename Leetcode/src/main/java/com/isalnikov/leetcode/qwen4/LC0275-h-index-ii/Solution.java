/*
 * Alternative solution by qwen4-multilingual (LeetCode 275. h-index-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d579547c4ffehVqLxCbED6S02U (LC275 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // H-индекс II: массив citations отсортирован по возрастанию.
    // h-индекс — максимум h, при котором хотя бы h статей имеют хотя бы h цитирований.
    //
    // Идея (бинарный поиск по h): последние h статей — это citations[n-h..n-1].
    // Condition "у них >= h цитирований" равносильно citations[n-h] >= h,
    // т.к. массив отсортирован. Monotonically: если h выполнимо, то и h-1 выполнимо,
    // поэтому ищем ПРАВОСТЬ граничного h бинарным поиском в [0, n].
    //
    // Сложность: O(log n) по времени, O(1) по памяти.
    public int hIndex(int[] citations) {
        int n = citations.length;
        int lo = 0, hi = n;
        while (lo < hi) {
            // mid округляем вверх, чтобы гарантировать прогресс при lo+1==hi
            int mid = (lo + hi + 1) / 2;
            if (citations[n - mid] >= mid) {
                lo = mid; // h=mid выполнимо, пробуем больше
            } else {
                hi = mid - 1; // h=mid невозможно, уменьшаем
            }
        }
        return lo;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классический бинарный поиск по ответу h в диапазоне [0, n].
 * - Ключевой инсайт: для h-индекса достаточно проверить только первую из «последних h» статей — `citations[n-h] >= h` (сортированность гарантирует остальные).
 * - `(lo+hi+1)/2` с ветвлением `lo=mid` — стандартная схема поиска правой границы без бесконечных циклов.
 * - Сложность: O(log n) время, O(1) память — соответствует требованию follow-up.
 * - Приёмы — известные (бинарный поиск по ответу); ничего не подглядывал, задача решена самостоятельно.
 */
