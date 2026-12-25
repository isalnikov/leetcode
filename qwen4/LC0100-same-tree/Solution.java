/*
 * Alternative solution by qwen4-multilingual (LeetCode 100. same-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7890be5efferbgpzGi5ehsWbi (LC100 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 100: "Same Tree" (Личко на LeetCode).
// Даны корни двух бинарных деревьев p и q.
// Вернуть true, если деревья идентичны (совпадает и структура, и значения).
//
// Идея рекурсии: два дерева одинаковы, если
//   1) оба пустые → true;
//   2) ровно один пуст → false;
//   3) значения корней различаются → false;
//   4) иначе рекурсивно сравниваем левые и правые поддеревья.
//
// Сложность: время O(n) — каждое из n узлов посещается один раз;
//            память O(n) в худшем случае (вырожденное дерево) для стека рекурсии,
//            O(log n) для сбалансированного.

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // Случай 1: оба узла отсутствуют — поддеревья идентичны.
        if (p == null && q == null) return true;
        // Случай 2: присутствует только один узел — структуры не совпадают.
        if (p == null || q == null) return false;
        // Случай 3: значения не совпадают.
        if (p.val != q.val) return false;
        // Случай 4: рекурсивно сравниваем левые и правые поддеревья.
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классическая рекурсия — сравнение корней и рекурсивная проверка обоих поддеревьев с тремя базовыми случаями (оба null, один null, разные значения).
 * - Сложность: время O(n), память O(h) (h — высота дерева: log n у сбалансированного, до n у вырожденного).
 * - Использована известная техника (структурное сравнение деревьев), без подглядываний — это каноничное решение, ничего изобретать не нужно.
 */
