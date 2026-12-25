/*
 * Alternative solution by qwen4-multilingual (LeetCode 19. remove-nth-node-from-end).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a977165ffeD3jJCoQSdaQF1i (LC19 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // Задача: удалить n-й узел с конца односвязного списка, за один проход.
        // Идея двух указателей: ставим фиктивный узел (dummy) перед head,
        // чтобы случай удаления первого узла (n == длина) не был особым.
        // fast сдвигаем на n шагов вперёд, затем оба — до конца;
        // когда fast достигнет хвоста, slow будет стоять перед удаляемым узлом.
        ListNode dummy = new ListNode(0, head);
        ListNode fast = head, slow = dummy;
        for (int i = 0; i < n; i++) fast = fast.next;
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next; // переприсваиваем ссылки — узел выпадает
        return dummy.next;          // head мог измениться, возвращаем через dummy
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический приём «два указателя с зазором n» (fast/slow) + фиктивный узел-предшественник, что убирает/Branch частный случай удаления головы. Один проход по списку, память O(1). Teknika известная (стандартная из LeetCode 19), без подглядываний — решал по памяти.
 */
