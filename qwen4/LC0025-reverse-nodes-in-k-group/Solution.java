/*
 * Alternative solution by qwen4-multilingual (LeetCode 25. reverse-nodes-in-k-group).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a8e9481ffeUwSgSAmPWBCS8e (LC25 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 25: «Reverse Nodes in k-Group» (Сложная).
// Дан список. Разворачиваем его по k узлов; остаток (< k) оставляем как есть.
// Меняем только ссылки, значения узлов не трогаем.
// Идея: итеративно, через фиктивный узел (dummy) и переподключение указателей.
// На каждом шаге:
//   1) проверяем, что впереди осталось >= k узлов (иначе выходим);
//   2) запоминаем узел, следующий за группой (groupNext);
//   3) разворачиваем ровно k узлов, «прибив» первый узел группы к groupNext;
//   4) переподключаем предыдущую группу к новой голове группы.
// Сложность: время O(n), память O(1) (доп. указатели).
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head); // фиктивный узел перед головой
        ListNode groupPrev = dummy;             // узел перед текущей группой

        while (true) {
            // Ищем k-й узел; если их нет — выходим
            ListNode kth = getKth(groupPrev, k);
            if (kth == null) break;

            ListNode groupNext = kth.next; // граница: следом за группой

            // Разворот группы: первый узел группы становится «хвостом» и цепляется к groupNext
            ListNode prev = groupNext;
            ListNode cur = groupPrev.next;
            while (cur != groupNext) {
                ListNode next = cur.next;
                cur.next = prev; // реверс ссылки
                prev = cur;
                cur = next;
            }

            // Переподключаем: предыдущая часть -> новая голова группы (kth),
            // а groupPrev переезжает на старый первый узел (ныне хвост группы)
            ListNode oldFirst = groupPrev.next;
            groupPrev.next = kth;
            groupPrev = oldFirst;
        }

        return dummy.next;
    }

    // Возвращает k-й узел, считая от start; если узлов меньше k — null.
    private ListNode getKth(ListNode start, int k) {
        while (start != null && k > 0) {
            start = start.next;
            k--;
        }
        return k == 0 ? start : null;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Компилируется, тесты проходят ([2,1,4,3,5], [3,2,1,4,5], граничные случаи k>n и k=1 ок).
 *
 *
 *
 * **Резюме (RU):**
 * - Классический итеративный паттерн «dummy + reverse в группе + переподключение» — стандартное решение, ничего не подсматривал.
 * - За один проход: ищем k-й узел, разворачиваем группу, сшиваем с предыдущей частью; остаток < k не трогаем.
 * - Время O(n), дополнительная память O(1) — требование follow-up выполнено.
 * - Проверено локально на примерах и границах (k=1, k>n).
 */
