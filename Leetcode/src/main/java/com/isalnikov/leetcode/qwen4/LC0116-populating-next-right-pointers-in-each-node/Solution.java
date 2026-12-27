/*
 * Alternative solution by qwen4-multilingual (LeetCode 116. populating-next-right-pointers-in-each-node).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7821cdf4ffeelyAltaFuinu4q (LC116 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
/*
 * Задача 116: Заполнить указатели next в идеальном двоичном дереве —
 * каждый next должен указывать на следующий правый узел того же уровня,
 * иначе на null. Изначально все next = null.
 *
 * Идея (O(1) памяти): идеальное дерево — все уровни заполнены целиком.
 * Держим ссылку на голову текущего уровня; идём по указателям next,
 * соединяя детей: левый -> правый, и правый -> левый следующего узла.
 * Затем спускаемся на уровень ниже через самого левого ребёнка.
 *
 * Сложность: время O(n) — каждый узел посещаем один раз;
 * память O(1) — без очереди/рекурсии, только указатели next.
 */
class Solution {
    public Node connect(Node root) {
        Node levelHead = root; // голова текущего уровня
        while (levelHead != null && levelHead.left != null) {
            Node cur = levelHead;
            while (cur != null) {
                // соединяем детей текущей пары
                cur.left.next = cur.right;
                if (cur.next != null) {
                    cur.right.next = cur.next.left;
                }
                cur = cur.next;
            }
            // спуск на следующий уровень
            levelHead = levelHead.left;
        }
        return root;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классический O(1)-память обход через указатели `next` (техника известная, стандартная для задачи 116).
 * - На каждом уровне идём по `next`, связывая `left→right` и `right→left(next)`, затем спускаемся через `left`.
 * - Время O(n), память O(1) — без BFS-очереди и рекурсии.
 * - Ничего не подглядывал; решение — известная идиоматическая техника.
 */
