/*
 * Alternative solution by qwen4-multilingual (LeetCode 61. rotate-list).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a3b7dc9ffeBjwAKMnxK0HJG5 (LC61 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        // Задача 61: повернуть односвязный список вправо на k позиций.
        // Идея: длинный список — это кольцо. Обойдя его, узнаём длину n,
        // берём k %= n (вращение на n раз — это исходный список),
        // замыкаем хвост в цикл и разрезаем кольцо в (n - k)-м узле:
        // его следующий узел станет новой головой.
        if (head == null || head.next == null || k == 0) return head;

        // 1) длина + ссылка на хвост
        int n = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            n++;
        }

        // 2) лишние вращения отбрасываем
        k %= n;
        if (k == 0) return head;

        // 3) делаем список циклическим
        tail.next = head;

        // 4) ищем узел перед новой головой: (n - k)-й от головы
        ListNode newTail = head;
        for (int i = 1; i < n - k; i++) {
            newTail = newTail.next;
        }

        // 5) разрезаем кольцо
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: два прохода — считаем длину n и находим хвост, затем `k %= n`, замыкаем список в кольцо и разрывают его на (n−k)-м узле.
 * - Сложность: время O(n), память O(1) — оптимально, один-два прохода без доп. структур.
 * -_edge cases_: пустой список, один узел, `k % n == 0` — возвращаем как есть.
 * - Teknik: классический приём «кольца» для поворота связного списка; ничего не подсматривал, стандартное известное решение.
 */
