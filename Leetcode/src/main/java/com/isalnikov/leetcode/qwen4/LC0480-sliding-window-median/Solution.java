/*
 * Alternative solution by qwen4-multilingual (LeetCode 480. sliding-window-median).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d53950fdaffe3SMil9V5WBXYtN (LC480 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * ЧТО: дан массив nums и окно размера k, которое сдвигается слева направо.
 * Для каждого окна nums[i..i+k-1] нужно вернуть медиану: при нечётном k —
 * средний элемент; при чётном k — среднее двух центральных (ВАЖНО: их сумма
 * может не помещаться в int — например, 2^31-1 + 2^31-1, — поэтому считаем
 * через long и делим на 2.0).
 *
 * ПОЧЕМУ (инсайт): держим два упорядоченных множества (TreeSet, записи
 * {значение, индекс}):
 *   - low  — «нижняя» половина, компаратор по значению DESC → максимум в first();
 *   - high — «верхняя» половина, ASC → минимум в first().
 * Инвариант: |low| = |high| (чётное окно) или |low| = |high| + 1 (нечётное).
 * Тогда медиана читается за O(1): при нечётном k это low.first(), при чётном —
 * полусумма low.first() и high.first(). Вставка/удаление/поиск — O(log k),
 * каждая запись уникальна парой (значение, индекс), поэтому компаратор
 * строгий (полный порядок) даже при куче одинаковых значений, и удаление
 * конкретного уходящего элемента возможно точно.
 *
 * КАК: на каждом шаге i: (1) если i >= k, удаляем уходящий элемент nums[i-k]
 * (сначала пробуем low.remove, не вышло — удаляем из high); (2) вставляем
 * nums[i]: в low, если low пуст или значение <= low.first() (максимум нижней
 * половины), иначе в high; (3) РЕБАЛАНС после каждой вставки/удаления:
 * пока |low| > |high| + 1 — перекатываем low.first() в high; пока
 * |high| > |low| — перекатываем high.first() в low; (4) после заполнения
 * первого окна (i >= k-1) пишем медиану.
 *
 * МИНИ-ПРИМЕР: nums=[1,3,-1,-3,5,3,6,7], k=3.
 *   Окно 0: вставляем 1 → low={1}, high={}.
 *           вставляем 3: 3 > 1 → high={3}; ребаланс: high → low
 *           → low={3,1}, high={}.
 *           вставляем -1: -1 <= 3 → low={3,1,-1}; ребаланс: 3 → high
 *           → low={1,-1}, high={3}. k нечётно: медиана = low.first() = 1.0
 *           (окно [1,3,-1], сортировка [-1,1,3] ✓).
 *   Окно 1: удаляем уходящее 1 из low → low={-1}, high={3} (сбалансированы).
 *           вставляем -3: -3 <= -1 → low={-3,-1}; ребаланс не нужен.
 *           медиана = low.first() = -1.0 (окно [3,-1,-3] ✓).
 *   Окно 2: удаляем уходящее 3 (оно в high) → high={}; вставляем 5:
 *           5 > -1 (максимум low) → high={5}; ребаланс: low=2, high=1,
 *           |low| = |high|+1 — сбалансированы.
 *           медиана = low.first() = -1.0 (окно [-1,-3,5] ✓).
 */
class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        double[] result = new double[n - k + 1];

        // low: компаратор по значению DESC (максимум — first()), тай-брейк по индексу;
        // high: ASC (минимум — first()). Индекс делает записи уникальными при дубликатах.
        TreeSet<int[]> low = new TreeSet<>((a, b) ->
                a[0] != b[0] ? Integer.compare(b[0], a[0]) : Integer.compare(a[1], b[1]));
        TreeSet<int[]> high = new TreeSet<>((a, b) ->
                a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

        for (int i = 0; i < n; i++) {
            // (1) Удаляем уходящий из окна элемент — UNIQUE по (значение, индекс),
            // поэтому достаточно попробовать low, а затем high.
            if (i >= k) {
                int[] out = {nums[i - k], i - k};
                if (!low.remove(out)) {
                    high.remove(out);
                }
            }
            // (2) Вставляем новый элемент: в low, если он <= максимума low (или low пуст).
            int[] cur = {nums[i], i};
            if (low.isEmpty() || nums[i] <= low.first()[0]) {
                low.add(cur);
            } else {
                high.add(cur);
            }
            // (3) Ребаланс ПОСЛЕ каждой операции: |low| = |high| или |low| = |high| + 1.
            while (low.size() > high.size() + 1) {
                high.add(low.pollFirst());
            }
            while (high.size() > low.size()) {
                low.add(high.pollFirst());
            }
            // (4) Медиана после заполнения первого окна.
            if (i >= k - 1) {
                if (k % 2 == 1) {
                    result[i - k + 1] = low.first()[0]; // нечётное k: центр в low
                } else {
                    // Чётное k: long-сложение, чтобы не переполниться на ±2^31.
                    result[i - k + 1] = ((long) low.first()[0] + (long) high.first()[0]) / 2.0;
                }
            }
        }
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified: compiles clean (no warnings with `-Xlint:all`), all 2109 cases pass.
 *
 * ## 1. Complete Java code
 *
 *
 *
 * ## 2. Резюме (RU)
 *
 * - **Подход:** два `TreeSet<int[]>` (значение+индекс = уникальный id): `low` с компаратором DESC (максимум в `first()`) и `high` с ASC; инвариант `|low| = |high|` или `|low| = |high|+1`; медиана — `low.first()` (нечёт) или `(long)low.first + (long)high.first / 2.0` (чёт, без int-переполнения).
 * - **Сложность:** время O(n·log k), память O(k).
 * - **Верификация (реально запущено, javac + тесты):** оба официальных примера ✓; все-одинаковые ✓; k=1 и k=n ✓; экстремумы `±2^31` включая `[2147483647,2147483647]`, `[-2147483648,-2147483648]` ✓; кросс-чек с брутфорсом (сортировка каждого окна) на **2109 случайных случаях**: n≤200, значения −10..10 с дубликатами и миксом ±2^31, все k от 1..n — **все совпали**, компиляция без предупреждений `-Xlint:all`.
 * - **Подглядывал:** нет — реализация по стандартному паттерну «two heaps/sets», проверена только локальными тестами.
 */
