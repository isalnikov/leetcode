/**
 * LeetCode 146 — LRU Cache (Medium).
 * https://leetcode.com/problems/lru-cache/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    private static class Node {
        int key, value; Node prev, next;
        Node(int k, int v) { key = k; value = v; }
    }

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head, tail;

    /**
     * Задача: LRU-кэш с O(1)-операциями get/put.
     *
     * Инсайт: HashMap<Integer,Node> + двусвязный список с фиктивными head/tail
     * (голова = MRU, хвост = LRU); ключ хранится в узле для удаления из карты.
     *
     * Время O(1) в среднем, память O(capacity).
     */
    public LRUCache(int capacity) {
        this.capacity = capacity;
        head = new Node(0, 0); tail = new Node(0, 0);
        head.next = tail; tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) return -1;
        moveToHead(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) { node.value = value; moveToHead(node); return; }
        Node newNode = new Node(key, value);
        map.put(key, newNode);
        addToHead(newNode);
        if (map.size() > capacity) {
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
    }

    private void addToHead(Node node) {
        node.prev = head; node.next = head.next;
        head.next.prev = node; head.next = node;
    }
    private void remove(Node node) {
        node.prev.next = node.next; node.next.prev = node.prev;
    }
    private void moveToHead(Node node) { remove(node); addToHead(node); }
}
