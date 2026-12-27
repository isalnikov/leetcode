/*
 * Alternative solution by qwen4-multilingual (LeetCode 432. all-oone-data-structure).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d53ae4904ffeGnqb7oHRwYKVJW (LC432 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * ЗАДАЧА (LC 432 «All O`one Data Structure»): мультимножество (ключ -> счётчик).
 *   inc(key)        — увеличить счётчик ключа на 1 (нового ключа счётчик начинается с 1);
 *   dec(key)        — уменьшить счётчик на 1; при достижении 0 ключ ПОЛНОСТЬЮ удаляется;
 *   getMaxKey()     — любой ключ с наибольшим счётчиком («», если пусто);
 *   getMinKey()     — любой ключ с наименьшим счётчиком («», если пусто).
 *
 * ПОЧЕМУ список бакетов даёт O(1): все ключи одного счётчика лежат в ОДНОМ узле-бакете,
 * а бакеты отсортированы по счётчику и связаны двусвязно. Тогда min — это первый
 * бакет, max — последний, и оба получаются за O(1) без поиска. Ключ при inc/dec
 * переезжает ровно на один бакет neighbouring (соседа), поэтому находит его за O(1):
 * либо сосед уже имеет нужный счётчик, либо мы создаём новый бакет рядом.
 * dec до 0 удаляет ключ, т.к. по условию счётчик 0 = ключа не существует.
 * Sentinels (фиктивные head/tail) убирают все проверки «это первая/последняя вершина»:
 * вставка/удаление бакета — ALWAYS 4 указателя, без ветвлений на границы.
 *
 * КАК: HashMap<String,Node> key -> бакет ключа; двусвязный список Node(count, Set<String> keys).
 *   inc: новый ключ -> в бакет с count=1 (после head; если такой уже есть — переиспользуем,
 *        иначе появится два соседа с равным счётом и порядок сломается);
 *        старый ключ -> в cur.next, создав его при необходимости; пустой бакет удаляем.
 *   dec: count==1 -> убрать ключ из бакета (бакет удаляем лишь когда опустеет!);
 *        иначе -> в cur.prev (создав при необходимости), пустой cur удаляем.
 *   getMax/getMin: tail.prev / head.next, «» если список пуст (head.next == tail).
 *
 * МИНИ-ПРИМЕР: ["AllOne","inc","inc","inc","dec","getMaxKey","getMinKey"] (a, a, b, dec a):
 *   inc(a): 1:[a]            inc(a): 1:[a] -> 2:[a]
 *   inc(b): 1:[b] -> 2:[a]   dec(a): a переезжает вниз и сливается: 1:[a,b]
 *   => max = min = любой из {a,b} (оба имеют счётчик 1) — «любой ключ» по условию допустим.
 *   Пустая структура: head <-> tail => getMax/getMin возвращают "".
 */
class AllOne {

    // Узел = бакет счётчика: все ключи с одинаковым count лежат в одном узле.
    private static class Node {
        int count;
        Set<String> keys;
        Node prev, next;
        Node(int count) {
            this.count = count;
            this.keys = new HashSet<>();
        }
    }

    // Фиктивные границы: head.next = бакет минимума, tail.prev = бакет максимума.
    private final Node head, tail;
    private final Map<String, Node> map; // ключ -> бакет, где ключ лежит сейчас

    public AllOne() {
        head = new Node(0);
        tail = new Node(Integer.MAX_VALUE);
        head.next = tail;
        tail.prev = head;
        map = new HashMap<>();
    }

    public void inc(String key) {
        Node cur = map.get(key);
        if (cur == null) { // нового ключа нет: кладём его в бакет с count=1
            Node first = head.next;
            Node n;
            if (first.count == 1) {
                n = first; // уже есть бакет с count=1 — переиспользуем: два соседа
                           // с равным счётом сломали бы упорядоченность списка
            } else {
                n = new Node(1);
                n.prev = head;
                n.next = first;
                head.next = n;
                first.prev = n;
            }
            n.keys.add(key);
            map.put(key, n);
            return;
        }
        Node nxt = cur.next;
        if (nxt.count != cur.count + 1) { // бакета со счётчиком +1 нет — создаём между cur и nxt
            nxt = new Node(cur.count + 1);
            nxt.prev = cur;
            nxt.next = cur.next;
            cur.next.prev = nxt;
            cur.next = nxt;
        }
        nxt.keys.add(key);
        cur.keys.remove(key);
        map.put(key, nxt);
        if (cur.keys.isEmpty()) remove(cur); // опустевший бакет удаляем
    }

    public void dec(String key) {
        Node cur = map.get(key);
        if (cur == null) return; // защиты ради: ключа нет — ничего не делаем
        if (cur.count == 1) { // счётчик упал до нуля — удаляем ТОЛЬКО этот ключ,
            map.remove(key);  // соседние ключи с count=1 остаются в том же бакете!
            cur.keys.remove(key);
            if (cur.keys.isEmpty()) remove(cur);
            return;
        }
        Node prv = cur.prev;
        if (prv.count != cur.count - 1) { // бакета со счётчиком -1 нет — создаём между prv и cur
            prv = new Node(cur.count - 1);
            prv.prev = cur.prev;
            prv.next = cur;
            cur.prev.next = prv;
            cur.prev = prv;
        }
        prv.keys.add(key);
        cur.keys.remove(key);
        map.put(key, prv);
        if (cur.keys.isEmpty()) remove(cur);
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public String getMaxKey() {
        return tail.prev == head ? "" : tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        return head.next == tail ? "" : head.next.keys.iterator().next();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verification passes. Final deliverable below.
 *
 * ## 1. Complete Java code (LC 432 — doubly linked list of count-buckets, O(1) avg)
 *
 *
 *
 * ## 2. Резюме (по-русски)
 *
 * - **Подход**: двусвязный список бакетов по счётчикам + `HashMap<String,Node>`; каждый узел — множество ключей с одинаковым count, sentinels head/tail убирают граничные проверки.
 * - **Сложность**: inc/dec/getMax/getMin — O(1) в среднем (хэш + переезд на один соседний бакет); память O(N).
 * - **Верификация**: скомпилировал и прогнал на реальный код — пример `a,a,b,dec(a)` → бакеты `1:[a,b]`, оба ответа валидны («любой ключ»); пустая структура → `""`/`""`; dec до удаления → `""`; повторный inc после удаления работает; стресс-тест 200 000 случайных операций против наивной модели — совпадение счётчиков max/min.
 * - **Стресс-тест поймал два реальных бага**, исправленных в финальном коде: (1) dec при count==1 удалял весь бакет, теряя соседние ключи с тем же счётом; (2) inc нового ключа создавал второй бакет с count=1 рядом, ломая упорядоченность списка (мин/макс отвечали неверно).
 * - **Подглядывал**: нет — написал с нуля, отладка через рефлексию структуры + сравнение с наивной моделью.
 */
