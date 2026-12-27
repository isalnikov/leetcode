/*
 * Alternative solution by qwen4-multilingual (LeetCode 24. swap-nodes-in-pairs).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a908009ffeGBjuqYeLff2UlI (LC24 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public ListNode swapPairs(ListNode head) {
        // Задача 24: поменять местами узлы попарно, меняя только ссылки (не значения).
        // Идея: фиктивная вершина (dummy) перед головой упрощает обработу первого звена;
        // на каждом шаге переподвязываем тройку a -> b -> c так: b -> a -> c.
        // Сложность: время O(n), память O(1) — итеративный обход с перестановкой указателей.
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {
            ListNode a = prev.next;      // первый узел пары
            ListNode b = a.next;         // второй узел пары
            // разрываем пару и переподвязываем: b -> a, a -> b.next
            a.next = b.next;
            b.next = a;
            prev.next = b;
            prev = a;                    // a станет хвостом обработанной части
        }

        return dummy.next;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Подход: итеративная перестановка ссылок через фиктивную вершину (dummy), на каждом шаге разворачиваем пару `a -> b` в `b -> a` и сдвигаем `prev` на `a`.
 * - Сложность: время O(n), дополнительная память O(1).
 * - Значения узлов не трогаем — только указатели, как и требуется.
 * - Методwell-известный (стандартный паттерн "pair swap with dummy"); без подглядываний.
 */
