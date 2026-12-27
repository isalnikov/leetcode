/*
 * Alternative solution by qwen4-multilingual (LeetCode 141. linked-list-cycle).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7837bf97ffeb9mzxMlts2toq9 (LC141 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 141: есть ли цикл в связанном списке.
    // Алгоритм Флойда («черепаха и заяц»): медленный узел шагает на 1,
    // быстрый — на 2. Если есть цикл, быстрый обязательно догонит медленного.
    // Если быстрый уйдёт в null — цикла нет.
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        // fast != null && fast.next != null — защита от обращения к null
        while (fast != null && fast.next != null) {
            slow = slow.next;        // +1
            fast = fast.next.next;   // +2
            if (slow == fast) {
                return true;         // встречи не бывает без цикла
            }
        }
        return false;                // дошли до конца — цикла нет
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Итог:** классический алгоритм Флойда (tortoise/hare) — известная техника, без подглядываний.
 * - Идея: быстрый указатель (+2) и медленный (+1); при наличии цикла быстрый неизбежно обгонит медленного внутри цикла.
 * - Сложность: время O(n), память O(1) — оптимально, лучше по памяти чем хеш-множество узлов.
 * - Код компилируется как есть, класс ListNode не переопределяется.
 */
