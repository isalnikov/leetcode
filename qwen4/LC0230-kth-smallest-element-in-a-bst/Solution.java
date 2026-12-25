/*
 * Alternative solution by qwen4-multilingual (LeetCode 230. kth-smallest-element-in-a-bst).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76f38532ffeOpfTC4iNepNG1j (LC230 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 230: найти k-й по счёту (1-индексация) минимальный элемент в BST.
// Идея: обход in-order (левое поддерево → узел → правое поддерево) в BST
// даёт значения по возрастанию. Поэтому делаем итеративный обход со стеком:
// сначала спускаемся и кладём в стек весь левый хребет, затем достаем
// вершины, декрементируем k, и когда k станет 0 — ответ готов.
// Сложность: O(h + k) по времени, O(h) по памяти, где h — высота дерева.
class Solution {
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            // Погружаемся в самое левое поддерево (левый хребет)
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            // Извлекаем узел с наименьшим из оставшихся значений
            cur = stack.pop();
            if (--k == 0) {
                return cur.val;
            }
            // Переходим в правое поддерево
            cur = cur.right;
        }
        return -1; // недостижимо по условию задачи
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический итеративный обход in-order со стеком — в BST он выдаёт значения по возрастанию, поэтому просто считаем k-е извлечение.
 * Сложность: O(h + k) время, O(h) память (h — высота дерева, в сбалансированном случае O(log n)).
 * Используется стандартная техника (ин-порядок BST), без подглядываний; рекурсию заменил на явный стек, чтобы не рисковать переполнением стека вызовов.
 */
