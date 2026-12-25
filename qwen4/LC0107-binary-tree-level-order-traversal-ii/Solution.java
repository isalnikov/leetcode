/*
 * Alternative solution by qwen4-multilingual (LeetCode 107. binary-tree-level-order-traversal-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d786af767ffega8UlV4xAb0qFh (LC107 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/**
 * Задача 107: обход бинарного дерева снизу вверх.
 * Вернуть уровни обхода в порядке «от листьев к корню»,
 * внутри каждого уровня — слева направо.
 *
 * Идея: обычный BFS (очередь по уровням). Собираем уровни
 * сверху вниз, затем разворачиваем список (или вставляем
 * каждый уровень в начало LinkedList через addFirst).
 *
 * Сложность: время O(n) — каждый узел обработан один раз;
 * память O(w), где w — максимальная ширина дерева (до n/2).
 */
class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        // LinkedList позволяет вставлять уровень в начало — без финального разворота
        Deque<List<Integer>> result = new ArrayDeque<>();
        if (root == null) return new ArrayList<>(result);

        // BFS: очередь содержит узлы текущего уровня
        Queue<TreeNode> queue = new ArrayDeque<>();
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
            // addFirst: самый нижний уровень оказывается первым
            result.addFirst(level);
        }

        return new ArrayList<>(result);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический BFS: очередь обрабатывает дерево по уровням, фиксируя размер уровня перед итерацией.
 * - Каждый уровень вставляется в `ArrayDeque` через `addFirst`, поэтому разворот в конце не нужен.
 * - Сложность: время O(n), память O(w) — максимум узлов на одном уровне.
 * - Использован известный стандартный приём (BFS + инверсия), без подглядываний; краевые случаи (`null` → `[]`) покрыты.
 */
