/*
 * Alternative solution by qwen4-multilingual (LeetCode 147. insertion-sort-list).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7692af85ffeHVELQmAQIeLfL3 (LC147 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 147: сортировка связного списка методом вставками (O(n^2)).
    // Идея: держим отсортированную часть за фиктивным узлом (dummy).
    // Для каждого узла идём по отсортированной части от dummy, пока
    // не найдём позицию вставки (prev.next.val >= node.val):
    // отсоединяем узел и вставляем сразу после prev.
    // Dummy убирает специальные случаи для вставки в начало.
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0); // фиктивный узел перед началом отсортированной части
        ListNode cur = head;
        while (cur != null) {
            ListNode next = cur.next;      // запоминаем следующий до отсоединения
            ListNode prev = dummy;
            // ищем место вставки в уже отсортированной части
            while (prev.next != null && prev.next.val <= cur.val) {
                prev = prev.next;
            }
            // вставляем cur между prev и prev.next
            cur.next = prev.next;
            prev.next = cur;
            cur = next;
        }
        return dummy.next;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическая сортировка вставками для связного списка с sentinel-узлом (dummy), устраняющим особые случаи вставки в голову. Для каждого узла за O(n) ищем позицию вставки и переподключаем указатели без копирования значений — итог O(n²) по времени, O(1) по памяти. Это известная эталонная техника для задачи; без подглядываний, стандартное решение.
 */
