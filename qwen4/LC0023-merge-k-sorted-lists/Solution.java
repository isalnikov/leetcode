/*
 * Alternative solution by qwen4-multilingual (LeetCode 23. merge-k-sorted-lists).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a930e52ffe4Phg2xIDFTwYVZ (LC23 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 23: слияние k отсортированных связных списков в один отсортированный.
//
// Идея с приоритетной очередью (мин-куча):
// храним в куче «головы» всех k списков; на каждом шаге достаём узел
// с минимальным значением (корень кучи) и клаDEM в кучу его следующего.
// В куче всегда <= k элементов, так что каждый из N узлов извлекается
// за O(log k) — итог O(N log k), где N — суммарное число узлов.
//
// Сложность: время O(N log k), память O(k).
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        // Пустой/некорректный ввод -> пустой результат.
        if (lists == null || lists.length == 0) return null;

        // Компаратор по значению узла; null в куче не добавляем.
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode head : lists) {
            if (head != null) pq.offer(head);
        }

        // Виртуальная голова упрощает сборку результата.
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (!pq.isEmpty()) {
            // Минимальный текущий узел — он и должен следовать дальше.
            ListNode node = pq.poll();
            tail.next = node;
            tail = node;
            if (node.next != null) pq.offer(node.next);
        }

        tail.next = null;
        return dummy.next;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: мин-куча (`PriorityQueue`) из голов списков; на каждом шаге извлекаем минимум и добавляем его следующего — классический метод «heap merge».
 * - Сложность: время O(N log k), где N — все узлы (≤10⁴), память O(k).
 * - Known technique: стандартное решение задачи LeetCode 23; без подглядываний к коду, типовой паттерн.
 */
