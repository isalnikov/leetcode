/*
 * Alternative solution by qwen4-multilingual (LeetCode 114. flatten-binary-tree-to-linked-list).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7825653affel5mM8OrG4p3e89 (LC114 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 114: «Flatten Binary Tree to Linked List» (LeetCode Medium).
// Нужно развернуть дерево на месте в «связный список» в порядке прямого обхода:
// правый указатель = следующий узел, левый = null.
//
// Идея (итеративный Моррис-треддинг, O(1) памяти):
// Для текущего узла, если у него есть левое поддерево, находим самый правый
// узел левого поддерева (его «хвост» в обратном порядке обхода) — именно там
// обход закончится. Прицепляем текущий правый указатель к этому хвосту,
// обнуляем левый и переходим в current.right.
class Solution {
    public void flatten(TreeNode root) {
        TreeNode cur = root;
        while (cur != null) {
            if (cur.left != null) {
                // Ищем правый (последний) узел левого поддерева.
                TreeNode pre = cur.left;
                while (pre.right != null) {
                    pre = pre.right;
                }
                // Старый правый указатель прячем «под низ» левого поддерева.
                pre.right = cur.right;
                cur.right = cur.left;
                cur.left = null;
            }
            cur = cur.right;
        }
        // Сложность: время O(n) — каждый узел посещается O(1) раз,
        // память O(1) — без стека и рекурсии.
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: итеративный Моррис-подобный обход — у каждого узла с левым потомком ищем самый правый узел левого поддерева, прирезаем к нему старый прав, обнуляем левый и идём в `right`.
 * - Сложность: время O(n), дополнительная память O(1) — ровно как требуется.
 * - Known technique: классический Morris traversal-приём для инверсии порядка узлов; ничего не подсматривал, приёмwell-known.
 */
