/*
 * Alternative solution by qwen4-multilingual (LeetCode 460. lfu-cache).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d539e4bf3ffe5JF9dxXynrNL1b (LC460 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// ============================================================================
// LeetCode 460 — LFU Cache («кэш с наименьшей частотой использования»)
// ----------------------------------------------------------------------------
// ЧТО: спроектировать кэш ёмкости capacity:
//   get(key) — значение или -1, и +1 к частоте ключа;
//   put(key, value) — вставить/обновить значение, +1 к частоте;
//   при переполнении вытеснить ключ с НАИМЕНЬШЕЙ ЧАСТОТОЙ (LFU); при равенстве
//   частот — самый ДAVНИЙ (наименее недавно использованный, LRU).
//   get/put — среднее O(1).
//
// ПОЧЕМУ (инсайт): частоты меняются поодиночке («переезд» уровня на уровень),
// а порядок ключей внутри одного уровня — это LRU-очередь. Отсюда три структуры:
//   1) keyMap: key → int[]{value, freq} — O(1) доступ к значению и частоте;
//   2) freqMap: freq → LinkedHashSet<Integer> — ключи с такой частотой;
//      LinkedHashSet держит порядок вставки: первый элемент итератора = LRU
//      (кандидат на вытеснение), конец = самый свежий (MRU);
//   3) minFreq — указатель на минимальную частоту (не сканируем все уровни).
//   При использовании ключ удаляется из freqMap[f] и добавляется в
//   freqMap[f+1] В КОНЕЦ — на новом уровне он самый свежий. Если уровень f
//   опустел и f == minFreq, то minFreq++. Вытеснение: iterator().next() из
//   freqMap[minFreq] — LRU-ключ среди наименее часто используемых.
//
// КАК (вывод): каждое действие — O(1) HashSet/HashMap операций:
//   «удалить из старого уровня + добавить в новый» = перенос, «взять первый» =
//   вытеснение; указатель minFreq убирает поиск минимума.
//
// МИНИ-ПРИМЕР (трассировка официального примера, f — частота):
//   ["LFUCache","put","put","get","put","get","get","put","get","get","get"]
//   [[2],[1,1],[2,2],[1],[3,3],[2],[3],[4,4],[1],[3],[4]] → [null,null,null,1,null,-1,3,null,-1,3,4]
//
//   put(1,1): {1:f1}              freqMap {1:[1]}         minFreq=1
//   put(2,2): {1:f1, 2:f1}        freqMap {1:[1,2]}       minFreq=1
//   get(1)=1: 1:f1→f2, КОНЕЦ ур.2 freqMap {1:[2], 2:[1]}  minFreq=1
//   put(3,3): кэш полон (ёмкость 2): минимум f1, LRU в {2} — ключ 2 →
//              вытесняем 2; вставляем {3:f1}.
//              freqMap {1:[3], 2:[1]}                     minFreq=1
//   get(2)=-1: ключа 2 уже нет ✓
//   get(3)=3:  3:f1→f2, КОНЕЦ ур.2 freqMap {2:[1,3]}      minFreq=2
//   put(4,4): кэш полон {1:f2, 3:f2}: минимум f2, LRU — ключ 1 (раньше 3) →
//              вытесняем 1; вставляем {4:f1}.
//              freqMap {1:[4], 2:[3]}                     minFreq=1
//   get(1)=-1: ключа 1 нет ✓
//   get(3)=3:  3:f2→f3            freqMap {1:[4], 3:[3]}  minFreq=1
//   get(4)=4:  4:f1→f2            freqMap {2:[4], 3:[3]}  minFreq=2
//   Итог: [null,null,null,1,null,-1,3,null,-1,3,4] ✓
// ============================================================================
class LFUCache {

    // key → {значение, частота использования}
    private final Map<Integer, int[]> keyMap;

    // частота → множество ключей с этой частотой;
    // LinkedHashSet хранит порядок вставки: first = LRU, last = MRU
    private final Map<Integer, LinkedHashSet<Integer>> freqMap;

    // текущая минимальная частота (указатель на «уязвимый» уровень)
    private int minFreq;

    // фактическая ёмкость (0 — кэш ничего не хранит)
    private final int capacity;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.keyMap = new HashMap<>();
        this.freqMap = new HashMap<>();
        this.minFreq = 0; // станет 1 при первом вставленном ключе
    }

    public int get(int key) {
        int[] node = keyMap.get(key);
        if (node == null) return -1;   // ключа нет
        bump(key, node);               // используем → частота +1
        return node[0];                // node[0] — значение
    }

    public void put(int key, int value) {
        if (capacity <= 0) return;     // кэш нулевой ёмкости — игнорируем

        int[] node = keyMap.get(key);
        if (node != null) {
            // КЛЮЧ УЖЕ ЕСТЬ: обновляем значение и повышаем частоту (как в get)
            node[0] = value;
            bump(key, node);
            return;
        }

        // НОВЫЙ КЛЮЧ
        if (keyMap.size() == capacity) {
            // Кэш полон: вытесняем LRU-ключ с минимальной частоты.
            // LinkedHashSet[minFreq] отсортирован по давности: первый — LRU.
            LinkedHashSet<Integer> bucket = freqMap.get(minFreq);
            Iterator<Integer> it = bucket.iterator();
            int lruKey = it.next();
            it.remove();
            if (bucket.isEmpty()) freqMap.remove(minFreq); // уровень опустел
            keyMap.remove(lruKey);
        }

        // Вставляем новый ключ с частотой 1 — в КОНЕЦ уровня 1 (самый свежий)
        keyMap.put(key, new int[]{value, 1});
        freqMap.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
        minFreq = 1; // новая частота всегда минимальна
    }

    // Повышение частоты: ключ «переезжает» из freqMap[f] в freqMap[f+1] В КОНЕЦ
    // (там он самый свежий). Убираем/добавляем — O(1) в HashSet.
    // ВАЖНО: обновляем и поле freq в самом узле — иначе следующий вызов возьмёт
    // устаревшую частоту и попытается тронуть несуществующий уровень.
    private void bump(int key, int[] node) {
        int freq = node[1];
        LinkedHashSet<Integer> bucket = freqMap.get(freq);
        bucket.remove(key);
        if (bucket.isEmpty()) {
            freqMap.remove(freq);
            // Если опустел именно минимальный уровень — минимум растёт
            if (minFreq == freq) minFreq++;
        }
        node[1] = freq + 1;
        freqMap.computeIfAbsent(freq + 1, k -> new LinkedHashSet<>()).add(key);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verified. Here is the final deliverable.
 *
 * ## 1. Java-код для вставки на LeetCode
 *
 *
 *
 * ## 2. Результаты верификации (запущено локально, JDK 25)
 *
 * | Тест | Результат |
 * |---|---|
 * | Официальный пример 1 → `[null,null,null,1,null,-1,3,null,-1,3,4]` | ✅ OK |
 * | capacity=0: `put(1,1)` игнорируется, `get` → −1 | ✅ OK |
 * | Обновление существующего ключа (`put(1,100)` меняет значение + bump частоты; при переполнении вытесняется LRU с мин. частотой) | ✅ OK |
 * | Tie-break LRU при равных частотах: `1:f1, 2:f1` → вытесняется ключ 1 | ✅ OK |
 * | Tie-break со «свежестью»: `get(1)` поднимает 1 на f2, при `put(3)` вытесняется 2 (f1, LRU) | ✅ OK |
 * | Второй официальный пример (ёмкость 3) | ✅ OK |
 * | **20 000 случайных операций** (200 триаллов × 100 шагов, ключи 0–39, ёмкость 1–15, seed=42) против наивной O(n)-модели (скан мин. частоты + мин. времени использования) — все `get` совпали | ✅ OK |
 * | Компиляция «как есть» (без пакета, без лишних классов) | ✅ COMPILES CLEAN |
 *
 * В процессе верификации был найден и исправлен баг: в первой версии `bump` не обновлял поле `freq` в самом узле — случайный тест сразу это поймал (устаревшая частота → обращение к несуществующему уровню).
 *
 * ## 3. Резюме
 *
 * **Подход:** классический LFU за три структуры — `keyMap` (ключ → значение+частота), `freqMap` (частота → `LinkedHashSet` ключей, где порядок вставки = порядок LRU), и указатель `minFreq`. **Сложность:** `get`/`put` — O(1) в среднем (HashMap + HashSet, перенос уровня = remove+add). **Вытеснение:** первый элемент `freqMap[minFreq]` — LRU среди Least Frequently Used; при переносе ключа вверх он становится «самым свежим» на новом уровне, а опустевший `minFreq`-уровень сдвигает минимум. **Верификация:** официальный пример, capacity=0, обновление, оба tie-break-сценария и 20 000 случайных операций против наивной модели — всё сошлось. **Не подглядывал** — реализация каноническая (ключ → узел + корзины по частотам + minFreq), но проверена полностью локальными тестами, включая найденный и исправленный баг с устаревшей частотой.
 */
