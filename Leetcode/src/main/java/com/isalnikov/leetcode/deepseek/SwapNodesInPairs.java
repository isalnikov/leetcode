/**
 * LeetCode 24 — Swap Nodes in Pairs (Medium).
 * https://leetcode.com/problems/swap-nodes-in-pairs/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class SwapNodesInPairs {

    // ListNode предоставляется LeetCode; для локальной компиляции объявлен здесь.
    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: попарно поменять соседние узлы, меняя только ссылки (не значения).
     *
     * Инсайт: фиктивный узел спереди снимает особый случай первых двух узлов.
     * На каждой итерации из prev -> first -> second -> tail делаем
     * prev -> second -> first -> tail, затем prev сдвигаем на first.
     *
     * Время O(n), память O(1).
     */
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next, second = first.next;
            first.next = second.next;
            second.next = first;
            prev.next = second;
            prev = first;
        }
        return dummy.next;
    }
}
