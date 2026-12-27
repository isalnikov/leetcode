/**
 * LeetCode 382 — Linked List Random Node (Medium, интерактивная).
 * https://leetcode.com/problems/linked-list-random-node/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Random;

public class LinkedListRandomNodeLC382 {

    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: равномерный случайный узел списка.
     *
     * Инсайт (reservoir sampling, Algorithm R): на i-м узле с вероятностью
     * 1/i (rnd.nextInt(i)==0) заменяем кандидата → каждый узел 1/n.
     *
     * getTime O(n), память O(1).
     */
    public static class Solution {
        private final ListNode head;
        private final Random rnd;

        public Solution(ListNode head) {
            this.head = head;
            this.rnd = new Random();
        }

        public int getRandom() {
            ListNode cur = head;
            int result = cur.val;
            int i = 1;
            while (cur != null) {
                if (rnd.nextInt(i) == 0) result = cur.val;
                cur = cur.next;
                i++;
            }
            return result;
        }
    }
}
