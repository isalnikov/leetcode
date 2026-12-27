/*
 * Alternative solution by qwen4-multilingual (LeetCode 857. minimum-cost-to-hire-k-workers).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d520cbb52ffe3g0BQLrjrD6WL8 (LC857 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // ЧТО: даны n работников: quality[i] — «качество», wage[i] — минимальная желаемая зарплата.
    // Нужно нанять ровно k работников так, чтобы каждому заплатили не меньше его wage[i],
    // причём зарплата каждого пропорциональна качеству: отношение pay[i]/quality[i]
    // одинаково для всех нанятых. Требуется минимальная суммарная выплата.

    // ПОЧЕМУ (вывод канонического алгоритма):
    // 1) Пусть r — максимум отношений wage[i]/quality[i] среди НАНЯТЫХ; он достигается
    //    на некотором работнике i. Тогда для всех нанятых j: pay[j] = r * quality[j] >= wage[j],
    //    т.е. wage[j]/quality[j] <= r — их собственные отношения не выше r.
    //    Значит, если отсортировать всех работников по возрастанию отношения wage/quality,
    //    то все нанятые окажутся в префиксе, начинающемся с работника i (или раньше).
    // 2) При фиксированном r суммарная оплата = r * (сумма quality нанятых), поэтому
    //    выгодно взять k работников с НАИМЕНЬШИМИ quality среди доступных (тех, чьё
    //    отношение <= r). Max-heap (очередь с приоритетом по убыванию) хранит ровно
    //    k наименьших quality текущей выборки: кладём качество текущего работника,
    //    а если элементов стало больше k — выбрасываем максимальное.
    // 3) Перебираем i в порядке возрастания отношения; в момент, когда в куче ровно k,
    //    считаем кандидатов r = wage[i]/quality[i] и cost = r * sumQualities, берём минимум.
    //
    // МИНИ-ПРИМЕР: quality=[10,20,5], wage=[70,50,30], k=2.
    //    Отношения: w0: 70/10=7, w1: 50/20=2.5, w2: 30/5=6.
    //    Сортировка: w1(2.5), w2(6), w0(7).
    //    i=w1: heap={20}, size=1 (<k, пропускаем).
    //    i=w2: heap={20,5}, size=2, sum=25, cost=6*25=150.
    //    i=w0: кладём 10 -> heap={20,10,5}, выкидываем 20 -> heap={10,5}, sum=15,
    //          cost=7*15=105. Ответ: min(150,105)=105. ✔

    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;

        // Сортировка индексов по возрастанию отношения wage/quality.
        // Сравнение через кросс-умножение (в long), чтобы избежать погрешности float:
        // a < b  <=>  wage[a]*quality[b] < wage[b]*quality[a].
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> {
            long left = (long) wage[a] * quality[b];
            long right = (long) wage[b] * quality[a];
            return Long.compare(left, right);
        });

        // Max-heap по quality: держит k наименьших quality из обработанного префикса.
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        long sumQualities = 0; // сумма quality в куче
        double ans = Double.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int w = idx[i];
            heap.add(quality[w]);
            sumQualities += quality[w];

            // Если работников больше k — убираем худшего (самого «дорогого» по quality).
            if (heap.size() > k) {
                sumQualities -= heap.poll();
            }

            // Ровно k: работник i — кандидат на максимум отношения r.
            if (heap.size() == k) {
                double ratio = (double) wage[w] / quality[w];
                double cost = ratio * sumQualities;
                ans = Math.min(ans, cost);
            }
        }

        return ans;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All checks passed. Delivering:
 *
 *
 *
 * **Резюме (русский):**
 * - **Подход:** канонический O(n log n) — сортировка работников по возрастанию отношения wage/quality (кросс-умножение в `long`, без погрешности), затем проход с max-heap на k наименьших quality; при размере k считаем `r * sumQualities` и обновляем минимум.
 * - **Сложность:** время O(n log n) (сортировка + n heap-операций по O(log n)), память O(n).
 * - **Верификация:** скомпилировано и запущено локально. Пример 1 → 105.0 ✔, пример 2 → 30.666666… ✔. additionally: сравнение с полным перебором всех C(n,k) подмножеств на 3000 случайных тестах (n ≤ 9) — 3000/3000 совпадений; граничные случаи k=1 и k=n корректны.
 * - **Подглядывал/нет:** решение написано мной; канонический алгоритм описан в постановке задачи, референс-код не использовался.
 */
