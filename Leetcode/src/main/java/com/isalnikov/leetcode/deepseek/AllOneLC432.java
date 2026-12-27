/**
 * LeetCode 432 — All O`one Data Structure (Hard, интерактивная).
 * https://leetcode.com/problems/all-oone-data-structure/
 * Accepted (Java). Arbiter: выбран B (первым, «кому первым — того»); верифицирован
 * 20000 случайных операций против независимой модели на HashMap.
 *
 * ЧТО: счётчики ключей + O(1) getMaxKey/getMinKey; inc(+1, новый=1),
 * dec(-1, при 0 — удаление ключа).
 *
 * ПОЧЕМУ: бакеты (узлы двусвязного списка) по одинаковому count; список
 * упорядочен по возрастанию count → минимум = первый бакет после head,
 * максимум = последний перед tail. Sentinels head/tail убирают проверки
 * пустых указателей; HashMap<String,Bucket> — O(1) доступ к бакету ключа;
 * LinkedHashSet — O(1) добавление/удаление/выборка любого ключа бакета.
 *
 * КАК: inc: соседний бакет count+1 справа (создать, если count не совпал —
 * счётчики могут идти с пропусками), перекладываем ключ, пустой бакет удаляем.
 * dec: при count==1 — просто удалить ключ/бакет; иначе бакет count-1 слева.
 *
 * МИНИ-ПРИМЕР: inc("a"),inc("a"),inc("b") → бакеты 1:[b] <-> 2:[a];
 *   getMaxKey()="a", getMinKey()="b". dec("a") → "a" в бакет 1, пустой
 *   бакет 2 удалён → 1:[b,a]. Пустая структура → "" и "".
 *
 * Сложность: все операции O(1) в среднем; память O(n).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

public class AllOneLC432 {

    /**
     * Задача: O(1) inc/dec/getMaxKey/getMinKey над мультимножеством (ключ, счётчик).
     */
    public static class AllOne {
        private static class Bucket {
            int count;
            LinkedHashSet<String> keys = new LinkedHashSet<>();
            Bucket prev, next;
            Bucket(int count) { this.count = count; }
        }

        private final Map<String, Bucket> map = new HashMap<>();
        private final Bucket head = new Bucket(0);
        private final Bucket tail = new Bucket(0);

        public AllOne() {
            head.next = tail;
            tail.prev = head;
        }

        private Bucket insertAfter(Bucket node, int count) {
            Bucket bucket = new Bucket(count);
            bucket.prev = node;
            bucket.next = node.next;
            node.next.prev = bucket;
            node.next = bucket;
            return bucket;
        }

        private void removeBucket(Bucket bucket) {
            bucket.prev.next = bucket.next;
            bucket.next.prev = bucket.prev;
            bucket.prev = null;
            bucket.next = null;
        }

        public void inc(String key) {
            Bucket cur = map.get(key);
            if (cur == null) {
                Bucket one = head.next;
                if (one == tail || one.count != 1) {
                    one = insertAfter(head, 1);
                }
                one.keys.add(key);
                map.put(key, one);
                return;
            }
            int newCount = cur.count + 1;
            Bucket target = cur.next;
            if (target == tail || target.count != newCount) {
                target = insertAfter(cur, newCount);
            }
            target.keys.add(key);
            map.put(key, target);
            cur.keys.remove(key);
            if (cur.keys.isEmpty()) {
                removeBucket(cur);
            }
        }

        public void dec(String key) {
            Bucket cur = map.get(key);
            if (cur == null) {
                return;
            }
            if (cur.count == 1) {
                cur.keys.remove(key);
                map.remove(key);
                if (cur.keys.isEmpty()) {
                    removeBucket(cur);
                }
                return;
            }
            int newCount = cur.count - 1;
            Bucket target = cur.prev;
            if (target == head || target.count != newCount) {
                Bucket bucket = new Bucket(newCount);
                bucket.prev = cur.prev;
                bucket.next = cur;
                cur.prev.next = bucket;
                cur.prev = bucket;
                target = bucket;
            }
            target.keys.add(key);
            map.put(key, target);
            cur.keys.remove(key);
            if (cur.keys.isEmpty()) {
                removeBucket(cur);
            }
        }

        public String getMaxKey() {
            if (tail.prev == head) {
                return "";
            }
            return tail.prev.keys.iterator().next();
        }

        public String getMinKey() {
            if (head.next == tail) {
                return "";
            }
            return head.next.keys.iterator().next();
        }
    }
}
