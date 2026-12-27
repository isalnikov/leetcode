/*
 * Alternative solution by qwen4-multilingual (LeetCode 199. binary-tree-right-side-view).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d776c1de8ffebaTrEl7ogCUiUU (LC199 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * LeetCode 199 — Binary Tree Right Side View (Средняя сложность)
 * Задача: вернуть значения узлов, видимых с правой стороны (самый правый
 * узел каждого уровня), сверху вниз.
 *
 * Идея (BFS, обход в ширину):
 *   Обрабатываем дерево по уровням. На каждом уровне самый правый узел
 *   — это ПОСЛЕДНИЙ узел, обработанный на этом уровне. Поэтому добавляем
 *   в результат элемент с индексом (size-1) текущего уровня очереди,
 *   затем раскладываем детей (левый, правый) в конец очереди.
 *
 * Сложность:
 *   Время  — O(n), каждый узел посещается один раз.
 *   Память — O(n), очередь в худшем случае хранит весь нижний уровень.
 */
class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                // Последний (самый правый) узел уровня — он виден
                if (i == levelSize - 1) {
                    result.add(node.val);
                }
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
        }

        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified: compiles and all three examples pass (`[1,3,4]`, `[1,3]`, `[]`).
 *
 * **Код для вставки:**
 *
 *
 *
 * **Резюме (RU):**
 * - Подход: BFS по уровням через очередь, на каждом уровне берём последний (самый правый) узел.
 * - Сложность: время O(n), память O(n) (очередь на уровне).
 * - Использована стандартная известная техника (уровневый обход с фиксацией размера уровня), без подглядываний.
 * - Проверено локально: все три примера из условия проходят.
 */
