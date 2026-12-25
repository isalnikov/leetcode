/*
 * Alternative solution by qwen4-multilingual (LeetCode 206. reverse-linked-list).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77230130ffekaCD3oe2uOOht4 (LC206 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 206: развернуть односвязный список и вернуть новый head.
    //
    // Идея: итеративно «переворачиваем» стрелки. У каждого узла
    // забираем ссылку на следующий, разворачиваем её назад (к prev),
    // затем сдвигаем prev и cur на шаг вперёд.
    //
    // Сложность: время O(n) — по одному проходу;
    //            память O(1) — только два указателя.
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;      // развернутая часть: её голова
        ListNode cur = head;       // текущий узел
        while (cur != null) {
            ListNode next = cur.next; // запоминаем следующего
            cur.next = prev;          // разворачиваем стрелку назад
            prev = cur;               // сдвиг prev
            cur = next;               // сдвиг cur
        }
        return prev;               // prev — новый head
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Использована стандартная итеративная техника разворота списка (классика, не подглядывал — это каноническое решение).
 * Алгоритм: один проход, на каждом шаге указатель `next` следующий, стрелка `cur.next` разворачивается на `prev`.
 * Время — O(n), где n ≤ 5000 узлов; дополнительная память — O(1).
 * Крайние случаи (пустой список, один узел) обрабатываются корректно без особых проверок.
 */
