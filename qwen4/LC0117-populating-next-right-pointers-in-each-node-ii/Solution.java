/*
 * Alternative solution by qwen4-multilingual (LeetCode 117. populating-next-right-pointers-in-each-node-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78201b33ffetVdP2fl0gBKRPy (LC117 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * LeetCode 117 — Populating Next Right Pointers in Each Node II
 *
 * Задача: произвольное (неидеальное) двоичное дерево; для каждого узла
 * заполнить поле next ссылкой на следующий правый узел того же уровня,
 * иначе null.
 *
 * Идея: обход в ширину (BFS). Обрабатываем уровень за уровнем: очередь
 * содержит узлы текущего уровня; идём по ним слева направо, соединяя
 * каждого с предыдущим, и складываем его непустых детей в очередь
 * следующего уровня.
 *
 * Сложность:
 *   Время:  O(n) — каждый узел посещается один раз.
 *   Память: O(w), где w — максимальная ширина уровня (в худшем случае ~n/2).
 */
class Solution {
    public Node connect(Node root) {
        if (root == null) return null;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size(); // размер текущего уровня
            Node prev = null;             // предыдущий обработанный узел уровня

            for (int i = 0; i < levelSize; i++) {
                Node cur = queue.poll();

                // соединяем текущий узел с предыдущим (для первого — prev == null)
                if (prev != null) {
                    prev.next = cur;
                }
                prev = cur;

                // дети идут в очередь следующего уровня (порядок: слева, затем справа)
                if (cur.left != null) queue.offer(cur.left);
                if (cur.right != null) queue.offer(cur.right);
            }
            // после конца уровня у последнего узла next остаётся null — это корректно
        }

        return root;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: BFS-очередь, уровень за уровнем; каждый узел соединяется с предыдущим на своём уровне, дети собираются в очередь следующего уровня.
 * - Сложность: время O(n), память O(w) — максимальная ширина дерева.
 * - Это стандартная известная техника (обход в ширину), без подглядываний; вариант с O(1) памяти через dummy-узлы не использован ради наглядности, но BFS здесь — самый прямой и понятный способ.
 */
