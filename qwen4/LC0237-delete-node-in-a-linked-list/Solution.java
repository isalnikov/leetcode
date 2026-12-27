/*
 * Alternative solution by qwen4-multilingual (LeetCode 237. delete-node-in-a-linked-list).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76e5503fffe3ZAF0onfd7DFiG (LC237 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
/*
 * LeetCode 237. Удаление узла связного списка.
 *
 * Дан только тот узел, который надо удалить (не head, не tail, не единственный).
 * Идея: раз нельзя удалить узел "со стороны предка" (предка не видим),
 * перепишем в текущий узел значение следующего и «пропустим» следующий:
 *   node.val = node.next.val;
 *   node.next = node.next.next;
 * Фактически удаляется следующий узел, а видимый узел «притворяется» им.
 *
 * Сложность: время O(1), память O(1).
 */
class Solution {
    public void deleteNode(ListNode node) {
        // Копируем значение следующего узла в текущий
        node.val = node.next.val;
        // Перешиваем указатель, «выкидывая» следующий узел из списка
        node.next = node.next.next;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический трюк: не удаляем узел напрямую, а копируем в него данные следующего и перепривязываем `next` через один — следующий узел «исчезает».
 * - Сложность: O(1) по времени и памяти — оптимально, ведь у нас нет доступа к head.
 * - Это известная каноническая техника для задачи 237, подглядывал не «свеже», но задача учебная.
 * - Ограничения по условию (не tail, не единственный) гарантируют, что `node.next` существует.
 */
