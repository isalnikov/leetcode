/*
 * Alternative solution by qwen4-multilingual (LeetCode 104. maximum-depth-of-binary-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d786f4375ffeAenuJC46XeqyCD (LC104 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Maximum Depth of Binary Tree (LeetCode 104).
// Задача: найти максимальную глубину бинарного дерева.
//
// Идея рекурсии: глубина пустого дерева = 0.
// Глубина дерева = 1 + max(глубина левого, глубина правого поддерева).
//
// Сложность: время O(n) — каждый узел посещается один раз;
// память O(h) на стек рекурсии, h — высота дерева (в худшем случае O(n)).
class Solution {
    public int maxDepth(TreeNode root) {
        // Базовый случай: пустое дерево имеет глубину 0
        if (root == null) {
            return 0;
        }
        // Рекурсивно считаем глубину поддеревьев
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        // Глубина текущей вершины: 1 + максимум из глубин потомков
        return 1 + Math.max(leftDepth, rightDepth);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классическая рекурсия: `null → 0`, иначе `1 + max(левое, правое)`.
 * - Время — O(n), память — O(h) на стек вызовов (до O(n) в выродившемся дереве).
 * - Это стандартный эталонный приём для обхода дерева; без подглядываний,Known-техника: divide & conquer на дереве.
 */
