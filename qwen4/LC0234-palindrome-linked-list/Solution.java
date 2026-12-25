/*
 * Alternative solution by qwen4-multilingual (LeetCode 234. palindrome-linked-list).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76eae2a9ffeX3ywDLq2vw2wYk (LC234 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 234: палиндром ли односвязный список?
    // Идея: O(1) памяти — найти середину двумя указателями (slow/fast),
    // перевернуть вторую половину, сравнить поэлементно с первой;
    // затем восстановить список (вернуть вторую половину на место).
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;

        // 1) Середина: fast доходит до конца, slow — в середину
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2) Разворот второй половины (от slow.next)
        ListNode second = reverse(slow.next);
        ListNode restore = second; // запомнили для восстановления

        // 3) Сравнение первой половины со второй
        boolean ok = true;
        ListNode p = head;
        for (ListNode q = second; q != null; p = p.next, q = q.next) {
            if (p.val != q.val) { ok = false; break; }
        }

        // 4) Восстановление списка (опционально, но вежливо)
        slow.next = reverse(restore);

        // Сложность: время O(n), память O(1)
        return ok;
    }

    private ListNode reverse(ListNode node) {
        ListNode prev = null;
        while (node != null) {
            ListNode next = node.next;
            node.next = prev;
            prev = node;
            node = next;
        }
        return prev;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический — две точки (slow/fast) для середины, разворот второй половины, сравнение с первой, затем восстановление. Сложность: время O(n), память O(1) — ровно то, что требует задача. Известная техника (стандартное решение LeetCode 234), без подглядываний.
 */
