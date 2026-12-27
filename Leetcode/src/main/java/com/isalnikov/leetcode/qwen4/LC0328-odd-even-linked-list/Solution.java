/*
 * Alternative solution by qwen4-multilingual (LeetCode 328. odd-even-linked-list).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56f705fcffeNmZr2x096FtZmC (LC328 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// LeetCode 328. Чётный/нечётный связный список (Odd Even Linked List).
// Задача: сгруппировать все узлы с нечётными позициями (1-я, 3-я, 5-я...)
// в начало, затем все узлы с чётными позициями, сохраняя относительный порядок.
// In-place, O(1) памяти.
class Solution {
    public ListNode oddEvenList(ListNode head) {
        // Идея двух указателей (перепривязка ссылок):
        // идём двумя цепочками одновременно — нечётной (odd) и чётной (even).
        // На каждом шаге отрезаем следующий чётный узел от нечётной цепочки
        // и приделываем его к концу чётной; симметрично для следующего нечётного.
        // Так за один проход список расщепляется на две части, которые потом
        // склеиваются: хвост нечётной цепочки -> начало чётной (evenHead).
        if (head == null || head.next == null) return head;

        ListNode odd = head;            // указатель по нечётной цепочке
        ListNode even = head.next;      // указатель по чётной цепочке
        ListNode evenHead = even;       // Remember начало чётной части

        while (even != null && even.next != null) {
            odd.next = even.next;       // нечётный забирает следующий за чётным
            odd = odd.next;             // продвигаем нечётную цепочку
            even.next = odd.next;       // чётный забирает следующий за нечётным
            even = even.next;           // продвигаем чётную цепочку
        }

        odd.next = evenHead;            // склеиваем: нечётные -> чётные
        return head;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: два указателя (odd/even), которые за один проход перепривязывают ссылки, расщепляя список на нечётную и чётную цепочки, затем склейка хвоста нечётной части с beginning чётной.
 * - Сложность: время O(n) — один проход; память O(1) — только указатели.
 * - Граничные случаи: `null` и список из одного узла обрабатываются ранним возвратом.
 * - Техника известная (стандартный «разделение чёт/нечёт» для связных списков), без подглядываний — классическое решение задачи 328.
 */
