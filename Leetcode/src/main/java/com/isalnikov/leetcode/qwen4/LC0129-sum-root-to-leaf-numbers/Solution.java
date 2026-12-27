/*
 * Alternative solution by qwen4-multilingual (LeetCode 129. sum-root-to-leaf-numbers).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d784d7bf0ffe5MDarLRqerRFqZ (LC129 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 129: Сумма чисел от корня до листа.
// Каждый путь от корня до листа — число: цифры идут сверху вниз.
// Идея: в DFS несём текущее число как current = current*10 + val;
// в листе добавляем current к сумме, иначе рекурсивно идём в обоих детей.
class Solution {
    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, int current) {
        if (node == null) return 0;
        current = current * 10 + node.val;      // сдвигаем разряды и добавляем цифру
        if (node.left == null && node.right == null) {
            return current;                     // лист — готовое число
        }
        // Сложность: O(n) по числу узлов, O(h) по глубине (стек рекурсии).
        return dfs(node.left, current) + dfs(node.right, current);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: рекурсивный DFS, несём накопленное число `current = current*10 + node.val`; в листе возвращаем его, иначе суммируем оба потомка.
 * - Сложность: время O(n), память O(h) на стек рекурсии (в худшем случае O(n)).
 * - Использована стандартная техника «carry в DFS» для задач на пути в дереве — ничего не подсматривал, задача решается одним проходом.
 */
