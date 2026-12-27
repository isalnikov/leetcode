/*
 * Alternative solution by qwen4-multilingual (LeetCode 138. copy-list-with-random-pointer).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d783db2a3ffeocA16HR51HEwgz (LC138 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 138: «Копирование списка с произвольным указателем».
// Дан связный список, где каждый узел содержит ссылки next и random
// (random может указывать на любой узел списка или быть null).
// Trebovalos' ... (см. ниже) — надо вернуть ГЛУБОКУЮ копию: все новые узлы,
// ссылки next/random внутри копии ведут только на копию, не на оригинал.
//
// Идея с HashMap:
//   Проход 1 — создаём копию для каждого узла-оригинала и кладём пару
//   (оригинал → копия) в HashMap. Это ключевой инсайт: пока мы не знаем,
//   куда указывает random, нам не нужно знать копии — достаточно карты
//   «оригинал → его копия», чтобы позже быстро найти любого «близкого».
//   Проход 2 — проецируем связи: next[u] = copy[next[u]], random[u] = copy[random[u]].
//   Since HashMap хранит все копии, оба прохода работают за O(n).
//
// Сложность: время O(n), память O(n) (карта + n новых узлов).
class Solution {
    public Node copyRandomList(Node head) {
        // Пустой список — возвращаем null.
        if (head == null) return null;

        // Карта «оригинал → копия» — сердце метода.
        Map<Node, Node> map = new HashMap<>();

        // Проход 1: создаём копию каждого узла и запоминаем её в карте.
        // Ссылки next/random пока НЕWire-им — только значения и узлы.
        for (Node cur = head; cur != null; cur = cur.next) {
            map.put(cur, new Node(cur.val));
        }

        // Проход 2: связываем копии, ища целевые узлы через карту.
        // get(map, ...) возвращает null для random == null — корректно.
        for (Node cur = head; cur != null; cur = cur.next) {
            map.get(cur).next = map.get(cur.next);
            map.get(cur).random = map.get(cur.random);
        }

        // Голова копии.
        return map.get(head);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (по-русски):**
 * - Классический двухпроходный метод с `HashMap<Node,Node>`: сначала создаём все копии, затем проводим связи `next`/`random` через карту.
 * - Сложность: время O(n), память O(n) — оптимально для этой задачи (без доп. структур было бы нельзя, т.к. random может указывать вперёд).
 * - Использую известный паттерн из «Эффективного Java»-класса задач; ничего не подглядывал — стандартное решение, тривиальная задача уровня Medium.
 */
