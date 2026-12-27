/*
 * Alternative solution by qwen4-multilingual (LeetCode 352. data-stream-as-disjoint-intervals).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56d9efd1ffe3TGS0YB3lDUIpn (LC352 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 352: Data Stream as Disjoint Intervals.
// Идея: храним непересекающиеся интервалы в TreeMap<Integer, Integer>:
// ключ = начало интервала, значение = его конец. TreeMap всегда отсортирован,
// поэтому при добавлении нового числа v достаточно проверить только
// СЛЕДУЮЩИЕ и ПРЕДЫДУЩИЕ интервалы (floorEntry / higherEntry) — все остальные
// заведомо дальше и не могут пересекаться.
//
// Ключевой инсайт: интервалы хранились непересекающимися И НЕСОСЫДНЫМИ
// (между ними есть разрыв >= 1). Значит новое число v может «склеиться»
// только с непосредственным соседом:
//   - если floorEntry(v) существует и его конец >= v — число уже покрыто, выходим;
//   - если конец соседнего интервала == v-1 — склеиваем слева;
//   - если начало соседнего интервала == v+1 — склеиваем справа.
// Иначе [v,v] — новый отдельный интервал.
class SummaryRanges {

    private final TreeMap<Integer, Integer> intervals = new TreeMap<>();

    public SummaryRanges() { }

    public void addNum(int value) {
        // Сосед слева: интервал с наибольшим началом <= value
        Map.Entry<Integer, Integer> e = intervals.floorEntry(value);
        if (e != null && e.getValue() >= value) {
            return; // число уже внутри существующего интервала — ничего не делаем
        }

        int lo = value, hi = value;

        // Сосед справа: склеиваем, если он начинается ровно со value+1
        Map.Entry<Integer, Integer> h = intervals.higherEntry(value);
        if (h != null && h.getKey() == value + 1) {
            hi = h.getValue();
            intervals.remove(h.getKey());
        }

        // Сосед слева: склеиваем, если он заканчивается ровно на value-1
        // (случай e.getValue() >= value уже обработан выше)
        if (e != null && e.getValue() == value - 1) {
            lo = e.getKey();
            hi = Math.max(hi, e.getValue()); // на всякий случай (тут e.getValue() < hi)
            intervals.remove(e.getKey());
        }

        intervals.put(lo, hi);
    }

    public int[][] getIntervals() {
        int[][] res = new int[intervals.size()][2];
        int i = 0;
        for (Map.Entry<Integer, Integer> e : intervals.entrySet()) {
            res[i][0] = e.getKey();
            res[i][1] = e.getValue();
            i++;
        }
        return res;
    }
}

// Сложность: addNum — O(log n) (поиск соседей в TreeMap + до 3 модификаций);
// getIntervals — O(n) на вывод, где n — число интервалов (n <= число вызовов <= 10^4).
// Проверка: add 1,3,7,2,6 → {1:3, 6:7} → [[1,3],[6,7]].

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме (по-русски):
 * - Классический TreeMap-подход: ключи — начала интервалов, значения — концы.
 * - При добавлении v проверяем только floor/higher-соседей: покрыт → выходим; сосед касается (конец == v-1 или начало == v+1) → склеиваем; иначе новый интервал [v,v].
 * - addNum — O(log n), getIntervals — O(n).
 * - técnica известная (стандартное решение LeetCode 352), без подглядываний — логика выведена из инсайта о непересекаемости/несоседности хранимых интервалов.
 */
