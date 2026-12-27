/*
 * Alternative solution by qwen4-multilingual (LeetCode 222. count-complete-tree-nodes).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77031bdeffe2Pu4ykjdnb0cmN (LC222 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // LeetCode 222: Count Complete Tree Nodes (Подсчёт узлов полного двоичного дерева).
    //
    // Идея: в ПОЛНОМ дереве (все уровни заполнены, кроме, возможно, последнего)
    // достаточно спускаться по «хребту» (spine) — только по левым потомкам —
    // чтобы измерить высоту левого поддерева, и только по правым — высоту правого.
    // Это O(log n) на каждый спуск.
    //
    // Ключевой инсайт: если левая и правая высоты совпали — дерево целиком
    // полное, и его размер равен 2^h - 1, считаем формулой без обхода.
    // Иначе рекурсивно считаем левое и правое поддерево + корень.
    //
    // Сложность: O(log^2 n) по времени (до log^2 рекурсивных вызовов,
    // каждый спуск O(log n)), O(log n) по памяти (стек рекурсии).

    public int countNodes(TreeNode root) {
        if (root == null) return 0;
        int leftH = leftHeight(root);
        int rightH = rightHeight(root);
        // Высот совпали => поддерево полное: 2^h - 1 узлов.
        if (leftH == rightH) {
            return (1 << leftH) - 1;
        }
        // Иначе рекурсия: левое + правое поддерево + корень.
        return countNodes(root.left) + countNodes(root.right) + 1;
    }

    // Спуск только по левым потомкам: высота левого поддерева.
    private int leftHeight(TreeNode node) {
        int h = 0;
        while (node != null) {
            h++;
            node = node.left;
        }
        return h;
    }

    // Спуск только по правым потомкам: высота правого поддерева.
    private int rightHeight(TreeNode node) {
        int h = 0;
        while (node != null) {
            h++;
            node = node.right;
        }
        return h;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический приём для полного двоичного дерева: измерение высот спусками по левому/правому «хребту» за O(log n).
 * - Если высоты равны — дерево полное, ответ `2^h − 1` без обхода.
 * - Иначе рекурсия `left + right + 1`; глубина рекурсии O(log n), итого O(log² n).
 * - Никаких подглядываний — стандартное известное решение задачи 222.
 */
