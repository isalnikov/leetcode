/*
 * Alternative solution by qwen4-multilingual (LeetCode 86. partition-list).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a0ca8b7ffeQRmWxjT0Dp71Dd (LC86 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 86: Partition List — переставить узлы списка так, чтобы
// все узлы со значением < x шли до узлов с значением >= x,
// сохраняя относительный порядок внутри каждой части.
//
// Идея: строим два вспомогательных списка (два «бойлера»: меньше x
// и больше/равно x), дописываем туда узлы в исходном порядке,
// затем склеиваем: хвост первого списка указываем на голову второго.
//
// Время: O(n), один проход. Память: O(1) — переиспользуем существующие узлы.
class Solution {
    public ListNode partition(ListNode head, int x) {
        // Два фиктивных узла-головы для результатов
        ListNode lessDummy = new ListNode(0);
        ListNode greaterDummy = new ListNode(0);
        ListNode less = lessDummy;
        ListNode greater = greaterDummy;

        ListNode cur = head;
        while (cur != null) {
            if (cur.val < x) {
                less.next = cur;   // дописываем в «меньше»
                less = less.next;
            } else {
                greater.next = cur; // дописываем в «>= x»
                greater = greater.next;
            }
            cur = cur.next;
        }

        greater.next = null; // закрываем второй список
        less.next = greaterDummy.next; // склеиваем: меньше -> больше/равно

        return lessDummy.next;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: два фиктивных узла (dummy) — в один собираем узлы `< x`, в другой `>= x`, затем склеиваем, обнулив хвост второго.
 * - Сложность: время O(n) — один проход; память O(1) — только переиспользуем узлы, без новых.
 * - Относительный порядок сохраняется автоматически, так как узлы дописываются в порядке обхода.
 * - Это классический приём с двумя dummy-головами; не подглядывал, стандартная техника для задач на перестановку связного списка.
 */
