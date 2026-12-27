/*
 * Alternative solution by qwen4-multilingual (LeetCode 83. remove-duplicates-sorted-list).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a1756d0ffeMYfXQ06m69NqTV (LC83 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 83: из отсортированного односвязного списка удалить дубликаты,
    // чтобы каждое значение встречалось ровно один раз.
    //
    // Идея (один проход): т.к. список отсортирован, все дубликаты стоят рядом.
    // Идём указателем cur; если cur.next.val == cur.val, то следующий узел —
    // дубликат, просто «перепрыгиваем» его (cur.next = cur.next.next);
    // иначе переходим вперёд (cur = cur.next).
    //
    // Сложность: время O(n), где n — число узлов (один проход);
    // память O(1) — только два указателя, без выделения новых узлов.
    public ListNode deleteDuplicates(ListNode head) {
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.next.val == cur.val) {
                // Дубликат: перескакиваем через следующий узел
                cur.next = cur.next.next;
            } else {
                // Узлы различаются:двигаемся вперёд
                cur = cur.next;
            }
        }
        return head;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: классический однопроходный обход с одним указателем; дубликаты в отсортированном списке всегда стоят рядом, поэтому их достаточно «вырезать» через `cur.next = cur.next.next`.
 * - Сложность: время O(n), память O(1).
 * - Изменил бы только голову (её дубликат убирается тем же прыжком, так как `cur` стартует с `head`).
 * - Никаких подглядываний — стандартный учебный паттерн для отсортированного связного списка.
 */
