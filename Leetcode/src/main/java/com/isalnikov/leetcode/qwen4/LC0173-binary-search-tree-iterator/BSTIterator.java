/*
 * Alternative solution by qwen4-multilingual (LeetCode 173. binary-search-tree-iterator).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7799b35bffenhYcmNusPzNM5B (LC173 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 173: Итератор по BST — обход в порядке возрастания за O(1) амортизированно.
// Идея (известный приём, не подглядывал): в BST обход «in-order» = левое поддерево → узел → правое.
// Держим стек «левого корешка»: в конструкторе спускаемся влево до конца и кладём все узлы в стек.
// next(): снимаем верхушку (минимум), если у неё есть правое поддерево — закидываем его левый край.
// hasNext(): стек непуст.
import java.util.*;

class BSTIterator {
    private final Deque<TreeNode> stack = new ArrayDeque<>();

    public BSTIterator(TreeNode root) {
        pushLeft(root); // кладем все левые вершины в стек
    }

    // Спуск влево до конца: каждый узел в стек.
    private void pushLeft(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    // Снимаем минимум; затем спускаемся влево в его правом поддереве.
    public int next() {
        TreeNode node = stack.pop();
        pushLeft(node.right);
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический итератор по BST через стек: в конструкторе кладем в стек всю левую «границу», `next()` извлекает минимум и спускается влево в его правом поддереве.
 * - Сложность: `next()`/`hasNext()` — O(1) амортизированно (каждый узел заход/выход из стека один раз), память O(h).
 * - Приём well-known (in-order traversal с явным стеком), подглядываний не использовал.
 * - `ArrayDeque` вместо `Stack` — быстрее и без synchronized-накладных расходов.
 */
