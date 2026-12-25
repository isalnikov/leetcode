/*
 * Alternative solution by qwen4-multilingual (LeetCode 92. reverse-linked-list-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78b53953ffePdDiQ9eaHhdZlS (LC92 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 92: развернуть список от позиции left до right (нумерация с 1)
    // одним проходом.
    //
    // Идея: мнимый узел (dummy) перед head упрощает caso с left == 1.
    // Спускаемся до узла перед левым краем (left - 1 шагов), затем три
    // указателя (pre, cur, next) поочерёдно «перешиваем» сегмент:
    // каждый следующий узел вставляется сразу после pre — так сегмент
    // переворачивается на месте за O(right - left + 1) без доп. памяти.
    //
    // Сложность: время O(n), память O(1).
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0, head);
        ListNode pre = dummy;
        // Поднимаемся к узлу перед левым краем реверса
        for (int i = 1; i < left; i++) {
            pre = pre.next;
        }
        ListNode cur = pre.next;
        // Реверс сегмента: вставляем cur сразу после pre
        for (int i = left; i < right; i++) {
            ListNode next = cur.next;
            cur.next = next.next;
            next.next = pre.next;
            pre.next = next;
        }
        return dummy.next;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический инплейс-реверс сегмента «вставкой» узла после префикса — приём из лекции «Advanced List Problems» (мастер-шаблон реверса подотрезка). Dummy-узел убирает специальную обработку `left == 1`.
 * Сложность: время O(n), дополнительная память O(1), ровно один проход по списку.
 * Известный приём, без подглядываний — стандартный паттерн для задачи 92.
 */
