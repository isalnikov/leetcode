/*
 * Alternative solution by qwen4-multilingual (LeetCode 143. reorder-list).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d783330acffek7fRJ57YVGx7yz (LC143 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public void reorderList(ListNode head) {
        // Задача 143: переставить список L0→L1→…→Ln в L0→Ln→L1→Ln-1→…
        // Меняем только ссылки между узлами, значения не трогаем.
        //
        // Идея (O(n), O(1)):
        // 1) Находим середину медленным/быстрым указателями (fast дойдёт в 2 раза быстрее).
        // 2) Переворачиваем вторую половину (итеративно, за O(n)).
        // 3) Потемпорно склеиваем первую половину (L0..) с перевёрнутой второй (Ln..):
        //    чередуем узлы: первый ← первый второй, первый+1 ← второй+1 и т.д.
        //    В чётном случае конец первой половины совпадает с серединой,
        //    поэтому обрываем после первого узла — иначе возможна петля.
        if (head == null || head.next == null) return;

        // 1) Середина: slow встанет на конец первой половины
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2) Разрезаем и переворачиваем вторую половину
        ListNode second = slow.next;
        slow.next = null; // обрываем список, иначе после переворота получится цикл
        ListNode prev = null;
        while (second != null) {
            ListNode next = second.next;
            second.next = prev;
            prev = second;
            second = next;
        }

        // 3) Слияние двух половин поочерёдно: L0→Ln→L1→Ln-1→…
        ListNode first = head;
        ListNode cur = prev; // начало второй (перевёрнутой) половины = Ln
        while (cur != null) {
            ListNode fNext = first.next;
            ListNode cNext = cur.next;
            first.next = cur;
            cur.next = fNext;
            first = fNext;
            cur = cNext;
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (по-русски):**
 * - Классический трёхшаговый приём: поиск середины двумя указателями → итеративный разворот второй половины → поочерёдное слияние.
 * - Сложность: время O(n), память O(1) — ровно как требуется, без хитростей с массивом узлов.
 * - Ключевая тонкость: разрыв списка после середины (`slow.next = null`), иначе разворот создаст цикл.
 * - Technique known — стандартное решение задачи; подглядываний в дискуссию не было.
 */
