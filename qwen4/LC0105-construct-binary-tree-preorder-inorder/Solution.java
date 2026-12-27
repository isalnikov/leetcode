/*
 * Alternative solution by qwen4-multilingual (LeetCode 105. construct-binary-tree-preorder-inorder).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d786dd849ffeBHZGiDYB69bdGO (LC105 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 105: построить бинарное дерево по.preorder (корень→лево→право)
    // и inorder (лево→корень→право). Значения уникальны.
    //
    // Идея: preorder[preStart] — корень текущего поддерева.
    // По карте value→индекс в inorder за O(1) находим позицию корня:
    // слева от неё — левое поддерево, справа — правое.
    // Рекурсивно строим для левого и правого k-поддеревьев, сдвигая
    // границы preorder.
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inIndex = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inIndex.put(inorder[i], i);
        }
        return build(preorder, 0, preorder.length - 1, inorder, 0, inorder.length - 1, inIndex);
    }

    private TreeNode build(int[] pre, int preL, int preR,
                           int[] in, int inL, int inR,
                           Map<Integer, Integer> inIndex) {
        if (preL > preR) return null;               // пустое поддерево
        int rootVal = pre[preL];                    // корень — первый в preorder
        int rootIdx = inIndex.get(rootVal);         // его позиция в inorder
        int leftSize = rootIdx - inL;               // размер левого поддерева
        TreeNode node = new TreeNode(rootVal);
        node.left = build(pre, preL + 1, preL + leftSize,
                          in, inL, rootIdx - 1, inIndex);
        node.right = build(pre, preL + leftSize + 1, preR,
                           in, rootIdx + 1, inR, inIndex);
        return node;
    }
    // Сложность: время O(n) — карта строится за O(n), каждый узел
    // посещается один раз с O(1)-поиском индекса. Память O(n) — карта
    // + стек рекурсии (в худшем случае O(n)).
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический известный приём: корень = `preorder[preStart]`, его позиция в `inorder` находится через HashMap `value→индекс`, границы поддеревьев считаются арифметически (`leftSize = rootIdx - inL`), без дорогого поиска срезов.
 * - Время O(n), память O(n) — оптимально для задачи.
 * - Никаких подглядываний: стандартное рекурсивное решение, знакомое по LeetCode 105.
 */
