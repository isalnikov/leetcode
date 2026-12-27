/**
 * LeetCode 1206 — Design Skiplist (Hard, design).
 * https://leetcode.com/problems/design-skiplist/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример + 100 000 случайных операций против HashMap, стресс 50 000 (~80 мс).
 *
 * ЧТО: Skiplist: search(target), add(num), erase(num) (удаляет одно вхождение,
 * возвращает true если было); дубликаты разрешены; O(log n) ожидаемо.
 *
 * ПОЧЕМУ: многоуровневый отсортированный список; случайный уровень узла
 * (монетка 1/2, MAX_LEVEL=32); поиск сверху вниз; update[] — предшественники
 * на уровнях — для вставки/удаления.
 *
 * МИНИ-ПРИМЕР: add 1,2,3; search(0)=false; add 4; search(1)=true;
 *   erase(0)=false; erase(2)=true → search(2)=false, 1,3,4=true.
 * Сложность: O(log n) ожидаемо на операцию, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Random;

public class SkiplistLC1206 {

    private static final int MAX_LEVEL = 32;

    private static class Node {
        int val;
        Node[] next;

        Node(int val, int level) {
            this.val = val;
            this.next = new Node[level];
        }
    }

    private final Node head;
    private final Random rnd;

    public SkiplistLC1206() {
        head = new Node(0, MAX_LEVEL);
        rnd = new Random();
    }

    private int randomLevel() {
        int level = 1;
        while (level < MAX_LEVEL && rnd.nextBoolean()) {
            level++;
        }
        return level;
    }

    public boolean search(int target) {
        Node cur = head;
        for (int i = MAX_LEVEL - 1; i >= 0; i--) {
            while (cur.next[i] != null && cur.next[i].val < target) {
                cur = cur.next[i];
            }
        }
        return cur.next[0] != null && cur.next[0].val == target;
    }

    public void add(int num) {
        Node[] update = new Node[MAX_LEVEL];
        Node cur = head;
        for (int i = MAX_LEVEL - 1; i >= 0; i--) {
            while (cur.next[i] != null && cur.next[i].val < num) {
                cur = cur.next[i];
            }
            update[i] = cur;
        }

        int level = randomLevel();
        Node node = new Node(num, level);
        for (int i = 0; i < level; i++) {
            node.next[i] = update[i].next[i];
            update[i].next[i] = node;
        }
    }

    public boolean erase(int num) {
        Node[] update = new Node[MAX_LEVEL];
        Node cur = head;
        for (int i = MAX_LEVEL - 1; i >= 0; i--) {
            while (cur.next[i] != null && cur.next[i].val < num) {
                cur = cur.next[i];
            }
            update[i] = cur;
        }

        Node target = cur.next[0];
        if (target == null || target.val != num) {
            return false;
        }

        for (int i = 0; i < MAX_LEVEL; i++) {
            if (update[i].next[i] != target) {
                break;
            }
            update[i].next[i] = target.next[i];
        }
        return true;
    }
}
