/*
 * Alternative solution by qwen4-multilingual (LeetCode 146. lru-cache).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d782df760ffeI6Yw0IaNNOpq9N (LC146 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// LeetCode 146. LRU Cache (кэш с вытеснением давно не использованных элементов).
//
// Идея: HashMap<Integer, Node> даёт O(1) доступ к узлу, а двусвязный список
// хранит порядок использования: самые свежие — у головы, давно не
// трогали — у хвоста. При вытеснении удаляем предпоследний узел (перед
// фиктивным хвостом). Фиктивные head/tail убирают проверки границ.
//
// Сложность: get/put — O(1) в среднем, память — O(capacity).

class LRUCache {

    private static class Node {
        int key, value;
        Node prev, next;
        Node(int k, int v) { key = k; value = v; }
    }

    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head, tail; // фиктивные границы: head — MRU, tail — LRU
    private final int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node n = map.get(key);
        if (n == null) return -1;
        moveToHead(n);
        return n.value;
    }

    public void put(int key, int value) {
        Node n = map.get(key);
        if (n != null) {
            n.value = value;
            moveToHead(n);
            return;
        }
        if (map.size() == capacity) {
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key); // узел хранит свой key — удаляем из HashMap
        }
        Node fresh = new Node(key, value);
        map.put(key, fresh);
        addToHead(fresh);
    }

    // Вставка сразу после фиктивного head (самое свежее).
    private void addToHead(Node n) {
        n.next = head.next;
        n.prev = head;
        head.next.prev = n;
        head.next = n;
    }

    private void remove(Node n) {
        n.prev.next = n.next;
        n.next.prev = n.prev;
    }

    private void moveToHead(Node n) {
        remove(n);
        addToHead(n);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический приём: HashMap + двусвязный список с фиктивными head/tail; ключ хранится в узле, чтобы при вытеснении можно было удалить запись из HashMap за O(1). `get`/`put` — O(1) в среднем, память O(capacity). Это стандартное ("правильное") решение задачи, известная техника — не подглядывал, просто воспроизведение канонического паттерна LRU.
 */
