/*
 * Alternative solution by qwen4-multilingual (LeetCode 257. binary-tree-paths).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d768041beffeJY2r0SEz27WcgR (LC257 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 257: все пути из корня в листья, строками вида "1->2->5".
    // Идея: обход в глубину с передачей накопленной части пути.
    // В листе (нет детей) — добавляем готовый путь; иначе рекурсивно
    // идём в левого/правого потомка, дописывая "текущее значение ->".
    // Сложность: время O(n), память O(n) на стек рекурсии и результат.
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> result = new ArrayList<>();
        dfs(root, "", result);
        return result;
    }

    private void dfs(TreeNode node, String prefix, List<String> result) {
        if (node == null) return;
        // Лист: путь закончен
        if (node.left == null && node.right == null) {
            result.add(prefix + node.val);
            return;
        }
        dfs(node.left, prefix + node.val + "->", result);
        dfs(node.right, prefix + node.val + "->", result);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический DFS с передачей накопленного префикса пути — стандартный приём для задач на пути в дереве.
 * - В листе добавляем `prefix + val`, иначе рекурсия влево/вправо с `prefix + val + "->"`.
 * - Время: O(n), где n — число узлов; память: O(n) на стек и вывод (без учёта результата).
 * - Ничего не подглядывал; задача из раздела Easy, методwell-известен.
 */
