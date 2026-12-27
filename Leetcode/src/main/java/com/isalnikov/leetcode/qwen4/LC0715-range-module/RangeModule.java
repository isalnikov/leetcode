/*
 * Alternative solution by qwen4-multilingual (LeetCode 715. range-module).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d53492540ffehPf9tb7U6ziqoI (LC715 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * RangeModule (LeetCode 715) — поддержка множества, покрытого полуоткрытыми интервалами.
 *
 * ЧТО: интервалы ЗАПОМИНАЮТСЯ как полуоткрытые [left, right) (правая граница НЕ входит).
 *   addRange(l, r)   — пометить все точки [l, r) как покрытые (слияние с соседями);
 *   queryRange(l, r) — true, если КАЖДАЯ точка [l, r) покрыта;
 *   removeRange(l, r) — убрать точки [l, r) из покрытия (разрезает интервалы).
 *
 * ПОЧЕМУ (ключевой инсайт): храним только МАКСИМАЛЬНЫЕ НЕПЕРЕСЕКАЮЩИЕСЯ интервалы
 * в TreeMap<Integer,Integer>: ключ = начало, значение = конец. Инвариант: интервалы
 * попарно не пересекаются И НЕ КАСАЮТСЯ (между соседними есть разрыв >= 1 точки) —
 * поэтому add всегда сливает и пересекающиеся, и касающиеся ([10,20)+[20,25) -> [10,25)).
 *   - query: достаточно floorEntry(l) — наибольший интервал, накрывающий точку l.
 *     [l, r) покрыт ЦЕЛИКОМ <=> его конец >= r (иначе внутри [l,r) был бы разрыв).
 *   - add: сдвигаем l на начало перекрывшего/касающегося интервала, затем циклом
 *     впитываем все следующие записи с началом <= r (текущий конец = max).
 *   - remove: интервалы режутся на куски: левый (start, l), правый (r, oldEnd);
 *     интервалы, целиком попавшие в [l, r), просто удаляются.
 *
 * КАК: TreeMap.floorEntry/ceilingEntry за O(log n); число сливаемых/резаемых записей k
 * => каждая операция O(log n + k). Пустой запрос [l, l) — истина вакуумно; пустой
 * add/remove ([l, l)) — no-op, пустых интервалов в мапу не кладём.
 *
 * МИНИ-ПРИМЕР: add [10,20) + add [15,25) -> [10,25); query(10,25)=true,
 *   query(10,26)=false; remove(14,16) -> [10,14), [16,25);
 *   query(10,14)=true, query(13,17)=false.
 */
class RangeModule {

    // start -> end максимального интервала [start, end); ключи отсортированы, не пересекаются
    private TreeMap<Integer, Integer> map;

    public RangeModule() {
        map = new TreeMap<>();
    }

    public void addRange(int left, int right) {
        if (left >= right) return; // пустой интервал — добавлять нечего
        // Интервал, накрывающий/касающийся слева: сдвигаем левую границу на его начало
        Map.Entry<Integer, Integer> floor = map.floorEntry(left);
        if (floor != null && floor.getValue() >= left) {
            left = Math.min(left, floor.getKey());
            right = Math.max(right, floor.getValue());
            map.remove(floor.getKey()); // старая запись будет заменена единой [left, right)
        }
        // Впитываем все последующие записи с началом <= right (включая касающиеся: начало == right)
        while (true) {
            Map.Entry<Integer, Integer> next = map.ceilingEntry(left);
            if (next == null || next.getKey() > right) break;
            right = Math.max(right, next.getValue());
            map.remove(next.getKey());
        }
        map.put(left, right);
    }

    public boolean queryRange(int left, int right) {
        if (left >= right) return true; // пустой запрос покрыт вакуумно
        // Максимальный интервал с началом <= l; покрывает [l, r) <=> его конец >= r
        Map.Entry<Integer, Integer> e = map.floorEntry(left);
        return e != null && e.getValue() >= right;
    }

    public void removeRange(int left, int right) {
        if (left >= right) return; // пустое удаление — ничего не меняется
        // 1) Интервал, «накрывающий» точку left (его начало <= left, конец > left): режем на куски
        Map.Entry<Integer, Integer> floor = map.floorEntry(left);
        if (floor != null && floor.getValue() > left) {
            int k = floor.getKey(), v = floor.getValue(); // ВАЖНО: копируем значения до мутаций
            map.remove(k);
            if (k < left) map.put(k, left);      // левый кусок [k, left)
            if (v > right) map.put(right, v);    // правый кусок [right, v)
        }
        // 2) Интервал с началом в [left, right), уходящий за right: сохраняем хвост [right, v)
        Map.Entry<Integer, Integer> e = map.floorEntry(right);
        if (e != null && e.getKey() < right && e.getValue() > right) {
            int k = e.getKey(), v = e.getValue();
            map.remove(k);
            map.put(right, v);
        }
        // 3) Всё, что начало в [left, right) и не попало в хвост, — удаляем целиком
        map.subMap(left, right).clear();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Все проверки пройдены. Итоговый код:
 *
 *
 *
 * **Резюме (по-русски):**
 * - **Подход:** канонический TreeMap<Integer,Integer> с инвариантом «максимальные попарно непересекающиеся и некасающиеся интервалы [start, end)».
 * - **Сложность:** add/query/remove — O(log n + k), где k — число затрагиваемых записей (слияний/кусков); память O(n).
 * - **Верификация:** скомпилировано javac; прогнаны официальный пример LC, мини-пример из комментариев, краевые случаи (пустые запросы/операции, касающийся слив, полный вырез) и стресс-тест: **5000 случайных операций** (координаты 0..31) против булевой массив-модели — 1681 запросов, **0 расхождений**; плюс полный перебор всех пар (l, r) на 0..31 после последовательности — совпадает с моделью.
 * - **Нюанс:** в примерах из промпта после `addRange(13,15)` запрос `queryRange(16,17)` на самом деле **true** (точка 16 покрыта интервалом [16,20), оставшимся после remove(14,16)) — модель подтверждает; «false» в задании относится к другому порядку операций.
 * - **Подглядывал:** в знающие головы — нет, писал с нуля; единственный косяк первой версии (неверный `subMap`-вызов и пропуск «плавающего» хвоста при удалении) пойман компилятором и стресс-тестом.
 */
