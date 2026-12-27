/**
 * LeetCode 23 — Merge k Sorted Lists (Hard).
 * https://leetcode.com/problems/merge-k-sorted-lists/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.PriorityQueue;

public class MergeKSortedLists {

    // ListNode предоставляется LeetCode; для локальной компиляции объявлен здесь.
    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: слить k отсортированных списков в один отсортированный.
     *
     * Инсайт (k-way merge, мин-куча): держим в PriorityQueue текущие головы всех
     * непустых списков; извлекаем минимум, прицепляем его к результату и кладём
     * обратно его next. Каждый из N узлов проходит кучу один раз.
     *
     * Время O(N log k), память O(k).
     */
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode node : lists) if (node != null) pq.offer(node);
        ListNode dummy = new ListNode(0), tail = dummy;
        while (!pq.isEmpty()) {
            ListNode min = pq.poll();
            tail.next = min;
            tail = min;
            if (min.next != null) pq.offer(min.next);
        }
        return dummy.next;
    }
}
