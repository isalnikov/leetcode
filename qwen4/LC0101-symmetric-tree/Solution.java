/*
 * Alternative solution by qwen4-multilingual (LeetCode 101. symmetric-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d788ea356ffexxYuUDfM3L73Lj (LC101 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 101: проверить, является ли бинарное дерево симметричным
    // (зеркальным относительно своего корня).
    //
    // Идея: дерево симметрично, если левое и правое поддеревья — зеркала.
    // Рекурсивно сравниваем: a.left <-> b.right и a.right <-> b.left.
    //
    // Сложность: время O(n) — каждый узел посещается один раз,
    // память O(h) — глубина рекурсии (h <= 1000).
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        return mirror(root.left, root.right);
    }

    // Зеркальная проверка двух поддеревьев
    private boolean mirror(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;  // оба пусты — симметричны
        if (a == null || b == null) return false; // один пуст — асимметрия
        if (a.val != b.val) return false;         // значения различаются
        // внешний с внешним, внутренний с внутренним
        return mirror(a.left, b.right) && mirror(a.right, b.left);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Классический рекурсивный подход: сравниваем левое и правое поддеревья как зеркала (внешние листья с внешними, внутренние с внутренними).
 * - Alternatively, итеративный обход через очереди — но рекурсия здесь эквивалентна по сложности и короче.
 * - Сложность: время O(n), память O(h) на стек рекурсии (в худшем случае O(n) для выродившегося дерева).
 * - Приёмwell-known, не подглядывал — стандартная задача на симметрию деревьев.
 */
