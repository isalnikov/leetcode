/*
 * Alternative solution by qwen4-multilingual (LeetCode 203. remove-linked-list-elements).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d772e201bffeHT0rgsYf0d6FuT (LC203 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public ListNode removeElements(ListNode head, int val) {
        // Задача: удалить из односвязного списка все узлы, равные val.
        // Идея с фиктивным узлом (dummy): ставим перед head, чтобы
        // удаление головных узлов (в т.ч. всех узлов подряд) не требовало
        // особых случаев — у любого удаляемого узла всегда есть предок.
        ListNode dummy = new ListNode(0, head);
        ListNode cur = dummy;
        // Обходим список; при совпадении значения «вырезаем» узел,
        // не сдвигая cur — тогда следующий узел тоже будет проверен.
        while (cur.next != null) {
            if (cur.next.val == val) {
                cur.next = cur.next.next; // разъединяем удаляемый узел
            } else {
                cur = cur.next;
            }
        }
        // Сложность: время O(n), память O(1) — только два указателя.
        return dummy.next;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме:
 * - Классический приём с фиктивным узлом (dummy) перед head — стандартная техника для задач на удаление/вставку в начало связного списка.
 * - Один проход, узлы с val просто разъединяются; возврат `dummy.next`.
 * - Сложность: O(n) по времени, O(1) по памяти.
 * - Ничего не подглядывал — это базовоеknown-решение задачи LeetCode 203.
 */
