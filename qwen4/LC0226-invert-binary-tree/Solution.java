/*
 * Alternative solution by qwen4-multilingual (LeetCode 226. invert-binary-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76fb49fdffe8Tm3XVbf13dfXg (LC226 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
/*
 * Задача 226: «Переворот бинарного дерева» (Easy).
 *
 * Идея: перевёрнутое дерево — это то же дерево, где у каждого
 * узла поменяны местами левый и правый потомки. Рекурсивно
 * меняем потомки в корне, затем рекурсивно переворачиваем
 * левое и правое поддерево (по сути — обход в ширину/глубину
 * с обменом на каждом узле).
 *
 * Сложность: время O(n) — каждый узел посещаем один раз;
 * память O(h) — глубина рекурсии (h — высота дерева, до 100).
 */
class Solution {
    public TreeNode invertTree(TreeNode root) {
        // Базовый случай: пустое дерево переворачивать нечего
        if (root == null) return null;

        // Меняем потомки местами (одновременный обмен через временную переменную)
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        // Рекурсивно переворачиваем поддерева
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Подход: классическая рекурсия — на каждом узле меняем `left`/`right` местами и рекурсивно вызываем себя для обоих поддеревьев; пустой узел — базовый случай.
 * - Сложность: время O(n), память O(h) на стек рекурсии (для 100 узлов — пренебрежимо).
 * - Technique: стандартный известный приём для этой задачи (инверсия «на месте» через обмен указателей), без подглядываний — тривиальный рекурсивный паттерн.
 */
