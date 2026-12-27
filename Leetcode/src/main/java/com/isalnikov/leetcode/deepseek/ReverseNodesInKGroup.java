/**
 * LeetCode 25 — Reverse Nodes in k-Group (Hard).
 * https://leetcode.com/problems/reverse-nodes-in-k-group/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class ReverseNodesInKGroup {

    // ListNode предоставляется LeetCode; для локальной компиляции объявлен здесь.
    static class ListNode {
        int val; ListNode next;
        ListNode() {}
        ListNode(int v) { val = v; }
        ListNode(int v, ListNode n) { val = v; next = n; }
    }

    /**
     * Задача: развернуть узлы группами по k; остаток (< k) оставить как есть.
     * Меняются только ссылки. Доп. память O(1).
     *
     * Инсайт: фиктивный узел спереди; на каждой группе находим её k-й узел и узел
     * после группы, разворачиваем группу in-place (зацепив хвост за groupNext),
     * затем переподключаем слева и сдвигаем groupPrev к хвосту группы.
     *
     * Время O(n), дополнительная память O(1).
     */
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode groupPrev = dummy;
        while (true) {
            ListNode kth = groupPrev;
            for (int i = 0; i < k && kth != null; i++) kth = kth.next;
            if (kth == null) break;                 // остаток меньше k — не трогаем
            ListNode groupNext = kth.next;
            ListNode prev = groupNext, curr = groupPrev.next;
            while (curr != groupNext) {             // разворот группы
                ListNode nx = curr.next;
                curr.next = prev;
                prev = curr;
                curr = nx;
            }
            ListNode newTail = groupPrev.next;
            groupPrev.next = prev;                  // новая голова группы
            groupPrev = newTail;                    // хвост — старт следующей
        }
        return dummy.next;
    }
}
