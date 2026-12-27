/*
 * Alternative solution by qwen4-multilingual (LeetCode 102. binary-tree-level-order-traversal).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d788d1af2ffeX9sW0QOom1UWYx (LC102 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 102: обход бинарного дерева по уровням (ширину, BFS).
    // Нужно вернуть список уровней; каждый уровень — значения слева направо.
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        // Идея: BFS с очередью. На каждой итерации фиксируем размер очереди —
        // это количество узлов текущего уровня. Обрабатываем ровно их,
        // добавляя их детей в очередь для следующего уровня.
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size(); // размер текущего уровня
            List<Integer> level = new ArrayList<>(levelSize);
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(level);
        }
        return result;
    }
}
// Сложность: время O(n) — каждый узел посещён один раз;
// память O(n) — очередь хранит не более одного «самого широкого» уровня (до n/2 узлов).

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический BFS с очередью (LinkedHashSet не нужен — обычный LinkedList): на каждом шаге обрабатываем `queue.size()` узлов текущего уровня.
 * - Время O(n), память O(n) в худшем случае (широкий уровень), что оптимально.
 * - technique — стандартный «BFS по уровням», ничего не подглядывал, задача известная.
 */
