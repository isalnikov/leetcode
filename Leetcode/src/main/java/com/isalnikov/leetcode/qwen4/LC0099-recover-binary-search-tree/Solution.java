/*
 * Alternative solution by qwen4-multilingual (LeetCode 99. recover-binary-search-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78925873ffeJJG0y75r41cwsa (LC99 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 99: в BST поменяли местами два узла — вернуть дерево,
    // не меняя его структуру (меняем только значения).
    //
    // Идея: обход в порядке (inorder) исправного BST даёт отсортированную
    // последовательность. Перестановка двух узлов нарушает порядок
    // максимум в двух местах:
    //  - первое нарушение prev > cur: x — «слишком большой» (правее, чем должен быть);
    //  - последнее нарушение prev > cur: y — «слишком маленький» (если узлы
    //    стояли рядом, первое и последнее совпадают — тогда x это prev, а y это cur).
    //    Общее правило: x = первый prev, y = последний cur.
    //
    // Итеративный inorder со стеком: O(n) время, O(h) память (h — высота дерева).
    public void recoverTree(TreeNode root) {
        TreeNode first = null, last = null;   // кандидаты на перестановку
        TreeNode prev = null;
        TreeNode cur = root;
        java.util.Deque<TreeNode> stack = new java.util.ArrayDeque<>();

        while (cur != null || !stack.isEmpty()) {
            // спускаемся в левое поддерево
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            if (prev != null) {
                if (prev.val > cur.val) {
                    if (first == null) first = prev; // первое нарушение
                    last = cur;                      // запоминаем последнее
                }
            }
            prev = cur;
            cur = cur.right;
        }

        // меняем только значения, структура дерева не трогается
        if (first != null && last != null) {
            int tmp = first.val;
            first.val = last.val;
            last.val = tmp;
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: итеративный inorder-обход со стеком; ищем два нарушения порядка (первый `prev` и последний `cur`) и меняем их значения местами.
 * - Сложность: время O(n), память O(h) — стек спуска по высоте, не по всем узлам.
 * -Technique: классическое решение задачи LeetCode 99 (известный паттерн «two misplaced elements in sorted traversal»); без подсказок, стандартный алгоритм.
 * - Крайний случай соседних переставленных узлов учтён: первое и последнее нарушения совпадают, `last = cur` даёт верную пару.
 */
