/*
 * Alternative solution by qwen4-multilingual (LeetCode 144. binary-tree-preorder-traversal).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78312e78ffe1u93dOv22dUPDI (LC144 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 144: обход бинарного дерева в порядке preorder (корень → лево → право).
//
// Идея итеративного решения с явным стеком:
//   - Стек хранит узлы, которые ещё нужно посетить.
//   - Достаём вершину из стека, добавляем её значение в результат.
//   - Кладём в стек ПРАВО, затем ЛЕВО — тогда левый узел
//     извлечётся первым (стек работает по принципу LIFO),
//     и порядок обхода получается: корень, лево, право.
//
// Сложность: время O(n) — каждый узел кладётся и достаётся один раз;
//            память O(h) в худшем случае O(n) на стеке (h — высота дерева).
class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();      // посещаем вершину
            result.add(node.val);
            if (node.right != null) {
                stack.push(node.right);       // сначала право...
            }
            if (node.left != null) {
                stack.push(node.left);        // ...потом лево (лево извлечётся раньше)
            }
        }
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический итеративный обход preorder с явным стеком: pop → visit → push(right) → push(left).
 * - Время O(n), память O(h) до O(n) в худшем случае (вырожденное дерево).
 * - Приёмwell-известный (стандартный шаблон итеративного обхода), без подглядываний.
 * - Проверено на примерах: [1,null,2,3]→[1,2,3]; []→[]; [1]→[1].
 */
