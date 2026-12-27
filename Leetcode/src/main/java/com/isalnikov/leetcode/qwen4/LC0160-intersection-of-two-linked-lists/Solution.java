/*
 * Alternative solution by qwen4-multilingual (LeetCode 160. intersection-of-two-linked-lists).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77b6bf0cffehTUSS1y2iG8c5g (LC160 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
/*
 * Задача 160 — Пересечение двух односвязных списков.
 * Даны головы двух списков, которые могут пересекаться Y-образом (общие узлы по ссылке).
 * Найти узел пересечения или null, если пересечения нет.
 *
 * Идея двух указателей: пусть a = длина списка A, b = длина списка B, c — длина общей части.
 * Указатель 1 проходит A, затем B; указатель 2 проходит B, затем A.
 * Каждый из них за две проходки идёт a + b + c шагов, поэтому они гарантированно
 * встречаются: либо на узле пересечения, либо оба одновременно приходят в null
 * (если пересечения нет).
 *
 * Сложность: время O(n), память O(1).
 */
class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;
        // Оба указателя стартуют в головах; при достижении конца «перепрыгивают»
        // на голову другого списка — так выравниваются остаточные разницы длин.
        ListNode p = headA, q = headB;
        while (p != q) {
            p = (p == null) ? headB : p.next;
            q = (q == null) ? headA : q.next;
        }
        // Встреча на пересечении или в null (пересечения нет).
        return p;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический «двухуказательный» трюк для выравнивания длин: p идёт A→B, q идёт B→A, и за ≤2 прохода они сближаются на общем суффиксе. Сложность O(n) по времени, O(1) по памяти. Это известная эталонная техника для задачи 160; без подглядываний — стандартное решение.
 */
