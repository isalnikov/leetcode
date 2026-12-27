/*
 * Alternative solution by qwen4-multilingual (LeetCode 106. construct-binary-tree-inorder-postorder).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d786c66deffe6CgSyPDDb7PgIs (LC106 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 106: построить бинарное дерево по обходам inorder и postorder.
    // Идея: в postorder последний элемент — корень текущего поддерева.
    // HashMap value→индекс в inorder позволяет за O(1) найти границу
    // левого/правого поддерева. Рекурсивно строим левую и правую части.
    private int[] in;
    private Map<Integer, Integer> inIndex = new HashMap<>();
    // Текущий правый конец окна в postorder (уменьшается при спуске).
    private int postEnd;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        in = inorder;
        for (int i = 0; i < inorder.length; i++) {
            inIndex.put(inorder[i], i);
        }
        postEnd = postorder.length - 1;
        return build(postorder, 0, postorder.length - 1);
    }

    private TreeNode build(int[] postorder, int inStart, int inEnd) {
        // Пустой интервал → нет узла.
        if (inStart > inEnd) return null;
        // Корень — postorder[postEnd], затем сдвигаем окно.
        int rootVal = postorder[postEnd--];
        TreeNode root = new TreeNode(rootVal);
        int k = inIndex.get(rootVal); // позиция корня в inorder
        // Сначала правое поддерево: оно «ближе» к правому концу postorder.
        root.right = build(postorder, k + 1, inEnd);
        root.left = build(postorder, inStart, k - 1);
        return root;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический рекурсивный подход: корень = `postorder[postEnd]`, позиция в inorder через `HashMap` за O(1).
 * - Правое поддерево строится раньше левого, чтобы счётчик `postEnd` корректно сдвигался в пределах postorder-окна.
 * - Сложность: время O(n), память O(n) (карта + рекурсия).
 * - Использована известная техника из задачи 105 (аналогичная, но для preorder/postorder) — без подглядываний.
 */
