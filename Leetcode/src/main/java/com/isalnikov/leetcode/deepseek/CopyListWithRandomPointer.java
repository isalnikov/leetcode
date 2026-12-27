/**
 * LeetCode 138 — Copy List with Random Pointer (Medium).
 * https://leetcode.com/problems/copy-list-with-random-pointer/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class CopyListWithRandomPointer {

    static class Node {
        int val; Node next; Node random;
        Node(int v) { val = v; }
    }

    /**
     * Задача: глубокая копия связного списка с next/random.
     *
     * Инсайт: HashMap<Node,Node> (оригинал→копия); два прохода — сначала создаём копии,
     * затем проводим связи через карту (для null корректно возвращает null).
     *
     * Время O(n), память O(n).
     */
    public Node copyRandomList(Node head) {
        if (head == null) return null;
        Map<Node, Node> map = new HashMap<>();
        for (Node p = head; p != null; p = p.next) map.put(p, new Node(p.val));
        for (Node p = head; p != null; p = p.next) {
            Node copy = map.get(p);
            copy.next = map.get(p.next);
            copy.random = map.get(p.random);
        }
        return map.get(head);
    }
}
