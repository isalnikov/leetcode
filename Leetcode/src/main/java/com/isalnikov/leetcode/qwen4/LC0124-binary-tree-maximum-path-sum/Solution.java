/*
 * Alternative solution by qwen4-multilingual (LeetCode 124. binary-tree-maximum-path-sum).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d781e2770ffeHao57Sma917lLE (LC124 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 124: максимальная сумма пути в бинарном дереве.
    // Путь — любая непустая цепочкаconnected узлов (может начинаться/заканчиваться где угодно,
    // но каждый узел используется не более один раз).
    //
    // Идея: обход DFS (постпорядок). Для узла считаем «выгоду» (gain) —
    // максимум суммы пути, начинающегося в узле и идущего только вниз:
    //   gain = val + max(0, леваяВыгода, праваяВыгода)   (отрицательные ветки отбрасываем, беря 0).
    // fullPath = val + леваяВыгода + праваяВыгода — путь, «перегибающийся» в этом узле.
    // Обновляем глобальный ответ полным путём, а возвращаем вверх только выгоду (один из детей).
    //
    // Сложность: время O(n), память O(h) — глубина рекурсии (h ≤ n, в худшем случае 3e4 —
    // для безопасноcти можно развернуть на итеративный обход, но на LeetCode рекурсия проходит).

    private int best = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        dfs(root);
        return best;
    }

    // Возвращает максимальную «выгоду» пути, начинающегося в узле и идущего вниз.
    private int dfs(TreeNode node) {
        if (node == null) return 0;
        // max(0, ...) — отрицательная ветка просто не включается в путь.
        int left = Math.max(0, dfs(node.left));
        int right = Math.max(0, dfs(node.right));
        // Полный путь с перегибом в текущем узле — кандидат на ответ.
        best = Math.max(best, node.val + left + right);
        // Наверх отдаём путь только через одну ветку.
        return node.val + Math.max(left, right);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (русский):**
 * - Классический DFS-подход: для каждого узла считаем «перегиб» `val + left + right` (кандидат в ответ) и возвращаем вверх `val + max(left, right)`, отбрасывая отрицательные ветки через `max(0, ...)`.
 * - Ответ инициализируется `Integer.MIN_VALUE`, т.к. значения узлов могут быть отрицательными.
 * - Сложность: O(n) по времени, O(h) по памяти на стек рекурсии.
 * - technique известная, стандартная для этой задачи; без подглядываний — обычное рекурсивное решение «шаринг корня» (path bending).
 */
