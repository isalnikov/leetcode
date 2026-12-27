/*
 * Alternative solution by qwen4-multilingual (LeetCode 103. binary-tree-zigzag-level-order-traversal).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d788b9e62ffeqgbrqwZMyfVWx2 (LC103 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        // BFS: обходим дерево по уровням через очередь (стандартный обход в ширину)
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.addLast(root);
        boolean leftToRight = true; // флаг направления: чередуем слева-направо и обратно

        while (!queue.isEmpty()) {
            int levelSize = queue.size();              // размер текущего уровня
            LinkedList<Integer> level = new LinkedList<>();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.pollFirst();     // извлекаем вершину уровня
                if (leftToRight) {
                    level.addLast(node.val);           // прямое направление: добавляем в конец
                } else {
                    level.addFirst(node.val);          // обратное направление: добавляем в начало
                }
                if (node.left != null)  queue.addLast(node.left);
                if (node.right != null) queue.addLast(node.right);
            }

            result.add(level);
            leftToRight = !leftToRight; // инвертируем направление для следующего уровня
        }

        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический BFS по уровням через очередь; направление разворачиваем не реверсом готового списка, а вставкой `addFirst`/`addLast` по флагу — это экономит один проход O(n) на реверс.
 * - Сложность: время O(n), память O(n) (очередь + результат), где n ≤ 2000.
 * - Это известная задача (LeetCode 103), стандартный паттерн «BFS + чередование направления»; без подглядываний, приёмwell-known.
 */
