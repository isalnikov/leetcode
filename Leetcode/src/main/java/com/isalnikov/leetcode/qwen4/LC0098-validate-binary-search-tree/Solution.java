/*
 * Alternative solution by qwen4-multilingual (LeetCode 98. validate-binary-search-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7893f768ffe0DDMXYPo0RQl4t (LC98 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: проверить, является ли бинарное дерево деревом поиска (BST).
    //BST: для каждого узла все значения в левом поддереве строго меньше,
    // в правом — строго больше (и рекурсивно для обоих поддеревьев).
    //
    // Идея (границы): спускаемся по дереву, передавая диапазон допустимых
    // значений (min, max).Leaf-узел валиден, если min < значение < max.
    // Для левого потомка верхняя граница = значение узла,
    // для правого — нижняя граница = значение узла.
    // Long.MIN_VALUE / Long.MAX_VALUE — чтобы не переполниться,
    // когда значение узла равно Integer.MIN_VALUE или Integer.MAX_VALUE.
    //
    // Сложность: O(n) по времени (каждый узел ровно один раз),
    // O(h) по памяти (глубина рекурсии; h ~ n, но обычно ~log n).

    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {
        if (node == null) return true;
        // Строгое сравнение: равные значения в BST недопустимы.
        if (node.val <= min || node.val >= max) return false;
        return validate(node.left, min, node.val)
            && validate(node.right, node.val, max);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Подход: рекурсивная проверка с границами (min, max), передаваемыми вниз по дереву; для потомков граница сдвигается к значению текущего узла.
 * - Границы типа `long` — защита от переполнения при `val == Integer.MAX_VALUE/MIN_VALUE`.
 * - Сравнения строгие — дубликаты считаются невалидными (по условию).
 * - Сложность: время O(n), память O(h) на стек рекурсии.
 * - Классическая известная техника (bounds propagation); без подглядываний.
 */
