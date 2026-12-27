/**
 * LeetCode 1585 — Check If String Is Transformable With Substring Sort Operations (Hard).
 * https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры true/true/false + BFS-брутфорс всех 597 870 пар n<=6.
 *
 * ЧТО: s,t — цифры n<=1e5; операция — сортировка подотрезка по возрастанию;
 * можно ли получить t?
 *
 * ПОЧЕМУ: сортировка убирает инверсии, но не создаёт; d не перепрыгнет меньшую
 * неиспользованную; очереди позиций по цифрам + проверка всех smaller<d;
 * O(10n).
 *
 * МИНИ-ПРИМЕР: "84532"→"34852" → true; "34521"→"23415" → true;
 * "12345"→"12435" → false.
 * Сложность: O(10n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;

public class TransformableWithSubstringSort {

    /**
     * Жадное сопоставление с очередями позиций каждой цифры.
     */
    public boolean isTransformable(String s, String t) {
        ArrayDeque<Integer>[] pos = new ArrayDeque[10];
        for (int d = 0; d < 10; d++) {
            pos[d] = new ArrayDeque<>();
        }
        for (int i = 0; i < s.length(); i++) {
            pos[s.charAt(i) - '0'].addLast(i);
        }
        for (int i = 0; i < t.length(); i++) {
            int d = t.charAt(i) - '0';
            if (pos[d].isEmpty()) {
                return false;
            }
            int p = pos[d].peekFirst();
            for (int smaller = 0; smaller < d; smaller++) {
                if (!pos[smaller].isEmpty() && pos[smaller].peekFirst() < p) {
                    return false;
                }
            }
            pos[d].pollFirst();
        }
        return true;
    }
}
