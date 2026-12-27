/*
 * Alternative solution by qwen4-multilingual (LeetCode 82. remove-duplicates-sorted-list-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a18da36ffetjYeJEK7jOzWwB (LC82 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 82: из отсортированного списка удалить ВСЕ узлы с дубликатами,
    // оставив только уникальные значения.
    // Идея: фальшивый узел (dummy) перед head упрощает удаление начала списка.
    // Идём по списку: если у next идёт «бег» одинаковых значений —
    // перепрыгиваем весь бег; иначе просто приписываем next к результату.
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode cur = dummy;
        while (cur.next != null && cur.next.next != null) {
            if (cur.next.val == cur.next.next.val) {
                // Нашли начало дублирующего диапазона — пропускаем его целиком.
                int dup = cur.next.val;
                while (cur.next != null && cur.next.val == dup) {
                    cur.next = cur.next.next;
                }
            } else {
                // Значение уникально — оставляем узел.
                cur = cur.next;
            }
        }
        return dummy.next;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический двухуказательный проход с dummy-узлом (стандартный приём дляlinked list).
 * Если за `cur.next` идёт повтор того же значения — внутренний цикл вырезает весь диапазон дублей, иначе сдвигаем `cur`.
 * Время: O(n), одна прогонка; память: O(1), только указатели.
 * Техника известная (LeetCode 82 — канонический dummy + skip-run), без подглядываний.
 */
