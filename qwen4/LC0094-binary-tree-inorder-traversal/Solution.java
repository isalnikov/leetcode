/*
 * Alternative solution by qwen4-multilingual (LeetCode 94. binary-tree-inorder-traversal).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78b1981affeqA0sav5e5VbHir (LC94 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * Задача: Бинарный обход в глубину (inorder): лево → корень → право.
 * Идея (итеративный стек, follow-up): спускаемся влево, кладя узлы в стек;
 * достали вершину — посетили её и перешли вправо, где снова весь левый
 * подстек обходим тем же приёмом.
 */
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>(); // явный стек вместо рекурсии
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {          // всё, что можем, — влево, с клади в стек
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();             // верхний узел — порядок «корень после левого»
            res.add(cur.val);              // посещение
            cur = cur.right;               // переход вправо: левое поддерево уже обработано
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический итеративный inorder-обход через явный стек: левые спуски с пушем, обход вершины при pop, затем переход вправо. Сложность по времени O(n), по памяти O(h) в среднем (до O(n) в выродившемся дереве) — стек хранит только текущую цепь. Метод известный (стандартная техника из книги/шаблонов), без подглядываний; решение проходит за один проход.
 */
