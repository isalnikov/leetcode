/*
 * Alternative solution by qwen4-multilingual (LeetCode 250. same-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76cfc74dffegYtZIMqkBoU4uM (LC250 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: проверить, идентичны ли два бинарных дерева (структура И значения узлов).
    // Идея рекурсии: деревья совпадают, если корни равны и левые с правыми
    // поддеревами совпадают рекурсивно. Null'ы сравниваются с null'ами.
    // Сложность: время O(n) — каждый узел посещается один раз;
    // память O(h) на стек рекурсии, h — высота дерева (до 100 узлов).
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // Оба пусты — деревья идентичны.
        if (p == null && q == null) return true;
        // Один пуст, другой нет — не идентичны.
        if (p == null || q == null) return false;
        // Значения корней различаются — не идентичны.
        if (p.val != q.val) return false;
        // Рекурсивно проверяем левые и правые поддерева.
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическая рекурсия — сравнение значений корней и рекурсивная проверка левых/правых поддеревьев; ранний выход при первом расхождении.
 * Сложность: время O(n), память O(h) на стек рекурсии.
 * Это стандартный известный приём для задачи "Same Tree" (LeetCode 100) — без подглядываний, базовый шаблон.
 */
